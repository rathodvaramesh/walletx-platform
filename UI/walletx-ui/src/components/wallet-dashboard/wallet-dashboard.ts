import { CommonModule } from '@angular/common';
import { Component, computed, inject, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { Wallet, WalletApi } from '../../services/wallet-api';

@Component({
  selector: 'app-wallet-dashboard',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './wallet-dashboard.html',
  styleUrl: './wallet-dashboard.scss',
})
export class WalletDashboard implements OnInit {

  private walletService = inject(WalletApi);

  wallets = signal<Wallet[]>([]);
  isLoading = signal<boolean>(false);
  errorMessage = signal<string | null>(null);

  // Filter signals
  searchTerm = signal<string>('');
  statusFilter = signal<string>('ALL');

  // Computed KPI metrics
  activeCount = computed(
    () => this.wallets().filter((w) => w.status === 'ACTIVE').length
  );

  totalBalance = computed(() =>
    this.wallets().reduce((sum, w) => sum + Number(w.balance || 0), 0)
  );

  // Computed filtered list
  filteredWallets = computed(() => {
    const query = this.searchTerm().trim().toLowerCase();
    const status = this.statusFilter();

    return this.wallets().filter((wallet) => {
      const matchesStatus = status === 'ALL' || wallet.status === status;
      const matchesSearch =
        !query ||
        String(wallet.id).includes(query) ||
        String(wallet.userId).includes(query);
      return matchesStatus && matchesSearch;
    });
  });

  ngOnInit(): void {
    this.loadWallets();
  }

  loadWallets(): void {
    this.isLoading.set(true);
    this.errorMessage.set(null);

    this.walletService.getAllWallets().subscribe({
      next: (data) => {
        this.wallets.set(data);
        this.isLoading.set(false);
      },
      error: (err) => {
        console.error('Failed to load wallets:', err);
        this.errorMessage.set('Could not fetch wallets from http://localhost:8082/api/wallet/.');
        this.isLoading.set(false);
      },
    });
  }

}

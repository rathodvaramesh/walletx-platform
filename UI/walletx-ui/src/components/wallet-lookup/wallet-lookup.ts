import { Component, inject, signal } from '@angular/core';
import { Wallet, WalletApi } from '../../services/wallet-api';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-wallet-lookup',
  imports: [FormsModule],
  templateUrl: './wallet-lookup.html',
  styleUrl: './wallet-lookup.scss',
})
export class WalletLookup {
  private readonly walletApi = inject(WalletApi);

  walletId = 6;
  wallet = signal<Wallet | null>(null);
  loading = signal(false);
  error = signal('');

  searchWallet(): void {
    this.loading.set(true);
    this.error.set('');
    this.wallet.set(null);

    this.walletApi.getWallet(this.walletId).subscribe({
      next: response => {
        this.wallet.set(response);
        this.loading.set(false);
      },
      error: () => {
        console.error('Error occurred while fetching wallet details.');
        this.error.set('Unable to retrieve wallet details.');
        this.loading.set(false);
      }
    });
  }
}

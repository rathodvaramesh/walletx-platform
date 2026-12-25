import { Component, inject, OnInit, signal } from '@angular/core';
import { Wallet, WalletApi } from '../../services/wallet-api';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-create-wallet',
  imports: [FormsModule, CommonModule],
  templateUrl: './create-wallet.html',
  styleUrl: './create-wallet.scss',
})
export class CreateWallet {
  private walletService = inject(WalletApi);
  private router = inject(Router);

  // Form signals
  userId = signal<number | null>(101);
  balance = signal<number>(0);
  currency = signal<string>('INR');
  status = signal<string>('ACTIVE');

  // UI state signals
  isSubmitting = signal<boolean>(false);
  createdWallet = signal<Wallet | null>(null);
  errorMessage = signal<string | null>(null);

  onSubmit(): void {
    const currentUserId = this.userId();
    if (currentUserId === null) {
      this.errorMessage.set('User ID is required.');
      return;
    }

    this.isSubmitting.set(true);
    this.errorMessage.set(null);
    this.createdWallet.set(null);

    const payload: Wallet = {
      userId: Number(currentUserId),
      balance: Number(this.balance()),
      currency: this.currency(),
      status: this.status(),
    };

    this.walletService.createWallet(payload).subscribe({
      next: (response) => {
        this.createdWallet.set(response);
        this.isSubmitting.set(false);
        setTimeout(() => {
          this.router.navigate(['/wallet-dashboard']);
        }, 800);
      },
      error: (err) => {
        console.error('Create wallet failed:', err);
        this.errorMessage.set('Could not connect to http://localhost:8082/api/wallet/create.');
        this.isSubmitting.set(false);
      },
    });
  }
}

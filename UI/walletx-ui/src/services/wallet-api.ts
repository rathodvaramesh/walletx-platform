import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
export interface Wallet {
  id?: number;
  userId: number;
  balance: number;
  currency: string;
  status: string;
}
@Injectable({
  providedIn: 'root',
})
export class WalletApi {

  private readonly http = inject(HttpClient);

  private readonly walletUrl = '/api/wallet';
  private readonly transactionUrl = '/api/transactions';

  getWallet(walletId: number): Observable<Wallet> {
    return this.http.get<Wallet>(
      `${this.transactionUrl}/wallet/${walletId}`
    );
  }

  createWallet(wallet: Omit<Wallet, 'id'>): Observable<Wallet> {
    return this.http.post<Wallet>(
      `${this.walletUrl}/create`,
      wallet
    );
  }

  getAllWallets(): Observable<Wallet[]> {
    return this.http.get<Wallet[]>(`${this.walletUrl}/`);
  }
  
}

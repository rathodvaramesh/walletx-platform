import { Routes } from '@angular/router';
import { WalletDashboard } from '../components/wallet-dashboard/wallet-dashboard';
import { CreateWallet } from '../components/create-wallet/create-wallet';
import { WalletLookup } from '../components/wallet-lookup/wallet-lookup';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: WalletDashboard },
  { path: 'create-wallet', component: CreateWallet },
  { path: 'wallet-lookup', component: WalletLookup },
  { path: '**', redirectTo: 'dashboard' }
];
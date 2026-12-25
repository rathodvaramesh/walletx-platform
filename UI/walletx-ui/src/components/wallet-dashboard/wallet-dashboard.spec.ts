import { ComponentFixture, TestBed } from '@angular/core/testing';

import { WalletDashboard } from './wallet-dashboard';

describe('WalletDashboard', () => {
  let component: WalletDashboard;
  let fixture: ComponentFixture<WalletDashboard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [WalletDashboard]
    })
    .compileComponents();

    fixture = TestBed.createComponent(WalletDashboard);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

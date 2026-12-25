import { ComponentFixture, TestBed } from '@angular/core/testing';

import { WalletLookup } from './wallet-lookup';

describe('WalletLookup', () => {
  let component: WalletLookup;
  let fixture: ComponentFixture<WalletLookup>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [WalletLookup]
    })
    .compileComponents();

    fixture = TestBed.createComponent(WalletLookup);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

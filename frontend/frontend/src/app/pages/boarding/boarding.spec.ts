import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Boarding } from './boarding';

describe('Boarding', () => {
  let component: Boarding;
  let fixture: ComponentFixture<Boarding>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Boarding]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Boarding);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

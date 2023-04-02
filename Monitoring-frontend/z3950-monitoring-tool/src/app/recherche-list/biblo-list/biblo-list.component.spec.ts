import { ComponentFixture, TestBed } from '@angular/core/testing';

import { BibloListComponent } from './biblo-list.component';

describe('BibloListComponent', () => {
  let component: BibloListComponent;
  let fixture: ComponentFixture<BibloListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ BibloListComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(BibloListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

import {Component, OnInit, Output, EventEmitter, ChangeDetectionStrategy} from '@angular/core';
import {UntypedFormControl, UntypedFormGroup} from '@angular/forms';
import {Moment} from "moment";


@Component({
    selector: 'app-recherche-form',
    templateUrl: './recherche-form.component.html',
    styleUrls: ['./recherche-form.component.css'],
    changeDetection: ChangeDetectionStrategy.Eager,
    standalone: false
})

export class RechercheFormComponent implements OnInit {

  constructor() {
  }

  formGroup = new UntypedFormGroup({
    dateDebut: new UntypedFormControl(),
    dateFin: new UntypedFormControl(),
    usagerID: new UntypedFormControl()
  });

  @Output() filterChanged = new EventEmitter<FilterState>();

  ngOnInit() {
  }

  submitForm(): void {

    const formValue = this.formGroup.value;
    const filterState = {
      dateDebut: formValue.dateDebut,
      dateFin: formValue.dateFin,
      usagerID: formValue.usagerID
    };
    this.filterChanged.emit(filterState);
  }



}

export interface FilterState {
  dateDebut: Moment,
  dateFin: Moment,
  usagerID: String
}

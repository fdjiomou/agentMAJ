import { Component, OnInit, Output, EventEmitter } from '@angular/core';
import { FormControl, FormGroup } from '@angular/forms';
import {Moment} from "moment";


@Component({
  selector: 'app-recherche-form',
  templateUrl: './recherche-form.component.html',
  styleUrls: ['./recherche-form.component.css']
})

export class RechercheFormComponent implements OnInit {

    constructor() { }

    formGroup = new FormGroup ({
        dateDebut: new FormControl(),
        dateFin: new FormControl(),
        usagerID: new FormControl()
    });

    @Output() filterChanged = new EventEmitter<FilterState>();

    ngOnInit() {
    }

    onSubmit() {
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

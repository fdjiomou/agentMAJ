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
        pageSize: new FormControl(50),
        dateDebut: new FormControl(),
        dateFin: new FormControl()
    });

    @Output() filterChanged = new EventEmitter<FilterState>();

    ngOnInit() {
    }

    onSubmit() {
        const formValue = this.formGroup.value;
        const filterState = {
            pageSize: formValue.pageSize,
            dateDebut: formValue.dateDebut,
            dateFin: formValue.dateFin
        };
        this.filterChanged.emit(filterState);
    }
}

export interface FilterState {
    pageSize: number;
    dateDebut: Moment,
    dateFin: Moment
}

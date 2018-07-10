import { Component, OnInit, Output, EventEmitter } from '@angular/core';
import { FormControl, FormGroup } from '@angular/forms';

@Component({
  selector: 'app-recherche-form',
  templateUrl: './recherche-form.component.html',
  styleUrls: ['./recherche-form.component.css']
})

export class RechercheFormComponent implements OnInit {

    constructor() { }

    formGroup = new FormGroup ({
        pageSize: new FormControl(50)
    });

    @Output() filterChanged = new EventEmitter<FilterState>();

    ngOnInit() {
        // this.formGroup.controls.pageSize.setValue(50);
    }

    onSubmit(formValue) {
        console.log(JSON.stringify(formValue));
        this.filterChanged.emit({
            pageSize: formValue.pageSize
        });
    }
}


export interface FilterState {
    pageSize: number;
}


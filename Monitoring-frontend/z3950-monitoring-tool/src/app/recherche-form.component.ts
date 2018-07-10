import { Component, OnInit } from '@angular/core';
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

    ngOnInit() {
        // this.formGroup.controls.pageSize.setValue(50);
    }

}

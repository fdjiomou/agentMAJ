import { Component, ViewChild } from '@angular/core';
import {RechercheListComponent} from "./recherche-list.component";
import {RechercheFormComponent} from "./recherche-form.component";

@Component({
    selector: 'app-root',
    templateUrl: './app.component.html',
    styleUrls: ['./app.component.css']
})
export class AppComponent {
    title = 'app';

    @ViewChild(RechercheListComponent) rechercheList;
    @ViewChild(RechercheFormComponent) rechercheForm;

    ngOnInit() {
        this.rechercheList.onFilterChanged(this.rechercheForm.formGroup.value);
        // console.log("loading recherches...");
        // this.loadRecherches();
    }
}

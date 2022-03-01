import { Component, ViewChild } from '@angular/core';
import {RechercheListComponent} from "./recherche-list.component";
import {FilterState, RechercheFormComponent} from "./recherche-form.component";

@Component({
    selector: 'app-root',
    templateUrl: './app.component.html',
    styleUrls: ['./app.component.css']
})
export class AppComponent {
  @ViewChild(RechercheFormComponent) rechercheForm:RechercheFormComponent;

  @ViewChild(RechercheListComponent) rechercheList:RechercheListComponent;
  private filterState: FilterState;

    ngOnInit() {
    }

}

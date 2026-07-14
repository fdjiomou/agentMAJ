import { Component, ViewChild, ChangeDetectionStrategy } from '@angular/core';
import {RechercheFormComponent} from './recherche-form.component';
import {BibloListComponent} from './recherche-list/biblo-list/biblo-list.component';
import {AuthListComponent} from './recherche-list/auth-list/auth-list.component';

@Component({
    selector: 'app-root',
    templateUrl: './app.component.html',
    styleUrls: ['./app.component.css'],
    changeDetection: ChangeDetectionStrategy.Eager,
    standalone: false
})
export class AppComponent {
  @ViewChild(RechercheFormComponent) rechercheForm!: RechercheFormComponent;
  @ViewChild(AuthListComponent) rechercheAuthList!: AuthListComponent;
  @ViewChild(BibloListComponent) rechercheList!: BibloListComponent;


}

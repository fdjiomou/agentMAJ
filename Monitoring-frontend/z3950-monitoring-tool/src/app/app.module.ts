import { BrowserModule } from '@angular/platform-browser';
import { NgModule, LOCALE_ID } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';

import { AppComponent } from './app.component';
import { RechercheListComponent } from './recherche-list.component';
import { RechercheService} from './recherche.service';
import { HttpClientModule } from '@angular/common/http';
import { RechercheFormComponent } from './recherche-form.component';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatMomentDateModule } from '@angular/material-moment-adapter';
import { NoopAnimationsModule } from '@angular/platform-browser/animations';


@NgModule({
    declarations: [
        AppComponent,
        RechercheListComponent,
        RechercheFormComponent
    ],
    imports: [
        BrowserModule,
        HttpClientModule,
        ReactiveFormsModule,
        MatDatepickerModule,
        MatMomentDateModule,
        NoopAnimationsModule
    ],
    providers: [RechercheService,
        {provide: LOCALE_ID, useValue: "fr-CA"}],
    bootstrap: [AppComponent]
})
export class AppModule { }

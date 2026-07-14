import {BrowserModule} from '@angular/platform-browser';
import {NgModule, LOCALE_ID} from '@angular/core';
import {ReactiveFormsModule} from '@angular/forms';

import {AppComponent} from './app.component';
import {RechercheService} from './recherche.service';
import { provideHttpClient, withInterceptorsFromDi, withXhr } from '@angular/common/http';
import {RechercheFormComponent} from './recherche-form.component';
import {MatMomentDateModule} from '@angular/material-moment-adapter';
import {NoopAnimationsModule} from '@angular/platform-browser/animations';
import {MatDatepickerModule} from '@angular/material/datepicker';
import {MatPaginatorIntl, MatPaginatorModule} from '@angular/material/paginator';
import {LoadingBarHttpClientModule} from '@ngx-loading-bar/http-client';
import {MatTabsModule} from '@angular/material/tabs';
import {MatPaginationIntlService, RechercheListComponent } from './recherche-list/recherche-list.component';
import { BibloListComponent } from './recherche-list/biblo-list/biblo-list.component';
import { AuthListComponent } from './recherche-list/auth-list/auth-list.component';

@NgModule({ declarations: [
        AppComponent,
        RechercheFormComponent,
        RechercheListComponent,
        BibloListComponent,
        AuthListComponent,
    ],
    bootstrap: [AppComponent], imports: [BrowserModule,
        ReactiveFormsModule,
        MatDatepickerModule,
        MatMomentDateModule,
        MatPaginatorModule,
        NoopAnimationsModule,
        LoadingBarHttpClientModule,
        MatTabsModule], providers: [RechercheService,
        { provide: LOCALE_ID, useValue: 'fr-CA' },
        { provide: MatPaginatorIntl, useClass: MatPaginationIntlService }, provideHttpClient(withXhr(), withInterceptorsFromDi())] })
export class AppModule {
}

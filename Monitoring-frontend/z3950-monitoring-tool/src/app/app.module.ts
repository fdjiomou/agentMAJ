import {BrowserModule} from '@angular/platform-browser';
import {NgModule, LOCALE_ID} from '@angular/core';
import {ReactiveFormsModule} from '@angular/forms';

import {AppComponent} from './app.component';
import {MatPaginationIntlService, RechercheListComponent} from './recherche-list.component';
import {RechercheService} from './recherche.service';
import {HttpClientModule} from '@angular/common/http';
import {RechercheFormComponent} from './recherche-form.component';
import {MatMomentDateModule} from '@angular/material-moment-adapter';
import {NoopAnimationsModule} from '@angular/platform-browser/animations';
import {MatDatepickerModule} from '@angular/material/datepicker';
import {MatPaginatorIntl, MatPaginatorModule} from '@angular/material/paginator';
import {LoadingBarHttpClientModule} from '@ngx-loading-bar/http-client';

@NgModule({
  declarations: [
    AppComponent,
    RechercheFormComponent,
    RechercheListComponent,
  ],
  imports: [
    BrowserModule,
    HttpClientModule,
    ReactiveFormsModule,
    MatDatepickerModule,
    MatMomentDateModule,
    MatPaginatorModule,
    NoopAnimationsModule,
    LoadingBarHttpClientModule
  ],
  providers: [RechercheService,
    {provide: LOCALE_ID, useValue: "fr-CA"},
    {provide: MatPaginatorIntl, useClass: MatPaginationIntlService}],
  bootstrap: [AppComponent]
})
export class AppModule {
}

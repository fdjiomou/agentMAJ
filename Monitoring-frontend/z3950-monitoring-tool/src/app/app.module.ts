import { BrowserModule } from '@angular/platform-browser';
import { NgModule } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';

import { AppComponent } from './app.component';
import { RechercheListComponent } from './recherche-list.component';
import { RechercheService} from './recherche.service';
import { HttpClientModule } from '@angular/common/http';
import { RechercheFormComponent } from './recherche-form.component';

@NgModule({
    declarations: [
        AppComponent,
        RechercheListComponent,
        RechercheFormComponent
    ],
    imports: [
        BrowserModule,
        HttpClientModule,
        ReactiveFormsModule
    ],
    providers: [RechercheService],
    bootstrap: [AppComponent]
})
export class AppModule { }

import { BrowserModule } from '@angular/platform-browser';
import { NgModule } from '@angular/core';

import { AppComponent } from './app.component';
import { RechercheListComponent } from './recherche-list.component';
import { RechercheService} from './recherche.service';
import { HttpClientModule } from '@angular/common/http';

@NgModule({
    declarations: [
        AppComponent,
        RechercheListComponent
    ],
    imports: [
        BrowserModule,
        HttpClientModule
    ],
    providers: [RechercheService],
    bootstrap: [AppComponent]
})
export class AppModule { }

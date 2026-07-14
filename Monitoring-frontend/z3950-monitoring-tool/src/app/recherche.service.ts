import {Injectable} from '@angular/core';
import { HttpClient, HttpParams, HttpResponse } from '@angular/common/http';
import {Moment} from "moment";
import {Observable} from "rxjs/internal/Observable";
import { environment } from '../environments/environment';
import {FilterState} from "./recherche-form.component";

@Injectable()
export class RechercheService {

    constructor(private http: HttpClient) { }

    getRecherches(offset: number,
                  maxResult: number,
                  filterState: FilterState,
                  typeRecherche: string): Observable<HttpResponse<any>> {
        const url = environment.apiRoot + '/recherches';
        let params = new HttpParams().set('maxResult', '' + maxResult)
                                     .set('offset', '' + offset)
                                     .set('typeRecherche', '' + typeRecherche);
        if (filterState) {
          if (filterState.dateDebut) {
            params = params.set('dateDebut', filterState.dateDebut.format('YYYY-MM-DD'));
          }
          if (filterState.dateFin) {
            params = params.set('dateFin', filterState.dateFin.format('YYYY-MM-DD'));
          }
          if (filterState.usagerID && filterState.usagerID.length > 0) {
            params = params.set('usagerID', filterState.usagerID.trim());
          }
        }
        return this.http.get(url, {observe: 'response', params: params});
    }
}

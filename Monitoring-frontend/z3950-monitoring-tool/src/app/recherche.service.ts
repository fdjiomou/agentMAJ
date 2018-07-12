import {Injectable} from '@angular/core';
import {HttpClient, HttpParams, HttpResponse} from '@angular/common/http';
import {Moment} from "moment";
import {Observable} from "rxjs/internal/Observable";

@Injectable()
export class RechercheService {

    constructor(private http: HttpClient) { }

    getRecherches(offset: number,
                  maxResult: number,
                  dateDebut: Moment,
                  dateFin: Moment,
                  usagerID: String) : Observable<HttpResponse<any>> {
        const url = 'http://localhost:8085/recherches';
        let params = new HttpParams().set('maxResult', '' + maxResult)
                                     .set('offset', '' + offset);
        if (dateDebut) {
            params = params.set('dateDebut', dateDebut.format('YYYY-MM-DD'));
        }
        if (dateFin) {
            params = params.set('dateFin', dateFin.format('YYYY-MM-DD'));
        }
        if (usagerID && usagerID.length > 0) {
            params = params.set('usagerID', usagerID.trim());
        }
        console.log('params: ' + JSON.stringify(params));

        return this.http.get<Recherche[]>(url, { observe: 'response', params: params});
    }
}

export interface Recherche {

}

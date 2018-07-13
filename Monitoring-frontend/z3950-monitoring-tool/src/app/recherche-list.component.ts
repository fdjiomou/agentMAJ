import {Component, Injectable, OnInit, ApplicationRef, ViewChild} from '@angular/core';
import { RechercheService } from './recherche.service';
import { FilterState } from "./recherche-form.component";
import { HttpResponse } from "@angular/common/http";
import {MatPaginator, MatPaginatorIntl, PageEvent} from "@angular/material";


@Component({
  selector: 'app-recherche-list',
  templateUrl: './recherche-list.component.html',
  styleUrls: ['./recherche-list.component.css']
})
export class RechercheListComponent implements OnInit {

    recherches = [];
    recherchesCount = [];
    rowData = [];
    filterState: FilterState;
    pageSize = 50;
    pageIndex = 0;
    pageSizeOptions: number[] = [50, 100, 200, 500];

    @ViewChild(MatPaginator) paginator: MatPaginator;

    constructor(private rechercheService: RechercheService) {
    }

    ngOnInit(): void {
    }

    onFilterChanged(filterState: FilterState){
        this.filterState = filterState;
        this.pageIndex = 0;
        this.paginator.pageIndex = 0;
        this.loadRecherches();
    }

    onPageEvent(event: PageEvent) {
        console.log(JSON.stringify(event));
        console.log(this.pageSize);
        this.pageSize = event.pageSize;
        this.pageIndex = event.pageIndex;
        this.loadRecherches();
    }

    loadRecherches() {
        const _this = this;
        const offset = this.pageIndex * this.pageSize;
        this.rechercheService.getRecherches(offset,
                                            this.pageSize,
                                            this.filterState.dateDebut,
                                            this.filterState.dateFin,
                                            this.filterState.usagerID)
            .subscribe(function(response : HttpResponse<any>) {
                _this.recherchesCount = response.body['total-count'];
                _this.recherches = response.body['recherches'];
                console.log('totalCount:' + _this.recherchesCount);
                _this.generateRowData();
            });
    }

    generateRowData() {
        const rows = [];
        for (const recherche of this.recherches) {
            let termes = recherche.termes;
            if (termes.length === 0) {
                termes = [{}];
            }
            const nbTermes = termes.length;

            // push first Terme
            rows.push({
                isFirstRow: true,
                recherche: recherche,
                rowspan: nbTermes,
                terme: termes[0]
            });

            // push remaining Terme objects
            for (let i = 1; i < nbTermes; i++) {
                rows.push({
                    isFirstRow: false,
                    recherche: {},
                    rowspan: 1,
                    terme: termes[i]
                });
            }
        }

        this.rowData = rows;
    }

    presentBiblioIds(terme) {
        if (!terme.resultats) {
            return '';
        } else {
            const biblioIDs = terme.resultats.map(
                resultat => resultat.biblioID
            );
            return biblioIDs.join(', ');
        }
    }
}


@Injectable()
export class MatPaginationIntlService extends MatPaginatorIntl {
    itemsPerPageLabel = 'Résultats par page:';

    getRangeLabel = (page: number, pageSize: number, length: number) => {
        if (length == 0 || pageSize == 0) { return `0 de ${length}`; }
        length = Math.max(length, 0);
        const startIndex = page * pageSize;
        const endIndex = startIndex < length ? Math.min(startIndex + pageSize, length) : startIndex + pageSize;
        return `${startIndex + 1} - ${endIndex} de ${length}`;
    }
}
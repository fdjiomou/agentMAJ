import { Component, OnInit } from '@angular/core';
import { RechercheService, Recherche } from './recherche.service';


@Component({
  selector: 'app-recherche-list',
  templateUrl: './recherche-list.component.html',
  styleUrls: ['./recherche-list.component.css']
})
export class RechercheListComponent implements OnInit {

    recherches = [];
    rowData = [];

    constructor(private rechercheService: RechercheService) {
    }

    ngOnInit() {
        // console.log("loading recherches...");
        this.loadRecherches();
    }


    loadRecherches() {
        console.log('loading recherches...');
        const _this = this;
        this.rechercheService.getRecherches().subscribe(function(data:Recherche[]) {
            _this.recherches = data;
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
        }
        const biblioIDs = terme.resultats.map(
            resultat => resultat.biblioID
        );
        return biblioIDs.join(', ');
    }

}

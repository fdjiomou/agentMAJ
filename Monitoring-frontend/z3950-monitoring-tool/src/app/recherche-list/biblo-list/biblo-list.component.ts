import {Component, Input, OnInit, ChangeDetectionStrategy} from '@angular/core';
import {RechercheListComponent} from '../recherche-list.component';
import {RechercheService} from '../../recherche.service';
import {FilterState} from '../../recherche-form.component';
import {TypeRecherche} from '../../models/TypeRecherche';


@Component({
    selector: 'app-biblo-list',
    templateUrl: './biblo-list.component.html',
    styleUrls: ['./biblo-list.component.css'],
    changeDetection: ChangeDetectionStrategy.Eager,
    standalone: false
})
export class BibloListComponent extends RechercheListComponent implements OnInit {

  constructor(rechercheService: RechercheService) {
    super(rechercheService, TypeRecherche.Biblio);
  }

  ngOnInit(): void {
    super.ngOnInit();
  }

  generateRowData() {
    const rows: any[] = [];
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

  presentBiblioIds(terme: any) {
    if (!terme.resultats) {
      return '';
    } else {
      const biblioIDs = terme.resultats.map(
        (resultat: any) => resultat.biblioID
      );
      return biblioIDs.join(', ');
    }
  }

  onFilterChanged(filterState: FilterState) {
   super.onFilterChanged(filterState);
  }
}



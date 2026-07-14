import { Component, OnInit, ChangeDetectionStrategy } from '@angular/core';
import {RechercheService} from '../../recherche.service';
import {RechercheListComponent} from '../recherche-list.component';
import {TypeRecherche} from '../../models/TypeRecherche';

@Component({
    selector: 'app-auth-list',
    templateUrl: './auth-list.component.html',
    styleUrls: ['./auth-list.component.css'],
    changeDetection: ChangeDetectionStrategy.Eager,
    standalone: false
})
export class AuthListComponent  extends RechercheListComponent implements OnInit {

  constructor(rechercheService: RechercheService) {
    super(rechercheService, TypeRecherche.Authorite);
  }
  ngOnInit(): void {
    super.ngOnInit();
  }

  generateRowData() {
    const rows: any[] = [];
    for (const recherche of this.recherches) {
      let rechercheAuthInfos = recherche.rechercheAuthInfos;
      if (rechercheAuthInfos.length === 0) {
        rechercheAuthInfos = [{}];
      }
      const nbTermes = rechercheAuthInfos.length;

      // push first Terme
      rows.push({
        isFirstRow: true,
        recherche: recherche,
        rowspan: nbTermes,
        terme: rechercheAuthInfos[0]
      });

      // push remaining Terme objects
      for (let i = 1; i < nbTermes; i++) {
        rows.push({
          isFirstRow: false,
          recherche: {},
          rowspan: 1,
          terme: rechercheAuthInfos[i]
        });
      }
    }

    this.rowData = rows;
  }
}

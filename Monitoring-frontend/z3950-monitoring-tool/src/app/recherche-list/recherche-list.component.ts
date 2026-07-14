import {Component, Injectable, Input, OnInit, ViewChild, ChangeDetectionStrategy} from '@angular/core';
import {RechercheService} from '../recherche.service';
import {FilterState} from '../recherche-form.component';
import {MatPaginator, MatPaginatorIntl, PageEvent} from '@angular/material/paginator';
import { HttpResponse } from '@angular/common/http';
import {TypeRecherche} from '../models/TypeRecherche';

@Component({
    selector: 'app-recherche-list',
    templateUrl: './recherche-list.component.html',
    styleUrls: ['./recherche-list.component.css'],
    changeDetection: ChangeDetectionStrategy.Eager,
    standalone: false
})
export class RechercheListComponent implements OnInit {
  recherches: any[] = [];
  recherchesCount: any = 0;
  rowData: any[] = [];
  filterState!: FilterState;
  pageSize = 50;
  pageIndex = 0;
  pageSizeOptions: number[] = [50, 100, 200, 500];

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  constructor(private rechercheService: RechercheService, private typeRecherche: TypeRecherche) {
    this.typeRecherche = typeRecherche;
  }

  ngOnInit(): void {
    this.loadRecherches();
  }

  onFilterChanged(filterState: FilterState) {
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
      this.filterState,
      this.typeRecherche)
      .subscribe(function(response: HttpResponse<any>) {
        _this.recherchesCount = response.body['total-count'];
        _this.recherches = response.body['recherches'];
        _this.generateRowData();
      });
  }

  generateRowData() {
        throw new Error('Method not implemented.');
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

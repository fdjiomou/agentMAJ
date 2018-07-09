import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-recherche-list',
  templateUrl: './recherche-list.component.html',
  styleUrls: ['./recherche-list.component.css']
})
export class RechercheListComponent implements OnInit {

    constructor() {
    }

    ngOnInit() {
    }



    generateRowData(recherches) {
        let rows = [];
        for (let recherche of recherches) {
            var termes = recherche.termes;
            if (termes.length == 0) {
                termes = [{}];
            }
            var nbTermes = termes.length;

            // push first Terme
            rows.push({
                isFirstRow: true,
                recherche: recherche,
                rowspan: nbTermes,
                terme: termes[0]
            })

            // push remaining Terme objects
            for (var i = 1; i < nbTermes; i++) {
                rows.push({
                    isFirstRow: false,
                    recherche: {},
                    rowspan: 1,
                    terme: termes[i]
                })
            }
        }

        return rows;
    }

    presentBiblioIds(terme) {
        let biblioIDs = terme.resultats.map(
            resultat => resultat.biblioID
        );
        return biblioIDs.join(", ");
    }


    // TEMP
    recherches = [
        {
            "rechercheID": 393, "usagerID": "01097169", "termes": [
                {
                    "termeID": 483,
                    "resultats": [],
                    "attributBib1": 7,
                    "numeroNormalise": "9782895850649",
                    "ouvrageFrancophone": true,
                    "typeNumeroNormalise": "ISBN"
                },
                {
                    "termeID": 483,
                    "resultats": [],
                    "attributBib1": 7,
                    "numeroNormalise": "2122222222222",
                    "ouvrageFrancophone": true,
                    "typeNumeroNormalise": "ISBN"
                }],
            "timestamp": "2018-06-22 11h29", "status": 1, "timestampModified": null
        },
        {
            "rechercheID": 392,
            "usagerID": "01097169",
            "termes": [{
                "termeID": 482,
                "resultats": [{"resultatID": 735, "biblioID": 22069, "niveauTraitement": 4, "noticePrincipale": true}],
                "attributBib1": 7,
                "numeroNormalise": "9782290091982",
                "ouvrageFrancophone": true,
                "typeNumeroNormalise": "ISBN"
            }],
            "timestamp": "2018-06-21 16h39",
            "status": 1,
            "timestampModified": null
        },
        {
            "rechercheID": 391,
            "usagerID": "01097169",
            "termes": [{
                "termeID": 481,
                "resultats": [{"resultatID": 734, "biblioID": 22069, "niveauTraitement": 4, "noticePrincipale": true}],
                "attributBib1": 7,
                "numeroNormalise": "9782290091982",
                "ouvrageFrancophone": true,
                "typeNumeroNormalise": "ISBN"
            }],
            "timestamp": "2018-06-21 16h37",
            "status": 1,
            "timestampModified": null
        },
        {
            "rechercheID": 390,
            "usagerID": "01097169",
            "termes": [{
                "termeID": 480,
                "resultats": [{"resultatID": 733, "biblioID": 22069, "niveauTraitement": 4, "noticePrincipale": true}],
                "attributBib1": 7,
                "numeroNormalise": "9782290091982",
                "ouvrageFrancophone": true,
                "typeNumeroNormalise": "ISBN"
            }],
            "timestamp": "2018-06-21 16h33",
            "status": 2,
            "timestampModified": null
        },
        {
            "rechercheID": 389,
            "usagerID": "01097169",
            "termes": [{
                "termeID": 479,
                "resultats": [{
                    "resultatID": 732,
                    "biblioID": 1477,
                    "niveauTraitement": 3,
                    "noticePrincipale": true
                }, {
                    "resultatID": 731,
                    "biblioID": 1478,
                    "niveauTraitement": 0,
                    "noticePrincipale": false
                }, {"resultatID": 730, "biblioID": 1479, "niveauTraitement": 0, "noticePrincipale": false}],
                "attributBib1": 7,
                "numeroNormalise": "9782266235051",
                "ouvrageFrancophone": true,
                "typeNumeroNormalise": "ISBN"
            }],
            "timestamp": "2018-06-19 16h20",
            "status": 2,
            "timestampModified": null
        },
        {
            "rechercheID": 388,
            "usagerID": "01097169",
            "termes": [{
                "termeID": 478,
                "resultats": [{
                    "resultatID": 729,
                    "biblioID": 1477,
                    "niveauTraitement": 3,
                    "noticePrincipale": true
                }, {
                    "resultatID": 728,
                    "biblioID": 1478,
                    "niveauTraitement": 0,
                    "noticePrincipale": false
                }, {"resultatID": 727, "biblioID": 1479, "niveauTraitement": 0, "noticePrincipale": false}],
                "attributBib1": 7,
                "numeroNormalise": "9782266235051",
                "ouvrageFrancophone": true,
                "typeNumeroNormalise": "ISBN"
            }],
            "timestamp": "2018-06-19 16h13",
            "status": 2,
            "timestampModified": null
        },
        {
            "rechercheID": 387,
            "usagerID": "01097169",
            "termes": [{
                "termeID": 477,
                "resultats": [{
                    "resultatID": 726,
                    "biblioID": 1477,
                    "niveauTraitement": 3,
                    "noticePrincipale": true
                }, {
                    "resultatID": 725,
                    "biblioID": 1478,
                    "niveauTraitement": 0,
                    "noticePrincipale": false
                }, {"resultatID": 724, "biblioID": 1479, "niveauTraitement": 0, "noticePrincipale": false}],
                "attributBib1": 7,
                "numeroNormalise": "9782266235051",
                "ouvrageFrancophone": true,
                "typeNumeroNormalise": "ISBN"
            }],
            "timestamp": "2018-06-19 10h55",
            "status": 2,
            "timestampModified": null
        },
        {
            "rechercheID": 386,
            "usagerID": "01097169",
            "termes": [{
                "termeID": 476,
                "resultats": [{
                    "resultatID": 723,
                    "biblioID": 1477,
                    "niveauTraitement": 3,
                    "noticePrincipale": true
                }, {
                    "resultatID": 722,
                    "biblioID": 1478,
                    "niveauTraitement": 0,
                    "noticePrincipale": false
                }, {"resultatID": 721, "biblioID": 1479, "niveauTraitement": 0, "noticePrincipale": false}],
                "attributBib1": 7,
                "numeroNormalise": "9782266235051",
                "ouvrageFrancophone": true,
                "typeNumeroNormalise": "ISBN"
            }],
            "timestamp": "2018-06-19 10h02",
            "status": 1,
            "timestampModified": null
        }
    ];
}

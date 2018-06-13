
$(document).ready(function() {
    $.ajax({
        type: "GET",
        url: "/recherches?offset=0&maxResult=100",
        dataType: "json",
        success: function(response){
            var tbody = $("#recherches").find('tbody');
            jQuery.each(response, function(i,data) {
                tbody.append(recherche2tr(data));
            });
        }
    });
} );

function recherche2tr(recherche) {
    var termes = recherche.termes;
    if (termes.length == 0) {
        termes = [{}];
    }
    var nbTermes = termes.length;

    function td(rowspan, content) {
        return "<td rowspan=" + rowspan + ">" + (content || "") + "</td>";
    }

    function collectBiblioIDs(terme) {
        return jQuery.map(terme.resultats, function(resultat, i) {
            return resultat.biblioID
        });
    }

    var result = "";
    $.each(termes, function( index, terme ) {
        result += "<tr>"
            + (index == 0 ?
                td(nbTermes, recherche.rechercheID) +
                td(nbTermes, recherche.usagerID) +
                td(nbTermes, recherche.timestamp.substring(0, 10)) +
                td(nbTermes, recherche.timestamp.substring(11, 16)) +
                td(nbTermes, recherche.status)
                : "")
            + td(1, terme.typeNumeroNormalise || "")
            + td(1, terme.numeroNormalise || "")
            + td(1, collectBiblioIDs(terme).join(", "))
            + "</tr>"
    });
    return result;
}

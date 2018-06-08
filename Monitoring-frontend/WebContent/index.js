
$(document).ready(function() {
    $.ajax({
        type: "GET",
        url: "/recherches?offset=40&maxResult=40",
        dataType: "json",
        success: function(response){
            var tbody = $("#example").find('tbody');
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

    var result = "";
    $.each(termes, function( index, terme ) {
        result += "<tr>"
            + (index == 0 ?
                td(nbTermes, recherche.rechercheID) +
                td(nbTermes, recherche.usagerID) +
                td(nbTermes, recherche.timestamp.substring(0, 10)) +
                td(nbTermes, recherche.timestamp.substring(11, 16))
                : "")
            + td(1, terme.typeNumeroNormalise || "")
            + td(1, terme.numeroNormalise || "")
            + td(1, "")  // FIXME - no SQTD
            + "</tr>"
    });
    return result;
}

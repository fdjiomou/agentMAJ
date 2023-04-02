package ca.qc.banq.sqtd.z3950.util;

/**
 * @author Mohamed Ben Jemia (mohamed.benjemia@banq.qc.ca)
 * @created 2023-01-12 11:52
 * @project SQTD-GuichetUnique
 */
public enum TypeRecherche {
    BIBLIO("BIBLIO"),
    AUTHORITY("AUTHORITY");

    private String key;

    TypeRecherche(String key) {this.key = key;}
    public String getKey(){return key;}


}

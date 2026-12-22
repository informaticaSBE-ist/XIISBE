package pt.ulisboa.tecnico.sbe.department.domain;

public enum Department {
    DESIGN_AND_MEDIA("Design and Media"),
    IT("Informática"),
    SCIENTIFIC("Científico"),
    LOGISTICS("Logística"),
    EXTERNAL_RELATIONS("Relações Externas"),
    GENERAL_COORDINATION("Coordenação Geral");

    private final String displayName;

    Department(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

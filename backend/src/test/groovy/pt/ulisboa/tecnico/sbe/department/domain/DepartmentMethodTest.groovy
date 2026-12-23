package pt.ulisboa.tecnico.sbe.department.domain

import spock.lang.Specification
import spock.lang.Unroll

class DepartmentMethodTest extends Specification {

    def "check number of departments"() {
        expect:
        Department.values().length == 6
    }

    @Unroll
    def "check display name of #department"() {
        expect:
        department.getDisplayName() == displayName

        where:
        department                      || displayName
        Department.DESIGN_AND_MEDIA     || "Design and Media"
        Department.IT                   || "Informática"
        Department.SCIENTIFIC           || "Científico"
        Department.LOGISTICS            || "Logística"
        Department.EXTERNAL_RELATIONS   || "Relações Externas"
        Department.GENERAL_COORDINATION || "Coordenação Geral"
    }
}

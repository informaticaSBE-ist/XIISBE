package pt.ulisboa.tecnico.sbe.exceptions;

public enum ErrorMessage {
    // Person
    PERSON_NOT_FOUND("Não existe nenhuma pessoa com o id %d"),
    PERSON_NAME_NOT_VALID("O nome da pessoa não é válido"),
    PERSON_EMAIL_NOT_VALID("O email %s não é válido"),
    PERSON_EMAIL_ALREADY_EXISTS("Já existe uma pessoa com o email %s"),

    // Activity
    ACTIVITY_NOT_FOUND("Não existe nenhuma atividade com o id %d"),
    ACTIVITY_NOT_VALID("Os dados da atividade não são válidos"),
    ACTIVITY_TITLE_EN_NOT_VALID("O título em inglês da atividade não é válido"),
    ACTIVITY_TITLE_PT_NOT_VALID("O título em português da atividade não é válido"),
    ACTIVITY_DAY_NOT_VALID("O dia da atividade não é válido"),
    ACTIVITY_TIME_NOT_VALID("A hora de início e a hora de fim da atividade são obrigatórias"),
    ACTIVITY_END_BEFORE_START("A hora de fim tem de ser depois da hora de início");

    public final String label;

    ErrorMessage(String label) {
        this.label = label;
    }
}
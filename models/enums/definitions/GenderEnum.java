package dev.sule.template.models.enums.definitions;

public enum GenderEnum {
    MALE('M'),
    FEMALE('F'),
    OTHER('O');

    private final char code;

    GenderEnum(char code){
        this.code = code;
    }

    public char getCode(){
        return code;
    }

    public static GenderEnum fromCode(char code){
        for (GenderEnum gender : GenderEnum.values()) {
            if (gender.code == code) {
                return gender;
            }
        }
        throw new IllegalArgumentException("Invalid gender code: " + code);
    }
}
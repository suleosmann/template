package dev.sule.template.models.enums.definitions;

public enum StatusEnum {
    INACTIVE(0),  // 0 maps to INACTIVE
    ACTIVE(1);

    private final int code;

    StatusEnum(int code){
        this.code = code;
    }

    public int getCode(){
        return code;
    }

    public static StatusEnum fromCode(int code){
        for(StatusEnum status : StatusEnum.values()){
            if(status.code == code){
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid status code: " + code);
    }
}

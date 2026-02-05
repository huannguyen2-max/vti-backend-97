package vn.test.vtibackend97_user_management_2.exception;

public class BusinessException extends RuntimeException{
    public BusinessException(String message) {
        super(message);
    }


    // code(service) -> throw exception -> customize exception -> parse baseResponse-> response of API
}

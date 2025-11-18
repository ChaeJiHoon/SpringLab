package lab.springlab.domain.user;

public class EmailAlreadyExistsException extends RuntimeException{

    public EmailAlreadyExistsException(String email){
        super("이미 가입된 이메일 입니다 : " + email);
    }
}

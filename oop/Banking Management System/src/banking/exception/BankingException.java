package banking.exception;

public class BankingException extends RuntimeException{

    // Contructor
    public BankingException(String message){
        super(message); // This calls the constructor of the parent class (RuntimeException) and passes the error message to it.
    }
}
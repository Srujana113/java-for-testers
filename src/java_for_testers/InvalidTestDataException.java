package java_for_testers;

public class InvalidTestDataException extends Exception {     // extends Exception = CHECKED
    public InvalidTestDataException(String message) {
        super(message);       // pass the message to the parent Exception class
    }
}
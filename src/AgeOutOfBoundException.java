public class AgeOutOfBoundException extends RuntimeException{
    public AgeOutOfBoundException() {
        super();
    }

    public AgeOutOfBoundException(String message) {
        super(message);
    }

    public AgeOutOfBoundException(Throwable cause) {
        super(cause);
    }
}

package reflectiveService.errors;

/// Todo: Evaluate if we want to keep this. Better to use ClassNotFoundException and wrap in AssertionError?
public class ClassNotPresentException extends Exception {
    public ClassNotPresentException(String message) {
        super(message);
    }
}

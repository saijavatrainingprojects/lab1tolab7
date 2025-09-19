package lab5;

public class InvalidEmployeeRecordException extends Exception{
	public InvalidEmployeeRecordException(int lineNumber, String reason) {
        super("Line " + lineNumber + ": " + reason);
    }
}

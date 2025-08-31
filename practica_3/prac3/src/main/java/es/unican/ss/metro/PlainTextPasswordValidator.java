package es.unican.ss.metro;
import com.sun.xml.wss.impl.callback.PasswordValidationCallback;

public class PlainTextPasswordValidator implements PasswordValidationCallback.PasswordValidator{

	PasswordValidationCallback.PlainTextPasswordRequest plainTextPasswordRequest = null;
	public boolean validate(PasswordValidationCallback.Request request) throws
	PasswordValidationCallback.PasswordValidationException {
		plainTextPasswordRequest = (PasswordValidationCallback.PlainTextPasswordRequest) request;
		System.out.println("Validating...");
		// here actually we can integrate with database or LDAP server for authentication
		if(plainTextPasswordRequest.getUsername().equals("adri") &&
				plainTextPasswordRequest.getPassword().equals("adri")) {
			return true;
		}
		return false;
	}
}

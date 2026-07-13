package org.apache.struts.register.exceptions;

import java.io.Serial;

public class SecurityBreachException extends Exception {

    @Serial
    private static final long serialVersionUID = -1232121594261703341L;

	public SecurityBreachException() {
		
		super("Security Exception");
		
		
	}
	
	public SecurityBreachException(String message) {
		
		super(message);
	}

}

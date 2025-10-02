package com.swap.ecom.springbootecomapp.exception;

public class ResourceNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 7109846900064331815L;

	public ResourceNotFoundException() {
		super();
	}

	public ResourceNotFoundException(final String msg, final Throwable throwable) {
		super(msg, throwable);

	}

	public ResourceNotFoundException(final String msg) {
		super(msg);

	}

	public ResourceNotFoundException(final Throwable throwable) {
		super(throwable);

	}

}

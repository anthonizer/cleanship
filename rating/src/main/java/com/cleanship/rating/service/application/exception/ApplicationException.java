package com.cleanship.rating.service.application.exception;

abstract class ApplicationException extends RuntimeException {
  protected ApplicationException(String message) {
    super(message);
  }
}

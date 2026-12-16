package com.hotelBooking.hotello.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class CustomerExceptionInactive extends RuntimeException
{
  public CustomerExceptionInactive(String message)
  {
      super(message);
  }
}

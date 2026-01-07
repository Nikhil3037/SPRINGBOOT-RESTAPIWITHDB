package com.RESTAPI.exception;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ErrorResponse {

	String msg;
	
	LocalDateTime datetime;
}

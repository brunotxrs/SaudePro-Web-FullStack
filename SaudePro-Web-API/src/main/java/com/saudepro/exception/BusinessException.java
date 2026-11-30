package com.saudepro.exception;

/**
 *
 * @author bruno-teixeira
 */
public class BusinessException extends RuntimeException{
    public BusinessException(String message){
	super(message);
    }
}

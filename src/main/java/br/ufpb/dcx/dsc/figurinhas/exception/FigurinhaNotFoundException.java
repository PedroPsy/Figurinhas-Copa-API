package br.ufpb.dcx.dsc.figurinhas.exception;

public class FigurinhaNotFoundException extends RuntimeException{
    public FigurinhaNotFoundException(String message) {
        super(message);
    }
}

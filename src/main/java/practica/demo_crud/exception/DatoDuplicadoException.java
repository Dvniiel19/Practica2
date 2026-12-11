package practica.demo_crud.exception;

public class DatoDuplicadoException extends RuntimeException{
    public DatoDuplicadoException(String mensaje){
        super(mensaje);
    }
}

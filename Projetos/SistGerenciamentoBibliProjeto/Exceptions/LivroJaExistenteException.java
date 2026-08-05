package SistGerenciamentoBibliProjeto.Exceptions;

public class LivroJaExistenteException extends RuntimeException{

    public LivroJaExistenteException(String message){
        super(message);
    }
}

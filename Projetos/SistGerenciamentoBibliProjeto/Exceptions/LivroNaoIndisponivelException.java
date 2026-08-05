package SistGerenciamentoBibliProjeto.Exceptions;

public class LivroNaoIndisponivelException extends RuntimeException{

    public LivroNaoIndisponivelException(String message){
        super(message);
    }
}

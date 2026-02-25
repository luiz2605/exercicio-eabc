package LojaDe5Itens;

public class Radio extends Produto implements Faturavel{

    public Radio() {
        super("Dispositivo eletrônico focado na recepção e reprodução de ondas eletromagnéticas de áudio, utilizado principalmente para transmissão de música e notícias em tempo real.",
                500.00);
    }

    @Override
    public String getDescriçaoDoItem() {
        return getDescricao();
    }

    @Override
    public double getValorDoItem() {
        return getPreco();
    }
}

package LojaDe5Itens;

public class Celular extends Produto implements Faturavel{

    public Celular() {
        super("Dispositivo móvel de comunicação multifuncional, que integra telefonia, acesso à internet, captura de imagens e execução de aplicativos diversos.",
                1250.99);
    }

    @Override
    public String getDescriçaoDoItem() {
        return getDescricao();
    }

    @Override
    public double getValorDoItem() {
        return this.getPreco();
    }
}

package LojaDe5Itens;

public class Tablet extends Produto implements Faturavel{

    public Tablet() {
        super("Dispositivo computacional portátil com interface baseada em tela sensível ao toque, posicionado entre o smartphone e o notebook, ideal para consumo de mídia e leitura.",
                1430.59);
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

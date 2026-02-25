package LojaDe5Itens;

public class Videogame extends Produto implements Faturavel{

    public Videogame() {
        super("Console ou sistema computacional dedicado ao processamento de software de entretenimento interativo (jogos), com foco em alta performance gráfica.",
                5000.00);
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

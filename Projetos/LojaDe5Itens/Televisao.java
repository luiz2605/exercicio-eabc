package LojaDe5Itens;

public class Televisao extends Produto implements  Faturavel{

    public Televisao() {
        super("Aparelho receptor de sinais de áudio e vídeo, projetado para exibição de conteúdos de entretenimento, notícias e mídia visual em telas de médio a grande porte.",
                3000.00);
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

package LojaDe5Itens;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nome;
    private ArrayList<Faturavel> carrinhoCliente = new ArrayList<>();
    // Fiz essa modificação em contraste com o que a questão pedia, pois creio que assim
    // faça mais sentido, um ArrayList e um Generic especificando a ‘interface’ faturável.
    // Isso tem o intuito de demonstrar que esses itens pódem ser adicionados ao carrinho
    // do cliente.


    public Cliente(String nome) {
        this.nome = nome;
    }

    public void setCarrinhoCliente(ArrayList<Faturavel> carrinhoCliente) {
        this.carrinhoCliente = carrinhoCliente;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Faturavel> getCarrinhoCliente() {
        return carrinhoCliente;
    }

    public void adicionarItemAoCarrinho(Faturavel faturavel){
        carrinhoCliente.add(faturavel);
    }

    public double valorTotalDosItens(ArrayList<Faturavel> carrinhoCliente){
        double total = 0;
        for(Faturavel item : carrinhoCliente){
            total += item.getValorDoItem();
        }
        return total;
    }
}

package AgendaEventosSimples;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Eventos {

    private String nome;
    private LocalDateTime dataHora;
    DiaDaSemana diaDaSemana;

    public Eventos(String nome, LocalDateTime dataHora, DiaDaSemana diaDaSemana) {
        this.nome = nome;
        this.dataHora = dataHora;
        this.diaDaSemana = diaDaSemana;
    }

    void exibirEvento(){
        System.out.println("Nome: " + nome);
        System.out.println("Data e hora: " + dataHora);
    }
}

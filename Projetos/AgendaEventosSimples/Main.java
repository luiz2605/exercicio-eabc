package AgendaEventosSimples;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Main {

    public static void main(String[] args) {

        LocalDateTime  dataHora = LocalDateTime.now().plusDays(5);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        ZonedDateTime dataSaoPaulo = dataHora.atZone(ZoneId.of("America/Sao_Paulo"));
        ZonedDateTime dataGMT = dataHora.atZone(ZoneId.of("UTC"));

        Eventos evento = new Eventos("siaráTechSummit", dataHora, DiaDaSemana.DOMINGO);

        System.out.println("Evento: ");
        evento.exibirEvento();

        System.out.println("Data Formatada : " + dataHora.format(formatter));
        System.out.println("Fuso São Paulo: " + dataSaoPaulo.format(formatter) + " " + dataSaoPaulo.getZone());
        System.out.println("Fuso GMT: " + dataGMT.format(formatter) + " " + dataGMT.getZone());
    }


}

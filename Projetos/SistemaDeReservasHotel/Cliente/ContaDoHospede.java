package SistemaDeReservasHotel.Cliente;

import SistemaDeReservasHotel.Interface.Faturavel;
import SistemaDeReservasHotel.Sistema.Reserva;

import java.util.ArrayList;
import java.util.List;

public class ContaDoHospede {

    private Hospede hospede;

    List<Faturavel> itensDaConta;

    public ContaDoHospede(Hospede hospede) {
        this.hospede = hospede;
        this.itensDaConta = new ArrayList<>();
    }

    public ContaDoHospede() {
    }

    public Hospede getHospede() {
        return hospede;
    }

    public void setHospede(Hospede hospede) {
        this.hospede = hospede;
    }


    public void adiconarItensNaConta(Faturavel item){
        this.itensDaConta.add(item);

    }

    public double calcularTotal(){
        double valorTotal = 0.0;
        for(Faturavel item : itensDaConta){
            valorTotal += item.getValorDoItem();
        }
        return valorTotal;
    }

    public void ExtratoHospede(){
        System.out.println("\n--- Extrato do Hospede: " + hospede.getNome() + " ---");
        for(Faturavel item : itensDaConta){
            System.out.println(" - " + item.getDescriçaoDoItem() + ": R$ " + item.getValorDoItem());
        }
        System.out.println("---------------------------------------");
        System.out.println("Total a Pagar: R$ " + calcularTotal());
        System.out.println("---------------------------------------");
    }


}
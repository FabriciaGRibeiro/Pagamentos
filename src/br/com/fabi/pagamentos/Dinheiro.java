package br.com.fabi.pagamentos;

public class Dinheiro implements Pagamento{
    @Override
    public void pagar(double valor){
        System.out.println("Pagando de R$" +valor+ "realizado em dinheiro");
    }
}

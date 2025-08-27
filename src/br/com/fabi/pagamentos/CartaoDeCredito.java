package br.com.fabi.pagamentos;

public class CartaoDeCredito implements Pagamento{
    @Override
    public void pagar(double valor){
        System.out.println( "Pagamentode R$" +valor+ "realizado com Cartão de Credito");
    }

}

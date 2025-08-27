package br.com.fabi.pagamentos;

public class Pix implements Pagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de R$" +valor+ "realizado via Pix.");
    }
}

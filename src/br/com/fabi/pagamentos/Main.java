package br.com.fabi.pagamentos;

public class Main {
    public static void main(String[] args) {
        double precoProduto = 150.0;

        Pagamento cartao = new CartaoDeCredito();
        Pagamento pix = new Pix();
        Pagamento dinheiro = new Dinheiro();

    }

}
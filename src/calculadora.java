public class calculadora{
    public static void main(String[] args) {
        String nomeProduto = "Notebook";
        double preco = 4100.00;
        int quantidade = 5;

        double valorTotal = preco * quantidade;

        System.out.println("Produto: " + nomeProduto);
        System.out.println("Preço da unidade: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("Valor total em estoque: R$ " + valorTotal);
    }
}

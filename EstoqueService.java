package sistemas;

public class EstoqueService {
    public boolean verificarDisponibilidade(String produtoId, int quantidade) {
        System.out.println("[Estoque] Verificando " + quantidade + "x produto " + produtoId);
        return quantidade <= 10; // simulação
    }

    public void reservarItens(String produtoId, int quantidade) {
        System.out.println("[Estoque] Reservando " + quantidade + "x produto " + produtoId);
    }
}

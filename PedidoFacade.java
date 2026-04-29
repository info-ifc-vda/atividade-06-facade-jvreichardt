
import java.util.HashMap;
import java.util.Map;
import modelos.Pedido;
import modelos.ResultadoColeta;
import modelos.ResultadoPagamento;
import modelos.ResultadoPedido;
import sistemas.EstoqueService;
import sistemas.FreteService;
import sistemas.NotificacaoService;
import sistemas.PagamentoService;

public class PedidoFacade {

    private final EstoqueService estoque = new EstoqueService();
    private final PagamentoService pagamento = new PagamentoService();
    private final FreteService frete = new FreteService();
    private final NotificacaoService notificacao = new NotificacaoService();

    private final Map<String, String> pedidos = new HashMap<>();

    public ResultadoPedido finalizarPedido(Pedido pedido) {

        if (!estoque.verificarDisponibilidade(pedido.produtoId, pedido.quantidade)) {
            return new ResultadoPedido(false, "Produto sem estoque.");
        }

        if (!pagamento.validarCartao(pedido.dadosCartao)) {
            return new ResultadoPedido(false, "Cartão inválido.");
        }

        double valorFrete = frete.calcularFrete(pedido.cep, pedido.peso);

        ResultadoPagamento pag = pagamento.processarCobranca(pedido.valor + valorFrete, pedido.dadosCartao);
        if (!pag.sucesso) {
            return new ResultadoPedido(false, "Pagamento recusado.");
        }

        estoque.reservarItens(pedido.produtoId, pedido.quantidade);

        ResultadoColeta coleta = frete.agendarColeta(pedido.cep, pag.transacaoId);

        notificacao.enviarEmail(pedido.email, "Pedido confirmado! Rastreio: " + coleta.codigo);
        notificacao.enviarSMS(pedido.telefone, "Pedido confirmado! Prazo: " + coleta.prazo);

        pedidos.put(pag.transacaoId, "CONFIRMADO");

        ResultadoPedido resultado = new ResultadoPedido(true, "Pedido realizado com sucesso!");
        resultado.transacaoId = pag.transacaoId;
        resultado.codigoColeta = coleta.codigo;
        resultado.prazoEntrega = coleta.prazo;
        return resultado;
    }

    public ResultadoPedido cancelarPedido(String produtoId, int quantidade, String transacaoId) {

        if (!pedidos.containsKey(transacaoId)) {
            return new ResultadoPedido(false, "Transação não encontrada.");
        }

        if ("CANCELADO".equals(pedidos.get(transacaoId))) {
            return new ResultadoPedido(false, "Pedido já foi cancelado.");
        }

        System.out.println("[Pagamento] Estornando transação " + transacaoId);
        System.out.println("[Estoque] Liberando " + quantidade + "x " + produtoId);

        pedidos.put(transacaoId, "CANCELADO");

        ResultadoPedido resultado = new ResultadoPedido(true, "Pedido cancelado. Estorno em até 5 dias úteis.");
        resultado.transacaoId = transacaoId;
        return resultado;
    }

    public String consultarStatus(String transacaoId) {
        if (!pedidos.containsKey(transacaoId)) {
            return "Transação não encontrada.";
        }
        return "Pedido " + transacaoId + " — " + pedidos.get(transacaoId);
    }
}

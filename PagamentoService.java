package sistemas;
import java.util.Random;
import modelos.DadosCartao;
import modelos.ResultadoPagamento;

public class PagamentoService {
    public boolean validarCartao(DadosCartao dadosCartao) {
        System.out.println("[Pagamento] Validando cartão...");
        return dadosCartao.numero.length() == 16;
    }

    public ResultadoPagamento processarCobranca(double valor, DadosCartao dadosCartao) {
        System.out.printf("[Pagamento] Cobrando R$ %.2f%n", valor);
        String txId = "TXN-" + Integer.toHexString(new Random().nextInt(0xFFFF)).toUpperCase();
        return new ResultadoPagamento(true, txId);
    }

}
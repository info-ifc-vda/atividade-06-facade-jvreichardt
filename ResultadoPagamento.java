package modelos;

public class ResultadoPagamento {
    public boolean sucesso;
    public String transacaoId;

    public ResultadoPagamento(boolean sucesso, String transacaoId) {
        this.sucesso = sucesso;
        this.transacaoId = transacaoId;
    }
}
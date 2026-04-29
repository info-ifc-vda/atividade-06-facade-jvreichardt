package modelos;
public class ResultadoPedido {
    public boolean sucesso;
    public String  mensagem;
    public String  transacaoId;
    public String  codigoColeta;
    public String  prazoEntrega;

    public ResultadoPedido(boolean sucesso, String mensagem) {
        this.sucesso   = sucesso;
        this.mensagem  = mensagem;
    }

    @Override
    public String toString() {
        if (!sucesso) return "[FALHA] " + mensagem;
        return "[OK] " + mensagem
            + "\n  Transação : " + transacaoId
            + "\n  Coleta    : " + codigoColeta
            + "\n  Prazo     : " + prazoEntrega;
    }
}
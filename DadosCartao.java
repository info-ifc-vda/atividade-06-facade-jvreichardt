package modelos;
public class DadosCartao {
    public String numero;
    public String cvv;
    public String validade;

    public DadosCartao(String numero, String cvv, String validade) {
        this.numero   = numero;
        this.cvv      = cvv;
        this.validade = validade;
    }
}
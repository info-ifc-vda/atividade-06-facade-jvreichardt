package modelos;
public class Pedido {
    public String     produtoId;
    public int        quantidade;
    public double     peso;
    public DadosCartao dadosCartao;
    public double     valor;
    public String     cep;
    public String     email;
    public String     telefone;

    public Pedido(String produtoId, int quantidade, double peso,
                  DadosCartao dadosCartao, double valor,
                  String cep, String email, String telefone) {
        this.produtoId   = produtoId;
        this.quantidade  = quantidade;
        this.peso        = peso;
        this.dadosCartao = dadosCartao;
        this.valor       = valor;
        this.cep         = cep;
        this.email       = email;
        this.telefone    = telefone;
    }
}
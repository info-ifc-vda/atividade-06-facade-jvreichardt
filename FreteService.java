package sistemas;
import modelos.ResultadoColeta;

public class FreteService {
    public double calcularFrete(String cep, double peso) {
        System.out.println("[Frete] Calculando para CEP " + cep + ", " + peso + "kg");
        return peso * 5.5;
    }

    public ResultadoColeta agendarColeta(String cep, String transacaoId) {
        System.out.println("[Frete] Coleta agendada — transação " + transacaoId);
        return new ResultadoColeta("3 dias úteis", "COL-" + transacaoId);
    }
}

package sistemas;

public class NotificacaoService {
    public void enviarEmail(String email, String mensagem) {
        System.out.println("[Email] Enviando para " + email + ": " + mensagem);
    }

    public void enviarSMS(String telefone, String mensagem) {
        System.out.println("[SMS] Enviando para " + telefone + ": " + mensagem);
    }
}

package src.main.java.com.Ecommerce.Notificacao;

public class SmsNotificador implements Notificador {
    public void enviar(String telefone, String mensagem) {
        System.out.println("SMS enviado para " + telefone + ": " + mensagem);
    }
}

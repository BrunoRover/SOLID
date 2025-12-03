package src.main.java.com.Ecommerce.Notificacao;

public class EmailNotificador implements Notificador {
    public void enviar(String email, String mensagem) {
        System.out.println("E-mail enviado para " + email + ": " + mensagem);
    }
}

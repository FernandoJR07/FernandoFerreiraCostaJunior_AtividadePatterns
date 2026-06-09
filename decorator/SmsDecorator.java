package decorator;

public class SmsDecorator extends NotifierDecorator {
    
    public SmsDecorator(Notifier wrappee) {
        super(wrappee);
    }

    @Override
    public void send(String message) {
        super.send(message); // Chama o que está por baixo (ex: o Email)
        System.out.println("Enviando SMS: " + message);
    }
}
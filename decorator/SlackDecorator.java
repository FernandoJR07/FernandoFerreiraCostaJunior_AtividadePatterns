package decorator;

public class SlackDecorator extends NotifierDecorator {

    public SlackDecorator(Notifier wrappee) {
        super(wrappee);
    }

    @Override
    public void send(String message) {
        super.send(message); // Chama o que está por baixo
        System.out.println("Enviando SLACK: " + message);
    }
}
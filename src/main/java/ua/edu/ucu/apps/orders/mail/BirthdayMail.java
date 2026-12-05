package ua.edu.ucu.apps.orders.mail;

public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client) + "\nHave a wonderful birthday!";
        return new Mail(client.getEmail(), "Happy birthday!", body);
    }
}

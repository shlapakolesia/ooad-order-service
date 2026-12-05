package ua.edu.ucu.apps.orders.mail;

public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < 18 ? "chocolates" : "wine";
        String body = MailTemplate.greeting(client) + "\nYour gift is " + gift + ".";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}

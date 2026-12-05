package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayDeque;
import java.util.Queue;

public class MailBox {
    private final Queue<MailInfo> infos = new ArrayDeque<>();
    private final MailTemplates templates;
    private final MailSender sender;

    public MailBox(MailTemplates templates, MailSender sender) {
        this.templates = templates;
        this.sender = sender;
    }

    public void addMailInfo(MailInfo info) {
        infos.add(info);
    }

    public int size() {
        return infos.size();
    }

    /** Sends everything and empties the box. Returns how many letters were sent. */
    public int sendAll() {
        int sent = 0;
        while (!infos.isEmpty()) {
            sender.send(templates.create(infos.element()));
            infos.remove();
            sent++;
        }
        return sent;
    }
}

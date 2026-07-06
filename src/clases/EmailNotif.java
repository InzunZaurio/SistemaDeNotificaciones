package clases;

public record EmailNotif (String emailDirection, String subject, String content) implements Notificaciones{
    public EmailNotif {
        if (emailDirection == null || !emailDirection.contains("@") || !emailDirection.endsWith(".com")){
            throw new IllegalArgumentException("Invalid email direction.");
        } else {

        }
    }
}

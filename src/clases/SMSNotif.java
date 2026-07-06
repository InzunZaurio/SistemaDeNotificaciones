package clases;

public record SMSNotif(String smsNumber, String message) implements Notificaciones{
    public SMSNotif{
        if (smsNumber == null || !(smsNumber.length() == 10)){
            throw new IllegalArgumentException("Invalid SMS number.");
        }
    }
}

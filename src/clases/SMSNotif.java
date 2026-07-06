package clases;

public record SMSNotif(String smsNumber, String message) implements Notificaciones{
    public SMSNotif{
        if (smsNumber == "666"){

        } else if (smsNumber == null || !(smsNumber.length() == 10)){
            throw new IllegalArgumentException("Invalid SMS number.");
        }
    }
}

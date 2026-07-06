package clases;

public record PushNotif(String deviceToken, String message) implements Notificaciones{
    public PushNotif{
        if(deviceToken == null || deviceToken.isEmpty()){
            throw new IllegalArgumentException("Invalid device Token");
        }
    }
}

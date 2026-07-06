package clases;

public sealed interface Notificaciones permits EmailNotif, SMSNotif, PushNotif{
    
}

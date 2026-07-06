package test;

import clases.EmailNotif;
import clases.Notificaciones;
import clases.PushNotif;
import clases.SMSNotif;

public class test {
    public static void main(String[] args) {

        int conteoCorreos = 0;
        int conteoSms = 0;
        int conteoPush = 0;
        Notificaciones[] notifArray = new Notificaciones[]{
            // new EmailNotif(null, null, null),
            // SMSNotif(null, null),
            // new PushNotif(null, null),
            new EmailNotif("uwu@hotmail.com", "Documentos Importantes", "Te mando los documentos de la NASA por aquí, por hotmail. Nada malo puede pasar"),
            new SMSNotif("666", "REGISTRA TU LÍNEA YA YA YA. NOS URGE QUE LO HAGAS O PERDEMOS MILLONES."),
            new SMSNotif("5514123704", "Ni tu padre ni tu madre te quieren conmigo..."),
            new PushNotif("jUy485", "No sé qué es una push la verdad.")
        };

        for (Notificaciones notifs : notifArray){
            switch (notifs) {
                case EmailNotif email -> conteoCorreos++;
                case SMSNotif  sms -> conteoSms++;
                case PushNotif push -> conteoPush++;
            }
        }

        int total = conteoCorreos + conteoSms + conteoPush;
        System.out.println("======= RESUMEN =======");
        System.out.println("Correos enviados: " + conteoCorreos);
        System.out.println("SMS enviados: " + conteoSms);
        System.out.println("Push enviados: " + conteoPush);
        System.out.println("Notificaciones totales: " + total);
    }
}

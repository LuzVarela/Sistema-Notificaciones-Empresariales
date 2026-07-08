package Test;

import Clases.BaseNotificacion;
import Clases.CorreoElec;
import Clases.MensajesSms;
import Clases.NotPush;

import java.sql.SQLOutput;

public class Tets {
    static void main(String[] args) {
        BaseNotificacion[] baseNotificacion = { // arra para guardar datos de los record implementados
                new CorreoElec(
                        "luvr3c@gmail.com",
                        "Boda",
                        "Hay que ir a la boda" ),

                new MensajesSms(
                        "5514789473",
                        "Aplica al trabajo" ),

                new NotPush(
                        "fGsheJdl",
                        "Tu token caduco" ),

                new CorreoElec(
                        "alvarito345@gmail.com",
                        "Kotlin",
                        "HNecesito que me ayudes en kotlin" ),

                new MensajesSms(
                        "5523039914",
                        "Te veo en el kiosko" ),

                new NotPush(
                        "34HkLsghTwl",
                        "Tu token caduco" ),
                new CorreoElec(
                        "jorgitoosito2@gmail.com",
                        "Agenda de Semillero",
                        "Tu curso fue cambiado" ),

                new MensajesSms(
                        "5567897012",
                        "Tienes una promo... Da Click en http://..." ),

                new NotPush(
                        "45673981239",
                        "Tu token caduco" ),
                new MensajesSms(
                        "5512345678",
                        "Tenemos que ir al partido" ),

                new NotPush(
                        "2Hj3KLp",
                        "Aqui tienes tu token" ),
                new CorreoElec(
                        "calcetinrombos@gmail.com",
                        "Show Evento",
                        "TIenes un evento" ),
                new CorreoElec(
                        "Sophia_67@gmail.com",
                        "Cuentas",
                        "Aqui tienes el estado de cuenta" ),
                new MensajesSms(
                        "5512345678",
                        ""),
        };

        // variables para evaluar los conteos de cada tipo de mensaje
        int totalCorreos = 0;
        int totalSms = 0;
        int totalPush = 0;


        // for para ir recorriendo arreglo y a su vez lo muestre

        for (BaseNotificacion notificacion : baseNotificacion) {
            switch (notificacion) {
                case CorreoElec correoElec -> {
                    totalCorreos++;// variable para incremental el contador
                    System.out.println("------CORREO ELECTRÓNICO-----");

                    //reducir codigo repetitivo por medio de \n, para salto de linea

                    System.out.println("Email: " + correoElec.email() +
                                    "\nAsunto: " + correoElec.asunto() +
                                    "\nMensaje: " + correoElec.mensaje());


                }
                case MensajesSms mensajesSms -> {
                    totalSms++;// variable para incremental el contador
                    System.out.println("------MENSAJES SMS-----" );
                    System.out.println("Numero telefonico:  " + mensajesSms.numeroTelefonico()+
                                    "\nMensaje sms:  " + mensajesSms.mensajeS());


                }
                case NotPush notPush -> {
                    totalPush++;// variable para incremental el contador
                    System.out.println("------TOKEN PUSH-----" );// impresion
                    System.out.println("Token :  " + notPush.tokenP()+
                            "\nMensaje token:  " + notPush.mensajet());



                }
            }
        }
        System.out.println("----------------------------------");

// mostrar los resultados de las varibles
        System.out.println("TU CONTEO ES: ");
        System.out.println(
                "Correos electrónicos: " + totalCorreos +
                        "\nMensajes SMS: " + totalSms +
                        "\nTokens Push: " + totalPush);
        System.out.println("_-----------------------------------");
        System.out.println("_-----------------------------------");
        int totalMensajes= (totalCorreos+totalPush+totalSms);
        System.out.println("Total de notificaciones enviadas:---"+totalMensajes);
        System.out.println("_-----------------------------------");
        System.out.println("_-----------------------------------");

    }
}











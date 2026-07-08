package Clases;

import java.time.LocalDate;

// clase sealed para clase padre
public sealed interface BaseNotificacion
        permits CorreoElec, MensajesSms, NotPush{


}

package Clases;
// aqui colocamos las variables que llevara nuestro record y que se evaluaran
public record CorreoElec(String email, String asunto, String mensaje) implements BaseNotificacion {

// validacion del correo que no sea nulo
    public void ValidarEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Tu correo no puede ser nulo");
        }
// validacion del dominio del correo
        if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Formato incorrecto de tu correo eletronico");
        }


    }
    // validacion del mensaje  no sea nulo
    public void ValidarMensaje(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("Tu Mensaje no puede estar vacio");
        }

    }
    // validacion del asunto para que no sea nulo
    public void ValidaAsunto(String asunto){
        if (asunto == null || asunto.isBlank()){
            throw new IllegalArgumentException("El asunto no puede ir vacio");
        }
    }



}


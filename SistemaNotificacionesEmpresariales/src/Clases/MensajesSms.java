package Clases;

//record y sus variables
public record MensajesSms(String numeroTelefonico, String mensajeS) implements BaseNotificacion {

//metodos por default
    @Override
    public boolean equals(Object obj) {
        return false;
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public String toString() {
        return "";
    }

    //metodo para validar numero telefonico y que no sea nulo
        public void validarNumeroTelefonico() {

        if (numeroTelefonico ==null || numeroTelefonico.isBlank()) {
            throw new IllegalArgumentException("El número telefónico es obligatorio.");
        }
// metoso para que el largo de digiytos no sea mayor a 10 ,
        if (( numeroTelefonico.length()!=10)) {
            throw new IllegalArgumentException("El número telefónico debe tener 10 dígitos."); //excepion
        }

    }
// metodo para validar mensaje que no puede quedar vacio
    public void ValidarMensajeTelefonico(){
        if (mensajeS==null||mensajeS.isBlank()){
            throw new IllegalArgumentException("Tu mensaje no puede quedar vacio");

        }
    }


}



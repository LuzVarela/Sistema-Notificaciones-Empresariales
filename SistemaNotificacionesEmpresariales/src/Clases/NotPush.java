package Clases;

public record NotPush (String tokenP, String mensajet) implements BaseNotificacion {

// metodos que me da por default por la implementacion del la interface Basenotificacion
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

// validacion para que el token no sea nulo o vacio
    public void ValidarToken(){
        if (tokenP==null||tokenP.isBlank()){
            throw new IllegalArgumentException("Tu token no puede quedar vacio");
        }
        // validacion del token que solo sea a 6 digitos no mas
        if (tokenP.length()!=6){
            throw new IllegalArgumentException("Solo puede colocar 6 digitos de Token");
        }

    }
// validacion  del mensaje push que no quede vacio
    public void ValidarMensajePush(){
        if (mensajet == null || mensajet.isBlank()){
            throw new IllegalArgumentException("Tu mensaje no puede quedar vacio");
        }
    }
}

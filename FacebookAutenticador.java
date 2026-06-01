// FacebookAutenticador.java
package Facebook;

import Produto.Autenticador;

public class FacebookAutenticador implements Autenticador {
    public boolean autenticar(String credencial) {
        System.out.println("[FACEBOOK] Autenticando token: " + credencial);
        return true;
    }
}
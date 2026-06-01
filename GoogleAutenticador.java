package Google;

import Produto.Autenticador;

public class GoogleAutenticador implements Autenticador {
    public boolean autenticar(String credencial) {
        System.out.println("[GOOGLE] Autenticando token: " + credencial);
        return true;
    }
}
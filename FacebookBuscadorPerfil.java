// FacebookBuscadorPerfil.java
package Facebook;

import Produto.BuscadorPerfil;

public class FacebookBuscadorPerfil implements BuscadorPerfil {
    public String buscarPerfil(String credencial) {
        System.out.println("[FACEBOOK] Buscando perfil no Facebook...");
        return "usuario_facebook@fb.com";
    }
}

package br.com.gestaocontratos.estrutura;

import java.util.HashMap;
import java.util.Map;

public class TipoClausulaFactory {

    private static Map<String, TipoClausula> tipos = new HashMap<>();

    public static TipoClausula getTipoClausula(String nome, String textoPadrao) {
        TipoClausula tipo = tipos.get(nome);
        if (tipo == null) {
            tipo = new TipoClausula(nome, textoPadrao);
            tipos.put(nome, tipo);
        }
        return tipo;
    }

    public static int getTotalTipos() {
        return tipos.size();
    }

    public static void limparCache() {
        tipos.clear();
    }
}
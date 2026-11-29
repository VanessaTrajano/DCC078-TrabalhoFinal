package br.com.gestaocontratos.operacoes;

public class EstrategiaTributariaFactory {

    public static EstrategiaTributaria obterEstrategia(String nomeEstrategia) {
        Class<?> classe;
        Object objeto;
        try {
            classe = Class.forName("br.com.gestaocontratos.operacoes." + nomeEstrategia);
            objeto = classe.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Estratégia inexistente");
        }
        if (!(objeto instanceof EstrategiaTributaria)) {
            throw new IllegalArgumentException("Estratégia inválida");
        }
        return (EstrategiaTributaria) objeto;
    }
}
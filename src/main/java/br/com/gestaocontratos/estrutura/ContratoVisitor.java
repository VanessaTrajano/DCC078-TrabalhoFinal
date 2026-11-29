package br.com.gestaocontratos.estrutura;

public interface ContratoVisitor {
    void visitarSecao(SecaoContrato secao);
    void visitarClausula(Clausula clausula);
}
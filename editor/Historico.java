package editor;
import instrucoes.*;

public class Historico {
    private Versao versaoRaiz;
    private Versao versaoAtual;
    private int idAtual;

    private boolean estaVazia(){
        return versaoRaiz.instrucao == null;
    }

    public Historico(){
        idAtual = 0;
        versaoRaiz = new Versao(idAtual, null);
        versaoAtual = versaoRaiz;
    }


    public void add(Instrucao instrucao){
        if (estaVazia()){
            versaoAtual = new Versao(0, instrucao);
            idAtual = 0;
            return;
        }

        Versao novaVersao = new Versao(++idAtual, instrucao);
        novaVersao.pai = versaoAtual;

        if (versaoAtual.filhoRecente == null){
            versaoAtual.filhoRecente = novaVersao;
            versaoAtual = versaoAtual.filhoRecente;

        } else {
            versaoAtual.irmaoAnterior = versaoAtual.filhoRecente;
            versaoAtual.filhoRecente = novaVersao;
            versaoAtual = versaoAtual.filhoRecente;
        }
    }

    public void undo(Documento doc){
        if (versaoAtual == versaoRaiz) throw new IllegalStateException("Não há nada no histórico para desfazer.");

        versaoAtual.instrucao.desfazer(doc);
        versaoAtual = versaoAtual.pai;
    }

    public void redo(Documento doc){
        if (versaoAtual.filhoRecente == null) throw new IllegalStateException("Não há nada no histórico para refazer.");

        versaoAtual.filhoRecente.instrucao.executar(doc);
        versaoAtual = versaoAtual.filhoRecente;
    }

    private class Versao {
        final private int id;
        final private Instrucao instrucao;
        private Versao pai;
        private Versao filhoRecente;
        private Versao irmaoAnterior;

        public Versao(int id, Instrucao instrucao){
            this.id = id;
            this.instrucao = instrucao;
        }
    }
}

package editor;
import instrucoes.*;

public class Historico {
    private Versao versaoRaiz;
    private Versao versaoAtual;
    private int idAtual;

    private boolean estaVazia(){
        return versaoRaiz == null;
    }

    public void add(Instrucao instrucao){
        if (estaVazia()){
            versaoAtual = new Versao(0, instrucao);
            idAtual = 0;
            return;
        }

        Versao novaVersao = new Versao(++idAtual, instrucao);
        novaVersao.pai = versaoAtual;

        if (versaoAtual.primeiroFilho == null){
            versaoAtual.primeiroFilho = novaVersao;
            versaoAtual = versaoAtual.primeiroFilho;

        } else {
            Versao atual = versaoAtual.primeiroFilho;
            while (atual.proximoIrmao != null) {
                atual = atual.proximoIrmao;
            }
            atual.proximoIrmao = novaVersao;
            versaoAtual = atual.proximoIrmao;
        }
    }

    public void undo(Documento doc){
            if (versaoAtual == versaoRaiz) throw new IllegalStateException("Não há nada no histórico para desfazer.");

            versaoAtual.instrucao.desfazer(doc);
            versaoAtual = versaoAtual.pai;
        }

    private class Versao {
        final private int id;
        final private Instrucao instrucao;
        private Versao pai;
        private Versao primeiroFilho;
        private Versao proximoIrmao;

        public Versao(int id, Instrucao instrucao){
            this.id = id;
            this.instrucao = instrucao;
        }
    }
}

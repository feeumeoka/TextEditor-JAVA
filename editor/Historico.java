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
        if (versaoAtual == null){
            versaoAtual = new Versao(0, instrucao);
            versaoRaiz = versaoAtual;
            idAtual = 0;
        }

        Versao novaVersao = new Versao(idAtual++, instrucao);

        if (versaoAtual.primeiroFilho == null){
            versaoAtual.primeiroFilho = novaVersao;
        } else {
            Versao atual = versaoAtual.primeiroFilho;
            while (atual.proximoIrmao != null) {
                atual = atual.proximoIrmao;
            }
            atual.proximoIrmao = novaVersao;
        }

        
    }


    private class Versao {
        final private int id;
        final private Instrucao instrucao;
        private Versao primeiroFilho;
        private Versao proximoIrmao;

        public Versao(int id, Instrucao instrucao){
            this.id = id;
            this.instrucao = instrucao;
        }
    }
}

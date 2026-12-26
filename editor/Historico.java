package editor;
import instrucoes.*;

public class Historico {
    final private Versao versaoRaiz;
    private Versao versaoAtual;
    private int idRecente;

    public Historico(){
        idRecente = 0;
        versaoRaiz = new Versao(0, null);
        versaoAtual = versaoRaiz;
    }

    public String history(){
        StringBuilder sb = new StringBuilder();
        percorrerHistorico(versaoRaiz, 0, sb);
        return sb.toString();
    }

    private void percorrerHistorico(Versao v, int profundidade, StringBuilder sb){
        sb.append("  ".repeat(profundidade));
        sb.append(v.id).append(" ");
        if(v.instrucao == null) {
            sb.append("(inicio)");
        } else {
            sb.append(v.instrucao.toString());
        }

        if(v == versaoAtual) sb.append("(atual)");
        sb.append("\n");

        for(Versao filho = v.filhoRecente; filho != null; filho = filho.irmaoAnterior){
            percorrerHistorico(filho, profundidade + 1, sb);
        }
    }

    public void add(Instrucao instrucao){
        Versao novaVersao = new Versao(++idRecente, instrucao);
        novaVersao.pai = versaoAtual;

        Versao antigoRecente = versaoAtual.filhoRecente;
        novaVersao.irmaoAnterior = antigoRecente;
        versaoAtual.filhoRecente = novaVersao;
        versaoAtual = versaoAtual.filhoRecente;
    }
    
    public void goTo (int idVersao, Documento doc ) {
        if(idVersao < 0 || idVersao > idRecente) throw new IllegalArgumentException("ID inválido.");
        Versao destino = buscar(versaoRaiz, idVersao);
        if(destino == versaoAtual) return;
        if(destino == null) throw new IllegalArgumentException("ID inválido.");
        while (versaoAtual != versaoRaiz){
            undo(doc);
        }
        refazerAte(destino, doc);
    }

    private Versao buscar(Versao v, int id){
        if(v.id == id) return v;
        for(Versao filho = v.filhoRecente; filho != null; filho = filho.irmaoAnterior){
            Versao buscada = buscar(filho, id);
            if (buscada != null) return buscada;
        }
        return null;
    }

    private void refazerAte(Versao v, Documento doc){
        if(v == versaoRaiz) return;
        refazerAte(v.pai, doc);
        v.instrucao.executar(doc);
        versaoAtual = v;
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

package instrucoes;
import editor.Alteracao;
import editor.Documento;

public class SubstituirTudo implements Instrucao {
    private Alteracao alteracoes;
    final private String termo;
    final private String novoTexto;

    public SubstituirTudo(String termo, String novoTexto){
        this.termo = termo;
        this.novoTexto = novoTexto;
    }

    @Override 
    public void executar(Documento doc){
        alteracoes = doc.substituirTudo(termo, novoTexto);
    }

    @Override 
    public void desfazer(Documento doc){
        while(alteracoes != null){
            doc.alterarLinha(alteracoes.getPosicao(), alteracoes.getTextoAntigo());
            alteracoes = alteracoes.getProximo();   
        }
    }

    @Override
    public String toString(){
        return "SubstituirTudo (" + termo + " -> " + novoTexto + ", " + alteracoes.getQuantidade() + " vezes)"; 
    } 
}
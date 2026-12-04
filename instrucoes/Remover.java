package instrucoes;
import editor.Documento;
public class Remover implements Instrucao{
    
    private int posicao;
    private String texto;

    public Remover(int posicao){
        this.posicao = posicao;
    }

    @Override
    public void executar(Documento doc){
        texto = doc.removerPosicao(posicao);
    }

    @Override 
    public void desfazer(Documento doc){
        doc.inserirPosicao(texto, posicao);
    }
}

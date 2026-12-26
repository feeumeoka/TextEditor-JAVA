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
        if(doc.estaVazia()){
            doc.inserirInicio(texto);
            return;
        }
        doc.inserirPosicao(texto, posicao);
    }

    @Override
    public String toString(){
        return "Remover (" + (posicao + 1) + " - " + texto + ")"; 
    } 
}

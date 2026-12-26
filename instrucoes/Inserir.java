package instrucoes;
import editor.Documento;
public class Inserir implements Instrucao{
    private int posicao;
    private String texto;

    public Inserir(int posicao, String texto){
        this.posicao = posicao;
        this.texto = texto;
    }

    @Override 
    public void executar(Documento doc){
        doc.inserirPosicao(texto, posicao);
    }

    @Override 
    public void desfazer(Documento doc){
        doc.removerPosicao(posicao);
    }

    @Override
    public String toString(){
        return "Inserir (" + (posicao + 1) + " - " + texto + ")"; 
    } 
}

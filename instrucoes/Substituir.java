package instrucoes;
import editor.Documento;
public class Substituir implements Instrucao {
    
    private int posicao;
    private String textoAntigo;
    private String textoNovo;

    public Substituir(int posicao, String textoNovo){
        this.posicao = posicao;
        this.textoNovo = textoNovo;
    }

    @Override 
    public void executar(Documento doc){
        textoAntigo = doc.alterarLinha(posicao, textoNovo);
    }

    @Override 
    public void desfazer(Documento doc){
        doc.alterarLinha(posicao, textoAntigo);
    }

    @Override
    public String toString(){
        return "Substituir (" + (posicao + 1) + " - " + textoAntigo + ", por: " + textoNovo + ")"; 
    } 
}

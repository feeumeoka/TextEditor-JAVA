package editor;

public class Alteracao {

    private Alteracao inicio;
    private final int posicao;
    private final String textoAntigo;
    private Alteracao proximo;
    private int quantidade;
    
    public Alteracao(){
        this.posicao = 0;
        this.textoAntigo = null;
    }
    
    public int getQuantidade() {
        return quantidade;
    }

    public int getPosicao() {
        return posicao;
    }

    public String getTextoAntigo() {
        return textoAntigo;
    }

    public Alteracao getProximo() {
        return proximo;
    }

    public Alteracao(int posicao, String textoAntigo){
        this.posicao = posicao;
        this.textoAntigo = textoAntigo;
    }

    public void adicionarAlteracao(int posicao, String texto){
        Alteracao novo = new Alteracao(posicao, texto);
        if(inicio == null){
            inicio = novo;
            quantidade++;
            return;
        }
        novo.proximo = inicio;
        inicio = novo;
        quantidade++;
    }
    
}

package editor;
import instrucoes.*;

public class Editor{
    final private Documento documento;
    final private Historico historico;

    public Editor(){
        documento = new Documento();
        historico = new Historico();
    }

    public void escrever(int posicao, String texto){
        if(texto == null) throw new IllegalArgumentException("Texto inválido");
        if(posicao < 0 || posicao > documento.getquantidadeLinhas()) throw new IllegalArgumentException("Posição inválida");
    
        Instrucao inserir = new Inserir(posicao, texto);
        inserir.executar(documento);
        historico.add(inserir);
    }

    public void apagar(int posicao){
        if(documento.estaVazia()) throw new IllegalArgumentException("Documento já está vazio.");
        if(posicao < 0 || posicao > documento.getquantidadeLinhas()) throw new IllegalArgumentException("Posição inválida");
        
        Instrucao remover = new Remover(posicao);
        remover.executar(documento);
        historico.add(remover);
    }

    public void substituir(int posicao, String texto){
        if(texto == null) throw new IllegalArgumentException("Texto inválido");
        if(posicao < 0 || posicao > documento.getquantidadeLinhas()) throw new IllegalArgumentException("Posição inválida");
    
        Instrucao substituir = new Substituir(posicao, texto);
        substituir.executar(documento);
        historico.add(substituir);
    }

    public void undo(int posicao){
        if(documento == null) throw new IllegalArgumentException("Não há documento para desfazer algo.");
        if(posicao < 0 || posicao > documento.getquantidadeLinhas()) throw new IllegalArgumentException("Posição inválida");    }
        
        historico.undo(documento);

}

package editor;
import instrucoes.*;

public class Editor{
    final private Documento documento;
    final private Historico historico;
    private int cursor;

    public Editor(){
        documento = new Documento();
        historico = new Historico();
        cursor = 0;
    }

    public void escrever(int posicao, String texto){
        if(texto == null) throw new IllegalArgumentException("Texto inválido");
        if(posicao < 0 || posicao > documento.getquantidadeLinhas()) throw new IllegalArgumentException("Posição inválida");

        Instrucao inserir = new Inserir(posicao, texto);
        inserir.executar(documento);
        historico.add(inserir);
        cursor = posicao + 1;
    }

    public void escrever(String texto){
        if(texto == null) throw new IllegalArgumentException("Texto inválido");

        Instrucao inserir = new Inserir(cursor, texto);
        inserir.executar(documento);
        historico.add(inserir);
        cursor++;
    }


    public void apagar(int posicao){
        if(documento.estaVazia()) throw new IllegalArgumentException("Documento já está vazio.");
        if(posicao < 0 || posicao > documento.getquantidadeLinhas()) throw new IllegalArgumentException("Posição inválida");
        
        Instrucao remover = new Remover(posicao);
        cursor = posicao - 1;
        if(cursor <= 0) throw new IllegalArgumentException("Não há linha acessivel.");

        remover.executar(documento);
        historico.add(remover);
    }

    public void apagar(){
        if(documento.estaVazia()) throw new IllegalArgumentException("Documento já está vazio.");
        
        Instrucao remover = new Remover(cursor);
        cursor--;
        if(cursor <= 0) throw new IllegalArgumentException("Não há linha acessivel.");

        remover.executar(documento);
        historico.add(remover);
        
    }

    public void substituir(int posicao, String texto){
        if(texto == null) throw new IllegalArgumentException("Texto inválido");
        if(posicao < 0 || posicao > documento.getquantidadeLinhas()) throw new IllegalArgumentException("Posição inválida");
    
        Instrucao substituir = new Substituir(posicao, texto);
        substituir.executar(documento);
        historico.add(substituir);
        cursor = posicao + 1;
    }

    public void substituir(String texto){
        if(texto == null) throw new IllegalArgumentException("Texto inválido");
    
        Instrucao substituir = new Substituir(cursor, texto);
        substituir.executar(documento);
        historico.add(substituir);
        cursor++;
    }

    public void undo(){        
        historico.undo(documento);
        if(cursor-- < 0) { cursor = 0; } 
        else { cursor--; }
    }

    public void redo(){
        historico.redo(documento);
        if(cursor-- > documento.getquantidadeLinhas()) { cursor = documento.getquantidadeLinhas(); } 
        else { cursor++; }
    }
}

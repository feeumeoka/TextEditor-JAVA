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

    private void ajustarCursor(){
        int min = Math.min(cursor, documento.getquantidadeLinhas());
        cursor = (cursor < 0) ? 0 : min;
    }

    public void irParaLinha(int posicao){
        if (posicao < 0 || posicao > documento.getquantidadeLinhas()) throw new IllegalArgumentException("Posição inválida.");
        cursor = posicao;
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
        escrever(cursor, texto);
    }


    public void apagar(int posicao){
        if(documento.estaVazia()) throw new IllegalArgumentException("Documento já está vazio.");
        if(posicao < 0 || posicao > documento.getquantidadeLinhas()) throw new IllegalArgumentException("Posição inválida");

        Instrucao remover = new Remover(posicao);
        remover.executar(documento);
        historico.add(remover);
        cursor = posicao;
    }

    public void apagar(){
        apagar(cursor - 1);
    }

    public void goTo(int idVersao){
        historico.goTo(idVersao, documento);
    }

    public void historico(){
        System.out.println(historico.history());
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
        substituir(cursor - 1, texto);
    }

    public void substituirTudo(String termo, String novoTexto){
        documento.substituirTudo(termo, novoTexto);
    }

    public String buscarTermo(String termo){
        return documento.procurarTermo(termo);
    }

    public void undo(){        
        historico.undo(documento);
        ajustarCursor();
    }

    public void redo(){
        historico.redo(documento);
        ajustarCursor();
    }

    public void listarDocumento(){
        System.out.println();
        System.out.println("Documento impresso:");
        documento.listarDocumento();
        System.out.println();
        System.out.println();
    }

    public int getCursor() {
        return cursor;
    }
}

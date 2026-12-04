package instrucoes;

public interface Instrucao{
    public void executar(Documento doc);
    public void desfazer(Documento doc);
}
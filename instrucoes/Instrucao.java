package instrucoes;
import editor.Documento;

public interface Instrucao{
    public void executar(Documento doc);
    public void desfazer(Documento doc);
}
package editor;

public class Documento {
    private No inicio;
    private No fim;
    private int quantidadeLinhas;

    public boolean estaVazia(){
        return inicio == null;
    }
    public int getquantidadeLinhas() {
        return quantidadeLinhas;
    }
    private No buscarNo(int posicao){
        
        if(posicao < 0 || posicao > quantidadeLinhas - 1) throw new IllegalArgumentException("Posição inválida.");

        int posicaoAtual = 0;
        No noAtual = inicio;

        while (posicao != posicaoAtual){
            noAtual = noAtual.proximo;
            posicaoAtual++;
        }

        return noAtual;

    }

    public String procurarTermo(String termo){
        if(termo.isBlank()) throw new IllegalArgumentException("Termo inválido");
        
        String valores = "";
        int posicao = 1;
        No aux = inicio;
        
        while(aux != null){
            if(aux.valor.contains(termo)){
                valores += posicao + " " + aux.valor + "\n";
            }
            posicao++;
            aux = aux.proximo;
        }
        
        return valores;
    }

    public Alteracao substituirTudo(String termo, String novoTexto){
        if(termo.isBlank()) throw new IllegalArgumentException("Termo de busca inválido.");
        if(novoTexto.isBlank()) throw new IllegalArgumentException("texto inválido.");
        
        Alteracao alt = new Alteracao();
        int posicao = 1;
        No aux = inicio;
        
        while(aux != null){
            if(aux.valor.contains(termo)){
                alt.adicionarAlteracao(posicao, aux.valor);
                aux.valor = aux.valor.replace(termo, novoTexto);
            }
            posicao++;
            aux = aux.proximo;
        }
        return alt;
    }
    
    public void inserirInicio(String texto) {
        if (texto == null) throw new IllegalArgumentException("Texto inválido.");

        No novo = new No(texto);
        if(estaVazia()){ 
            inicio = novo;
            fim = novo;
            quantidadeLinhas++;
            return;
        }

        novo.proximo = inicio;
        novo.anterior = null;
        inicio.anterior = novo;
        inicio = novo;
        quantidadeLinhas++;
    }

    public void inserirFim(String texto) {
        if (texto == null) throw new IllegalArgumentException("Texto inválido.");
        
        No novo = new No(texto);
        if(estaVazia()) {
            inicio = novo;
            fim = novo;
            quantidadeLinhas++;
            return;
        }

        novo.proximo = null;
        novo.anterior = fim;
        fim.proximo = novo;
        fim = novo;
        quantidadeLinhas++;
    }

    public void inserirPosicao(String texto, int posicao){
        if (texto == null) throw new IllegalArgumentException("Texto inválido");
        if (posicao < 0 || posicao > quantidadeLinhas) throw new IllegalArgumentException("Posição inválida.");
        
        if (estaVazia() || posicao == 0) {
            inserirInicio(texto);
        }
        else if (posicao == quantidadeLinhas) {
            inserirFim(texto);
        }
        else {
            No novo = new No(texto);
            No atual = buscarNo(posicao);

            No aux = atual.anterior;
            novo.proximo = atual;
            novo.anterior = atual.anterior;

            aux.proximo = novo;
            atual.anterior = novo;

            quantidadeLinhas++;
        }
        
    }
    
    public String removerInicio(){
        if(estaVazia()) return null;
        if(inicio.proximo == null){
            String save = inicio.valor;
            inicio = null;
            fim = null;
            quantidadeLinhas--;
            return save;
        }        
        
        String save = inicio.valor;
        inicio = inicio.proximo;
        inicio.anterior = null;
        quantidadeLinhas--;
        return save;
    }

    public String removerFim(){
        if(estaVazia()) return null;
        if(inicio.proximo == null) {
            String save = inicio.valor;
            inicio = null;
            fim = null;
            quantidadeLinhas--;
            return save;
        }
        
        String save = fim.valor;
        fim = fim.anterior;
        fim.proximo = null;
        quantidadeLinhas--;
        return save;
    }

    public String removerPosicao(int posicao){
        if (estaVazia()) return null;
        if (posicao < 0 || posicao > quantidadeLinhas) throw new IllegalArgumentException("Posição inválida.");
        
        if(posicao == 0){
            String valor = removerInicio();
            return valor;
        }
        else if(posicao == quantidadeLinhas - 1){
            String valor = removerFim();
            return valor;
        }
        else {
        No atual = buscarNo(posicao);

        atual.proximo.anterior = atual.anterior;
        atual.anterior.proximo = atual.proximo;
        quantidadeLinhas--;

        return atual.valor;
        }
    }

    public String alterarLinha(int linhaEscolhida, String novoTexto){
        if(novoTexto == null) throw new IllegalArgumentException("Erro: Não foi informado nenhum texto.");
        if(estaVazia()) throw new IllegalArgumentException("Erro: Não há nada no documento.");

        No posicao = buscarNo(linhaEscolhida);
        String save = posicao.valor;
        posicao.valor = novoTexto;
        
        return save;
    }

    public void listarDocumento(){
        if(estaVazia()) return;

        No aux = inicio;
        int i = 0;
        while(aux != null){
            System.out.println(++i + " " + aux.valor);
            aux = aux.proximo;
        }
    }
    public void imprimir(){
        No aux = inicio;
        while(aux != null){
            System.out.println(aux.valor);
            aux = aux.proximo;
        }
    }

    class No {
        private String valor;
        private No proximo;
        private No anterior;

        public No(String valor){
            this.valor = valor;
            this.proximo = null;
            this.anterior = null;
        }
    }
}

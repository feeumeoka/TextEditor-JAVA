public class Documento {
    private No inicio;
    private No fim;
    private int quantidadeLinhas;
    
    public void inserirInicio(String texto) {
        No novo = new No(texto);
        if(estaVazia()){ 
            inicio = novo;
            fim = novo;
            quantidadeLinhas++;
            return;
        }

        novo.proximo = inicio;
        novo.anterior = null;
        inicio = novo;
        quantidadeLinhas++;

    }

    public String removerinicio(){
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

    public void moverLinha(int linhaEscolhida, int linhaDestino){
        if(estaVazia() || linhaEscolhida > quantidadeLinhas || linhaDestino > quantidadeLinhas) {
            throw new IllegalArgumentException("Erro: Linha impossível de ser encontrada.");
        }

        No destino = inicio;
        No escolhido = inicio;

        int linhas = 1;
        while (escolhido != null && linhas != linhaEscolhida){
            escolhido = escolhido.proximo;
            linhas += 1;
        }

        linhas = 1;
        while (destino != null && linhas != linhaDestino){
            destino = destino.proximo;
            linhas += 1;
        }

        if(destino == null || escolhido == null) {
            throw new IllegalArgumentException("Erro: Linha não foi encontrada ");
        }
        
        if(linhaEscolhida == quantidadeLinhas){
            escolhido.proximo.anterior = escolhido.anterior;
            escolhido.anterior.proximo = null;
        }
        if(linhaDestino == quantidadeLinhas) {
            No temp = escolhido.proximo;
            escolhido.proximo.anterior = escolhido.anterior;
            escolhido.anterior.proximo = temp;

            escolhido.proximo = destino.proximo;
            escolhido.anterior = destino;
            destino.proximo = escolhido;
        }
        if(linhaEscolhida == linhaDestino) return;
        if(linhaEscolhida == 1) {
            String save = removerinicio();
            No novo = new No(save);

            novo.proximo = destino.proximo;
            novo.anterior = destino;
            destino.proximo.anterior = novo;
            destino.proximo = novo;
        }

        No temp = escolhido.proximo;
        escolhido.proximo.anterior = escolhido.anterior;
        escolhido.anterior.proximo = temp;

        escolhido.proximo = destino.proximo;
        escolhido.anterior = destino;
        destino.proximo.anterior = escolhido;
        destino.proximo = escolhido;
        
        
        

    }


    public void inserirFim(String texto) {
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

    public String alterarLinha(int linhaEscolhida, String novoTexto){
        if(novoTexto == null) throw new IllegalArgumentException("Erro: Não foi informado nenhum texto.");
        if(estaVazia()) throw new IllegalArgumentException("Erro: Não há nada no documento.");
        No novo = new No(novoTexto);
        
        if(inicio.proximo == null || linhaEscolhida == 1) {
            String save = inicio.valor;
            inicio.proximo.anterior = novo;
            novo.proximo = inicio.proximo;
            novo.anterior = null;
            inicio = novo;
            return save;
        } else if(inicio.proximo == null && linhaEscolhida > 1) {
            throw new IllegalArgumentException("Erro: A linha informada não existe");
        }

        if(linhaEscolhida == quantidadeLinhas){
            String save = removerFim();
            inserirFim(novoTexto);
            return save;
        }
        
        int linhas = 1;
        No aux = inicio;
        while (aux.proximo != null && linhas != linhaEscolhida) {
            aux = aux.proximo;
            linhas += 1;
        }

        if(linhas < linhaEscolhida) throw new IllegalArgumentException("Erro: A linha informada não existe");

        String save = aux.valor;

        aux.proximo.anterior = novo;
        aux.anterior.proximo = novo;
        novo.proximo = aux.proximo;
        novo.anterior = aux.anterior;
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

    public boolean estaVazia(){
        return inicio == null;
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

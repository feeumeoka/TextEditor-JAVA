public class Historico {
    private Versao versaoRaiz;
    private Versao versãoAtual;

    private boolean estaVazia(){
        return versaoRaiz == null;
    }

    private class Versao {
        private String conteudo;
        private int id;
        private Versao pai;
        private Versao filho;


        public Versao(String conteudo){
            this.conteudo = conteudo;
            this.id += 1;

        }

    }
}

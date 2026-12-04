package editor;

public class Main {
    public static void main(String[] args) {

        Documento documento = new Documento();
        
        // Testes unitários documento:
        // Adicionar um elemento:

        System.out.println("Adicionar um elemento");
        documento.inserirFim("Hello world");
        documento.imprimir();
        System.out.println();

        System.out.println("O documento está vazio? " + documento.estaVazia());

        System.out.println();
        // Testar a Funcionalidade de listar as linhas com um elemento:
        System.out.println("Funcionalidade de listar as linhas com um elemento");
        documento.listarDocumento();

        System.out.println();
        // Remover todos os elementos:
        System.out.println("Remover todos os elementos");
        documento.removerFim();
        documento.imprimir();
        System.out.println();
        System.out.println("O documento está vazio? " + documento.estaVazia());
        System.out.println();

        // Testar a Funcionalidade de listar as linhas sem elementos:
        System.out.println("Funcionalidade de listar as linhas sem elemento");
        documento.listarDocumento();
        System.out.println();
        // Adicionar mais de um elemento:
        System.out.println("Add mais de um elemento:");
        documento.inserirFim("Tudo certo com vc?");
        documento.inserirFim("Sim e vc?");
        documento.inserirFim("claro");
        documento.inserirFim("como vai a vida?");
        documento.imprimir();
        System.out.println();
        System.out.println("O documento está vazio? " + documento.estaVazia());

        System.out.println();

        // Remover o ultimo elemento adicionado:
        System.out.println("Remover o ultimo elemento adicionado");
        documento.removerFim();
        documento.imprimir();

        // Testar a Funcionalidade de listar as linhas:
        System.out.println("Testar o listar as linhas");
        documento.listarDocumento();

        System.out.println();

        // Testar a Funcionalidade de alterar linhas:

        // Testa alterando o ultimo elemento
        System.out.println("testar a funcionalidade de alterar linhas:");
        System.out.println("Alterar ultimo elemento:");
        documento.alterarLinha(2, "Estou pessimo");
        documento.imprimir();

        System.out.println();

        // Testa alterando o primeiro elemento:
        System.out.println("Alterar primeiro elemento: ");
        documento.alterarLinha(0, "Fala meu mano, blz?");
        documento.imprimir();

        System.out.println();

        // Testa alterando o meio:

        System.out.println("Alterar o meio:");
        documento.alterarLinha(1, "To bem mano, e oce?");
        documento.imprimir();

        System.out.println();

        System.out.println("Testar o mover linha: ");
        System.out.println("Mover o primeiro até o ultimo:");
        documento.moverLinha(0, 2);
        documento.imprimir();


        System.out.println();

        System.out.println("Mover o primeiro até o meio:");
        documento.moverLinha(0,1);
        documento.imprimir();

        System.out.println();

        System.out.println("Mover o meio até o fim:");
        documento.moverLinha(1, 2);
        documento.imprimir();
        
        System.out.println();

        System.out.println("Mover o meio até o primeiro:");
        documento.moverLinha(1, 0);
        documento.imprimir();

        System.out.println();

        System.out.println("Mover o fim até o meio:");
        documento.moverLinha(2,1);
        documento.imprimir();

        System.out.println();

        System.out.println("Mover o fim até o primeiro:");
        documento.moverLinha(2, 0);
        documento.imprimir();
    }    
}

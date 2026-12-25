package editor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Editor editor = new Editor();
        boolean continuar = true;

        do {
            System.out.println("""
            1. Escrever
            2. Apagar
            3. Substituir
            4. Retroceder
            5. Refazer""");
            int escolha = sc.nextInt();

            switch (escolha) {
                case 1:
                    String escrever = sc.next();
                    editor.escrever(escrever);
                    break;
                case 2:
                    editor.apagar();
                    break;
                case 3:
                    String novoTexto = sc.next();
                    editor.substituir(novoTexto);
                    break;
                case 4:
                    editor.undo();
                    break;
                case 5:
                    editor.redo();
                    break;
                default:
                    throw new AssertionError();
            }


            System.out.println("Deseja continuar? (S/N)");
            String opcao = sc.next();
            if (opcao.toLowerCase().compareTo("n") == 0){
                continuar = false;
            }

        } while (continuar);
        
    }    
}

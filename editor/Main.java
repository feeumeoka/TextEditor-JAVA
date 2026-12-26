package editor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Editor editor = new Editor();
        boolean continuar = true;

        while (continuar) {
            editor.listarDocumento();
            System.out.println("""
                Escolha uma das opções:
                1. Escrever
                2. Substituir
                3. Apagar
                4. Retroceder
                5. Refazer
                6. Ver histórico de versões
                7. Ir para versão
                8. Sair""");

            try{
                int escolha = Integer.parseInt(sc.nextLine());
                switch (escolha) {
                    case 1 -> {
                        Integer posicao = lerPosicaoOpcional(sc);
                        String texto = lerTexto(sc);
                        if(posicao == null)  {
                            editor.escrever(texto);
                        } else {
                            editor.escrever(posicao, texto);
                        }
                    }
                    case 2 -> {
                        Integer posicao = lerPosicaoOpcional(sc);
                        String texto = lerTexto(sc);
                        if(posicao == null)  {
                            editor.substituir(texto);
                        } else {
                            editor.substituir(posicao, texto);
                        }
                    }
                    case 3 -> {
                        Integer posicao = lerPosicaoOpcional(sc);
                        if(posicao == null)  {
                            editor.apagar();
                        } else {
                            editor.apagar(posicao);
                        }
                    }

                    case 4 -> editor.undo();
                    case 5 -> editor.redo();
                    case 6 -> editor.historico();
                    case 7 -> {
                        int versao = lerVersao(sc);
                        editor.goTo(versao);
                    }
                    case 8 -> continuar = false;
                    default -> System.out.println("Opção inválida");        
                }
            } catch(NumberFormatException erro){
                System.out.println("Digite um número válido: " + erro.getMessage());
            } catch(IllegalArgumentException | IllegalStateException erro) {
                System.out.println("Erro: " + erro.getMessage());
            }
    }
}
    
    private static Integer lerPosicaoOpcional(Scanner sc){
        System.out.println("Posição (Enter para usar o cursor): ");
        String linha = sc.nextLine().trim();
        if (linha.isEmpty()) return null;
        return Integer.parseInt(linha) - 1;
    }

    private static int lerVersao(Scanner sc){
        System.out.println("Versão selecionada: ");
        return Integer.parseInt(sc.nextLine());
    }

    private static String lerTexto(Scanner sc){
        System.out.println("Texto: ");
        return sc.nextLine();
    }
    
}

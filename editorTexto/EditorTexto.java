package editorTexto;

import java.util.Scanner;

public class EditorTexto {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Historico historico = new Historico();

        while(true){
            exibirMenu();
            int opcao = entrada.nextInt();
            entrada.nextLine();

            if(opcao == 0){
                break;
            }

            switch(opcao) {
                case 1:
                    System.out.println("Digite a palavra que deseja salvar: ");
                    String palavra = entrada.nextLine();

                    historico.adicionar(palavra);
                    break;
                case 2:
                    historico.desfazer();
                    break;
                case 3:
                    historico.refazer();
                    break;
                case 4:
                    historico.exibir();
                    break;
                default:
                    System.out.println("Opção inválida. Digite novamente.");
                    break;
            }


        }

    }

    private static void exibirMenu(){
        System.out.println("------------ MENU ------------");
        System.out.println("1 - Adicionar uma palavra.");
        System.out.println("2 - Desfazer adição de palavra.");
        System.out.println("3 - Refazer adição de palavra.");
        System.out.println("4 - Exibir palavras.");
        System.out.println("0 - Sair.");
        System.out.println("Digite sua opção: ");
    }

}

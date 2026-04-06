package editorTexto;

import java.util.LinkedList;

public class Historico {

    private LinkedList<String> textos;
    private LinkedList<String> textosHistorico;

    public Historico() {
        textos = new LinkedList<>();
        textosHistorico = new LinkedList<>();
    }

    public void adicionar(String texto){
        textos.push(texto);
    }

    public void desfazer() {
        if(textos.isEmpty()) {
            System.out.println("Não é possível desfazer! Não há textos sendo editados.");
            System.out.println("Stack underflow.");
            System.out.println();
            return;
        }
        textosHistorico.push(textos.getFirst());
        textos.pop();
    }

    public void refazer(){
        if(textosHistorico.isEmpty()) {
            System.out.println("Não é possível refazer! Não há textos que foram desfeitos.");
            System.out.println("Stack underflow.");
            System.out.println();
            return;
        }
        textos.push(textosHistorico.getFirst());
        textosHistorico.pop();
    }

    public void exibirLista(){
        for(String texto : textos){
            System.out.println(texto);
        }
        System.out.println();
    }

    public void exibir(){
        for(String texto : textos){
            System.out.print(texto + " ");
        }
    }


}

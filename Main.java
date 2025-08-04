package Jogo;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static String selectWord(){
        String[] words = {"amor", "amizade", "computador", "cafe", "carro", "felicidade", "tristeza", "alegria", "livro",
                "programador", "internet", "teclado", "janela", "porta", "animal", "sol", "lua", "floresta", "cidade",
                "tempo", "chuva", "neve", "vento", "terra", "fogo", "agua", "montanha", "praia", "ceu", "estrela",
                "paz", "guerra", "heroi", "vilao", "nuvem", "relampago", "relogio", "telefone", "papel", "caneta",
                "estudante", "professor", "escola", "universidade", "matematica", "historia", "fisica", "quimica",
                "coracao", "mente", "sonho", "esperanca", "verdade", "mentira", "coragem", "medo", "trabalho",
                "descanso", "viagem", "ferias", "passado", "futuro", "presente", "palavra", "frase",
                "musica", "filme", "serie", "jogo", "bola", "campo", "gol", "bicicleta", "aviao", "barco",
                "onibus", "caminhao", "estrada", "transito", "ponte", "hospital", "farmacia", "remedio", "doenca",
                "saude", "comida", "bebida", "pao", "leite", "queijo", "doce", "salgado", "fruta", "carne"
        };

        return words[(int)Math.floor(Math.random()*words.length)];
    }

    public static char[] emptyString(int length){
        char[] word = new char [length];
        for(byte i = 0; i<length;i++){
            word[i] = '_';
        }
        return word;
    }

    public static boolean verifyWin(char[] guess){
        for(char c : guess){
            if (c == '_'){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        String target = selectWord();
        char[] emptyString = emptyString(target.length());

        int tries = 6;
        boolean gameWon = false;

        while(tries>0){
            System.out.println(emptyString);
            System.out.println("Vidas restantes: " + tries);
            System.out.println("Insira um caractere:");
            char guess = read.next().charAt(0);
            read.nextLine();

            boolean letraEncontrada = false;
            for(byte i = 0; i<target.length(); i++){
                if(target.charAt(i) == guess){
                    emptyString[i] = guess;
                    letraEncontrada = true;
                }
            }

            if(!letraEncontrada){
                tries--;
            }

            if(verifyWin(emptyString)){
                System.out.println(target);
                System.out.println("Parabéns, você acertou!");
                break;
            }
        }
        System.out.println("A palavra era: " +target);
    }
}

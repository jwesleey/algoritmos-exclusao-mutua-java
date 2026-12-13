package jw.study;

public class Algoritmo1 {

    static volatile char vez;

    public static void processoA() {
        while (true) {

            while (vez == 'B') {
                // Não faz nada
            }

            regiaoCriticaA();
            vez = 'B';
            processamentoA();
        }
    }

    public static void processoB() {
        while (true) {
            while (vez == 'A') {
                // Não faz nada
            }

            regiaoCriticaB();
            vez = 'A';
            processamentoB();
        }
    }


    public static void regiaoCriticaA() {
        System.out.println("Região crítica A");
    }

    public static void regiaoCriticaB() {
        System.out.println("Região crítica B");
    }

    public static void processamentoA() {
        System.out.println("Processamento A");
    }

    public static void processamentoB() {
        System.out.println("Processamento B");
    }

    public static void main(String[] args) {

        vez = 'A';

        Thread A = new Thread(() -> processoA());
        Thread B = new Thread(() -> processoB());

        A.start();
        B.start();
    }

}

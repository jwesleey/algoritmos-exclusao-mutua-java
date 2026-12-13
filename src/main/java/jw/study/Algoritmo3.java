package jw.study;

public class Algoritmo3 {

    static volatile boolean CA;
    static volatile boolean CB;

    public static void processoA() {
        while (true) {

            CA = true;

            while (CB) {
                // Não faz nada
            }

            regiaoCriticaA();
            CA = false;
            processamentoA();
        }
    }

    public static void processoB() {
        while (true) {

            CB = true;

            while (CA) {
                // Não faz nada
            }

            regiaoCriticaB();
            CB = false;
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

        CA = false;
        CB = false;

        Thread A = new Thread(() -> processoA());
        Thread B = new Thread(() -> processoB());

        A.start();
        B.start();
    }
}

package jw.study;

public class AlgoritmoDePeterson {

    static volatile boolean CA;
    static volatile boolean CB;
    static volatile char vez;

    public static void processoA() {

        while (true) {
            CA = true;
            vez = 'B';

            while (CB && vez == 'B') {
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
            vez = 'A';

            while (CA && vez == 'A') {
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

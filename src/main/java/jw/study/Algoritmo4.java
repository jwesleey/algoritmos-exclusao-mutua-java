package jw.study;

public class Algoritmo4 {
    static volatile boolean CA;
    static volatile boolean CB;

    public static void processoA() {
        while (true) {

            CA = true;

            while (CB) {
                CA = false;
                esperar();
                CA = true;
            }

            regiaoCriticaA();
            CA = false;
        }
    }

    public static void processoB() {

        while (true) {

            CB = true;

            while (CA) {
                CB = false;
                esperar();
                CB = true;
            }

            regiaoCriticaB();
            CB = false;
        }
    }

    public static void regiaoCriticaA() {
        System.out.println("Região crítica A");
    }

    public static void regiaoCriticaB() {
        System.out.println("Região crítica B");
    }

    public static void esperar() {
        try {
            Thread.sleep((int) (Math.random() * 100));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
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

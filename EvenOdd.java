class EvenOdd extends Thread {
    int n;

    EvenOdd(int n) {
        this.n = n;
    }

    public void run() {
        if (n % 2 == 0) {
            System.out.println(n + " is Even");
        } else {
            System.out.println(n + " is Odd");
        }
    }

    public static void main(String[] args) {
        EvenOdd t1 = new EvenOdd(10);
        EvenOdd t2 = new EvenOdd(7);

        t1.start();
        t2.start();
    }
}
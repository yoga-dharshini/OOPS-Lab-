package eight;
class Runner extends Thread {
    static boolean hasWinner = false;  
    String name;
    int delay;
    Runner(String name, int delay) {
        this.name = name;
        this.delay = delay;
    }
    public void run() {
        for (int i = 1; i < 10; i++) {
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        synchronized (Runner.class) {
            System.out.println(name + " Finished!");  
            if (!hasWinner) {                          
                hasWinner = true;
                System.out.println(name + " Wins the Race!");
            }
        }
    }
}
public class prep10 {
    public static void main(String[] args) throws InterruptedException {
        Runner a = new Runner("Runner A", 500);
        Runner b = new Runner("Runner B", 500);
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("----------------------------");
        System.out.println("Name: YOGADHARSHINI S");
        System.out.println("Reg. no: 2117250020524");
        System.out.println("----------------------------");
    }
}
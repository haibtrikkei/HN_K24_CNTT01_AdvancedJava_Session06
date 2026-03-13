package demo_tao_luong;

public class Luong1 extends Thread{
    @Override
    public void run() {
        while(true){
            System.out.println("Hello World!");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

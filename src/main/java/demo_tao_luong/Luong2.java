package demo_tao_luong;

public class Luong2 extends Thread{
    @Override
    public void run() {
        while(true){
            System.out.println("Hello K24-CNTT01");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

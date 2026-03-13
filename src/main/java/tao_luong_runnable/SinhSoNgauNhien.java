package tao_luong_runnable;

import java.util.Random;

public class SinhSoNgauNhien implements Runnable {
    @Override
    public void run() {
        Random random = new Random();
        while (true) {
            System.out.println(random.nextInt(100));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

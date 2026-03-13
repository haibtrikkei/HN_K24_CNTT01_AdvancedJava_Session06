package mot_so_luong_co_ban;

import java.util.Calendar;

public class GioHeThong extends Thread {
    @Override
    public void run() {
        while (true) {
            Calendar cl =  Calendar.getInstance();

            System.out.println("Bây giờ là: "+cl.get(Calendar.HOUR)+" giờ : "+cl.get(Calendar.MINUTE)+" phút : "+cl.get(Calendar.SECOND)+ "giây");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

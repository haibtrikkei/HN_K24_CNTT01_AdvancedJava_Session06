package dong_bo_luong;

import java.util.Random;

public class Luong2_BinhPhuongSo extends Thread {
    private SharedData data;

    public Luong2_BinhPhuongSo(SharedData data) {
        this.data = data;
    }

    @Override
    public void run() {
        //Mô tả: Thread này sau mỗi giây sẽ sinh ra 1 số ngẫu nhiên
        // Sinh số xong thì chuyển điều khiển cho thread 2
        // Gọi phương thức notify() để gọi thread 2 dậy
        // Trở về trạng thái wait

        Random random = new Random();
        while(true){
            synchronized(data){
                if(data.getControl()==2){
                    //thread 2 làm việc
                    int number = data.getNumber();

                    System.out.println("Thread 2 - Bình phương số: "+number+"^2 = "+number*number);

                    data.setControl(1);
                    data.notify();
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                }else{
                    //thread chuyển trạng thái wait
                    try {
                        data.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }
}

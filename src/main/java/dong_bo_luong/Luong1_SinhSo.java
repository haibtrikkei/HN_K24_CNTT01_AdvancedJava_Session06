package dong_bo_luong;

import java.util.Random;

public class Luong1_SinhSo extends Thread {
    private SharedData data;

    public  Luong1_SinhSo(SharedData data) {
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
                if(data.getControl()==1){
                    //thread 1 làm việc
                    int number = random.nextInt(100);
                    data.setNumber(number);

                    System.out.println("Thread 1 - Sinh số ngẫu nhiên: "+number);

                    data.setControl(2);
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

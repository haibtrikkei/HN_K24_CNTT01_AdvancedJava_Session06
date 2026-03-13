package chua_bai_dong_bo;

import java.util.Random;

public class Luong1_SinhSo extends Thread{
    private SharedData data;

    public Luong1_SinhSo(SharedData data){
        this.data=data;
    }

    @Override
    public void run() {
        Random random = new Random();

        while(true){
            synchronized(data){
                if(data.getControl()==1){
                    data.setNumber(random.nextInt(100));
                    System.out.println("Luồng 1 - Sinh số : "+data.getNumber());

                    data.setControl(2);
                    data.notify();
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }else{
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

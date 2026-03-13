package chua_bai_dong_bo;

import java.util.Random;

public class Luong2_KiemTraChanLe extends Thread{
    private SharedData data;

    public Luong2_KiemTraChanLe(SharedData data){
        this.data=data;
    }

    @Override
    public void run() {
        Random random = new Random();

        while(true){
            synchronized(data){
                if(data.getControl()==2){
                    int number=data.getNumber();
                    if(number%2==0){
                        System.out.println("Luồng 2 - Kiểm tra: "+number+" là số chẵn");
                    }else{
                        System.out.println("Luồng 2 - Kiểm tra: "+number+" là số lẻ");
                    }

                    data.setControl(1);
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

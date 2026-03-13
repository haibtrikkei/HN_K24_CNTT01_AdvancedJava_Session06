package chua_bai_dong_bo;

public class Run_DongBo {
    public static void main(String[] args) {
        SharedData data = new SharedData();

        Luong1_SinhSo luong1 = new Luong1_SinhSo(data);
        Luong2_KiemTraChanLe luong2 = new Luong2_KiemTraChanLe(data);

        luong1.start();
        luong2.start();
    }
}

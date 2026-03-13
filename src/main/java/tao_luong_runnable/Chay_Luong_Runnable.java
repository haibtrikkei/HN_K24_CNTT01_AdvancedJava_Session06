package tao_luong_runnable;

public class Chay_Luong_Runnable {
    public static void main(String[] args) {
        SinhSoNgauNhien obj = new SinhSoNgauNhien();

        Thread thread = new Thread(obj);
        thread.start();
    }
}

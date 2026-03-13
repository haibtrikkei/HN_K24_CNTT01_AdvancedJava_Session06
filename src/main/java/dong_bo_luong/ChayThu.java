package dong_bo_luong;

public class ChayThu {
    public static void main(String[] args) {
        SharedData data = new SharedData();

        Luong1_SinhSo ss = new Luong1_SinhSo(data);
        Luong2_BinhPhuongSo bp = new Luong2_BinhPhuongSo(data);

        ss.start();
        bp.start();
    }
}

package demo_vonglap_votan;

public class NhuCauXuLyLuong {
    public static void main(String[] args) {
        boolean flag = true;

        while(flag){
            System.out.println("Hello World!");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        while(true){
            System.out.println("Hello K24-CNTT01");
        }
    }
}

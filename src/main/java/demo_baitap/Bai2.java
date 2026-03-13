package demo_baitap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Bai2 extends Thread {
    private List<String> names = new ArrayList<>();
    private List<String> addresses = new ArrayList<>();

    @Override
    public void run() {
        Scanner sc;
        boolean exit = false;
        do {
            sc = new Scanner(System.in);
            System.out.println("Nhập vào họ tên bạn trong lớp: ");
            names.add(sc.nextLine());
            System.out.println("Nhập quê của bạn "+names.get(names.size()-1));
            addresses.add(sc.nextLine());

            boolean blAnswer = true;
            while(blAnswer) {
                System.out.println("Bạn có muốn nhập tiếp hay không (c/k)? ");
                char answer = sc.next().charAt(0);
                switch (answer) {
                    case 'c':
                        blAnswer = false;
                        exit = true;
                        break;
                    case 'k':
                        blAnswer = false;
                        exit = false;
                        break;
                    default:
                        System.out.println("Bạn chọn sai");
                }
            }
        } while (exit);

        Random rand = new Random();
        while (true) {
            int index = rand.nextInt(names.size());
            System.out.println("Chào bạn: "+names.get(index)+", đến từ: "+addresses.get(index));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

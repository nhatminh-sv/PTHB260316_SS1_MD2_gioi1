package exmaple;

import java.util.Scanner;

public class exc4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhập vào từ số 1  ");
        int a  = Integer.parseInt(sc.nextLine());
        System.out.print("nhập vào từ số 1  ");
        int b  = Integer.parseInt(sc.nextLine());
        System.out.print("nhập vào từ số 2  ");
        int c  = Integer.parseInt(sc.nextLine());
        System.out.print("nhập vào từ số 2  ");
        int d  = Integer.parseInt(sc.nextLine());
        //tính kết quả tử và mu số
        int tuso = a*d + c*b;
        int mauso = b*d;
        System.out.print("kết quả=  " +tuso + "/" + mauso );
        sc.close();
    }
}

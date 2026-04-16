package demo;

import java.util.Scanner;

public class ChuViDienTich_ChuNhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        float width = sc.nextFloat();
        float height = sc.nextFloat();

        float area = width * height;
        float perimeter = 2 * (width + height);

        System.out.println(area);
        System.out.println(perimeter);
    }
}

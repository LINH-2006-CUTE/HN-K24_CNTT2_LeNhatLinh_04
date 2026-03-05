package bai2;

import java.util.Map;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.HashMap;
import java.util.ArrayList;


public class Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer, Integer> count = new HashMap<>();

        System.out.println("Nhập dãy số:");
        String input = sc.nextLine();
        String[] list = input.split("\\s+");
        for (String s : list) {
            int num = Integer.parseInt(s);
            int old = count.getOrDefault(num, 0);
            count.put(num, old + 1);
        }
        int max = 0;
        int most = 0;
        for (Integer num : count.keySet()) {
            int countList = count.get(num);
            if (countList > max) {
                max = countList;
                most = num;
            }
        }
        System.out.println("Số xuất hiện nhiều nhất: " + most + " (" + max + " lần)");
        List<Integer> listNum = new ArrayList<>(count.keySet());
        Collections.sort(listNum);

        System.out.println("Thống kê tăng dần:");
        for (Integer n : listNum) {
            System.out.println(n + " xuất hiện " + count.get(n) + " lần");
        }
    }
}
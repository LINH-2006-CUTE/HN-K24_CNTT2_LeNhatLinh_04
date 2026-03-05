package bai1;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> names = new ArrayList<>();
        System.out.print("Nhập số lượng sinh viên: ");
        int n = Integer.parseInt(sc.nextLine());

        if (n <= 0) {
            System.out.println("Lỗi: Số lượng sinh viên phải lớn hơn 0!");
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập tên sinh viên thứ " + (i + 1) + ": ");
            names.add(sc.nextLine());
        }
        String longest = names.get(0);
        for (String name : names) {
            if (name.length() > longest.length()) {
                longest = name;
            }
        }
        System.out.println("Tên có độ dài nhất: " + longest);
        long countA = 0;
        for (String name : names) {
            if (name.trim().toLowerCase().startsWith("a")) {
                countA++;
            }
        }
        System.out.println("Số sinh viên có tên bắt đầu bằng chữ 'A': " + countA);
        Collections.sort(names);
        System.out.println("Danh sách sinh viên theo Alphabet: " + names);
    }
}
package com.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Integer> num = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            num.add(i);
        }

        num.removeIf(n -> n % 2 != 0);

        System.out.println(num);
    }
}

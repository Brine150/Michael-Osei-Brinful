package com.bm.helloworldapp;

public class MyMultiplicationTable {

    String getMultiplicationTable(int number) {
        StringBuilder table = new StringBuilder();
        for (int i = 1; i <= 10; i++) {
            int result = number * i;
            table.append(number)
                    .append(" * ")
                    .append(i)
                    .append(" = ")
                    .append(result)
                    .append("\n");
        }
        return table.toString();
    }
}

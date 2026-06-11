package org.example;

public class Main {
    public static void main(String[] args) {
        long[] trackingNumbers = {100015L, 100023L, 100031L, 100042L, 100050L, 100061L, 100072L, 100080L, 100088L, 100099L};
        int index = WarehouseSystem.findPackageIndex(trackingNumbers, 100050L);
        System.out.println(trackingNumbers[index]);
    }
}
package org.example;

public class WarehouseSystem {
    public static int findPackageIndex(long[] trackingNumbers, long targetPackage) {
        int left = 0;
        int right = trackingNumbers.length - 1;

        int closest = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (Math.abs(trackingNumbers[mid] - targetPackage) < Math.abs(trackingNumbers[closest] - targetPackage)) {
                closest = mid;
            }

            if (trackingNumbers[mid] == targetPackage) {
                return mid;
            }

            if (trackingNumbers[mid] < targetPackage) {
                left = mid + 1;
            }else {
                right = mid - 1;
            }
        }
        return closest;
    }
}

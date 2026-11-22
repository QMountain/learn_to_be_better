package algorithm.leetcode.medium.p;

import java.util.ArrayList;
import java.util.List;

public class ProductOfNumbers {

    List<Integer> list;

    /**
     * 1352. 最后 K 个数的乘积
     * 0 <= num <= 100
     * 1 <= k <= 4 * 10^4
     */
    public ProductOfNumbers() {
        list = new ArrayList<>();
    }

    public void add(int num) {
        if (num == 0) {
            list = new ArrayList<>();
            return;
        }
        int size = list.size();
        if (size == 0) {
            list.add(num);
            return;
        }
        list.add(list.get(size - 1) * num);
    }

    public int getProduct(int k) {
        int size = list.size();
        if (size > k) {
            return list.get(size - 1) / list.get(size - 1 - k);
        }
        if (size == k) {
            return list.get(size - 1);
        }
        return 0;
    }

    public static void main(String[] args) {
        ProductOfNumbers productOfNumbers = new ProductOfNumbers();
        productOfNumbers.add(3);
        productOfNumbers.add(0);
        productOfNumbers.add(0);
        productOfNumbers.add(8);
        productOfNumbers.add(3);
        System.out.println(productOfNumbers.getProduct(1));
        productOfNumbers.add(7);
        System.out.println(productOfNumbers.getProduct(5));
        productOfNumbers.add(3);
    }
}

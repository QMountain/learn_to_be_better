package algorithm.leetcode.easy.i;

import algorithm.ListNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class IsPalindrome {

    /**
     * 面试题 02.06. 回文链表
     */
    public boolean isPalindromeMST0206(ListNode head) {
        int length = 0;
        ListNode cur = head;
        while (cur != null) {
            length++;
            cur = cur.next;
        }
        if (length < 2) {
            return true;
        }
        cur = head;
        int half = length / 2;
        for (int i = 0; i < half - 1; i++) {
            cur = cur.next;
        }
        ListNode nh;
        if (length % 2 == 0) {
            nh = cur.next;
        } else {
            nh = cur.next.next;
        }
        ListNode oldHead = head;
        for (int i = 0; i < half; i++) {
            ListNode oldNext = nh.next;
            nh.next = head;
            head = nh;
            if (oldNext != null) {
                nh = oldNext;
            }
        }
        for (int i = 0; i < half; i++) {
            if (nh.val != oldHead.val) {
                return false;
            }
            oldHead = oldHead.next;
            nh = nh.next;
        }
        return true;
    }

    public boolean isPalindrome(ListNode head) {
        List<Integer> list = new ArrayList<>();
        while (head != null) {
            list.add(head.val);
            head = head.next;
        }

        int size = list.size();
        for (int i = 0; i < size / 2; i++) {
            if (!Objects.equals(list.get(i), list.get(size - 1 - i))) {
                return false;
            }
        }
        return true;
    }

    public boolean isPalindrome(String s) {
        int length = s.length();
        int left = 0;
        int right = length-1;
        while (left <= right) {
            char cLeft = s.charAt(left);
            if (!((cLeft >= 'A' && cLeft <= 'Z')
                    || (cLeft >= 'a' && cLeft <= 'z')
                    ||(cLeft >= '0' && cLeft <= '9'))) {
                left++;
                continue;
            }
            char cRight = s.charAt(right);
            if (!((cRight >= 'A' && cRight <= 'Z')
                    || (cRight >= 'a' && cRight <= 'z')
                    ||(cRight >= '0' && cRight <= '9'))) {
                right--;
                continue;
            }
            if (Character.toLowerCase(cLeft) == Character.toLowerCase(cRight)) {
                left++;
                right--;
            } else {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        IsPalindrome isPalindrome = new IsPalindrome();
        System.out.println(isPalindrome.isPalindromeMST0206(null));
        System.out.println(isPalindrome.isPalindromeMST0206(
                new ListNode(1,
                        new ListNode(2,
                                new ListNode(2,
                                        new ListNode(1))))));
        System.out.println(isPalindrome.isPalindromeMST0206(
                new ListNode(1,
                        new ListNode(2))));
        //System.out.println(isPalindrome.isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println(isPalindrome.isPalindrome("1a2"));
    }
}

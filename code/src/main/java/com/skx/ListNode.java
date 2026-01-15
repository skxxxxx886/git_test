package com.skx;

import org.w3c.dom.Node;

import java.util.ListIterator;

public class ListNode {
    int val;

    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }

    //相交链表
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode p = headA;
        ListNode q = headB;
        while(p!=q){//while (p != q) —— 只要 p == q（包括两者都为 null），循环就结束
//            p = p != null ? p.next : headB;
//            q = q != null ? q.next : headA;

            if(p != null){
                p = p.next;
            }
            else{
                p  = headB;
            }
            if(q != null){
                q = q.next;
            }
            else {
                q = headA;
            }
        }
        return q;
    }
    //反转链表
    public ListNode reverseList(ListNode head) {
//        pre：已经反转好的“新链表”的头
//        cur：当前正在处理的节点
//        nxt：用来暂存 cur 原来的下一个节点，防止链表断了找不到
        ListNode pre = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode nxt = cur.next;
            cur.next = pre; // 把 cur 插在 pre 链表的前面（头插法）
            pre = cur;
            cur = nxt;
        }
        return pre;
    }
    //回文链表
    public boolean isPalindrome(ListNode head) {
        ListNode mid = middleNode(head);
        ListNode head2 = reverseList(mid);
        while(head2!=null){
            if(head.val != head2.val){
                return false;
            }
            head = head.next;
            head2 = head2.next;
        }
        return true;
    }

    //链表的中间节点
    private ListNode middleNode(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){//如果 fast 自己已经是 null 了，你再去访问：fast.next就会直接 NullPointerException（空指针异常），程序崩掉。
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    //环形链表
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){//如果 fast 自己已经是 null 了，你再去访问：fast.next就会直接 NullPointerException（空指针异常），程序崩掉。
            slow = slow.next;
            fast = fast.next.next;
            if(fast == slow){
                return true;
            }
        }
        return false;
    }

    //环形链表2
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) { // 相遇
                while (slow != head) { // 再走 a 步
                    slow = slow.next;
                    head = head.next;
                }
                return slow;
            }
        }
        return null;
    }

    //合并两个有序链表
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode();
        ListNode cur = dummy;
        while(list1 != null && list2 != null){
            if(list1.val < list2.val){
                cur.next = list1;
                list1 = list1.next;
            }
            else{
                cur.next = list2;
                list2 = list2.next;
            }
            cur = cur.next;
        }
        cur.next = list1 != null ? list1 :list2;
        return dummy.next;
    }

    //两数相加
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode cur = dummy;
        int carry = 0;
        while(l1 != null || l2 != null || carry != 0){
            if(l1 != null){
                carry = carry + l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                carry += l2.val;
                l2 = l2.next;
            }
            cur = cur.next = new ListNode(carry % 10);
            carry /= 10;
        }
        return dummy.next;
    }

    //删除链表的倒数第n个结点
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0,head);
        ListNode left = dummy;
        ListNode right = dummy;
        while(n-- >0){
            right = right.next;
        }
        while(right.next !=null){
            left = left.next;
            right = right.next;
        }
        left.next = left.next.next;
        return dummy.next;
    }

    //两两交换链表中的节点
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0,head);
        ListNode node0 = dummy;
        ListNode node1 = head;
        while(node1 != null && node1.next != null){
            ListNode node2 = node1.next;
            ListNode node3 = node2.next;

            node0.next = node2;
            node2.next = node1;
            node1.next = node3;

            node0 = node1;
            node1 = node3;
        }
        return dummy.next;
    }

    //随机链表的复制
    public Node copyRandomList(Node head) {
        if(head == null){
            return null;
        }
        // 复制每个节点，把新节点直接插到原节点的后面
        for(Node cur = head; cur != null ; cur = cur.next.next){
            cur.next = new Node(cur.val , cur.next);
        }
        // 遍历交错链表中的原链表节点
        for(Node cur = head; cur != null; cur = cur.next.next){
            if(cur.random != null){
                cur.next.random = cur.random.next;
            }
        }
//        把交错链表分离成两个链表
        Node newHead = head.next;
        Node cur = head;
        for(; cur.next.next != null; cur = cur.next){
            Node copy = cur.next;
            cur.next = copy.next;
            copy.next = copy.next.next;
        }
        cur.next = null;
        return newHead;
    }

    //排序链表
    public ListNode sortList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode head2 = middleNode(head);
        head = sortList(head);
        head2 =  sortList(head2);
        return mergeTwoLists(head,head2);
    }

    //LRU缓存


}

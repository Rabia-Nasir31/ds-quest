// Palindrome Linked List
boolean isPalindrome(Node head) {
    Node slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    Node second = reverseList(slow);        // from problem 1
    for (Node a = head, b = second; b != null; a = a.next, b = b.next) {
        if (a.data != b.data) return false;
    }
    return true;
}

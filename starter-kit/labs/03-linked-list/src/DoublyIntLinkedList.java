public class DoublyIntLinkedList {
    private static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void insertAtHead(int value) {
        Node node = new Node(value);
        if (size == 0) {
            head = node;
            tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
        size++;
    }

    public void insertAtTail(int value) {
        Node node = new Node(value);
        if (size == 0) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
        size++;
    }

    public boolean deleteFirst(int value) {
        Node curr = head;
        while (curr != null && curr.data != value) {
            curr = curr.next;
        }
        if (curr == null) {
            return false;
        }
        if (curr.prev != null) {
            curr.prev.next = curr.next;
        } else {
            head = curr.next;
        }
        if (curr.next != null) {
            curr.next.prev = curr.prev;
        } else {
            tail = curr.prev;
        }
        curr.prev = null;
        curr.next = null;
        size--;
        return true;
    }

    public int[] toArrayForward() {
        int[] arr = new int[size];
        Node curr = head;
        int i = 0;
        while (i < size && curr != null) {
            arr[i] = curr.data;
            i++;
            curr = curr.next;
        }
        assert i == size && curr == null : "toArrayForward traversal inconsistent with size";
        return arr;
    }

    public int[] toArrayBackward() {
        int[] arr = new int[size];
        Node curr = tail;
        int i = 0;
        while (i < size && curr != null) {
            arr[i] = curr.data;
            i++;
            curr = curr.prev;
        }
        assert i == size && curr == null : "toArrayBackward traversal inconsistent with size";
        return arr;
    }

    public boolean validateInvariants() {
        if (size < 0) {
            return false;
        }
        if (size == 0) {
            return head == null && tail == null;
        }
        if (head == null || tail == null) {
            return false;
        }
        if (head.prev != null || tail.next != null) {
            return false;
        }

        // Bounded forward walk: detects cycles and disconnected chains, checks back-links.
        Node prevNode = null;
        Node curr = head;
        int fwdCount = 0;
        while (curr != null) {
            if (fwdCount >= size || curr.prev != prevNode) {
                return false;
            }
            prevNode = curr;
            curr = curr.next;
            fwdCount++;
        }
        if (fwdCount != size || prevNode != tail) {
            return false;
        }

        // Symmetric bounded backward walk: checks forward-links and that we reach head.
        Node nextNode = null;
        curr = tail;
        int bwdCount = 0;
        while (curr != null) {
            if (bwdCount >= size || curr.next != nextNode) {
                return false;
            }
            nextNode = curr;
            curr = curr.prev;
            bwdCount++;
        }
        if (bwdCount != size || nextNode != head) {
            return false;
        }

        return true;
    }
}

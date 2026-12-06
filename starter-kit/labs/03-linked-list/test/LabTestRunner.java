import java.util.Arrays;

public class LabTestRunner {

    public static void main(String[] args) {
        testEmptyListInvariantsAssertion();
        testEmptyList();
        testSingleNodeAndHeadDeletion();
        testTailDeletionAndMissingValue();
        testDuplicatesDeletesFirstOnly();
        System.out.println("All Lab 3 assertions passed.");
    }

    private static void testEmptyList() {
        DoublyIntLinkedList list = new DoublyIntLinkedList();
        assert list.isEmpty() : "Expected new list to be empty";
        assert list.size() == 0 : "Expected size 0 on empty list";
        assert !list.deleteFirst(10) : "Expected deleteFirst on empty list to return false";
        assert Arrays.equals(list.toArrayForward(), new int[0]) : "Expected empty forward array";
        assert Arrays.equals(list.toArrayBackward(), new int[0]) : "Expected empty backward array";
        assert list.validateInvariants() : "Expected empty list invariants to hold";
    }

    private static void testSingleNodeAndHeadDeletion() {
        DoublyIntLinkedList list = new DoublyIntLinkedList();
        list.insertAtHead(42);
        assert list.size() == 1 : "Expected size 1 after single insert";
        assert Arrays.equals(list.toArrayForward(), new int[]{42});
        assert Arrays.equals(list.toArrayBackward(), new int[]{42});
        assert list.validateInvariants();

        assert list.deleteFirst(42) : "Expected true when deleting only node";
        assert list.isEmpty() && list.size() == 0 : "Expected list empty after deleting only node";
        assert list.validateInvariants();
    }

    private static void testTailDeletionAndMissingValue() {
        DoublyIntLinkedList list = new DoublyIntLinkedList();
        list.insertAtTail(10);
        list.insertAtTail(20);
        list.insertAtTail(30);
        assert Arrays.equals(list.toArrayForward(), new int[]{10, 20, 30});
        assert Arrays.equals(list.toArrayBackward(), new int[]{30, 20, 10});
        assert list.validateInvariants();

        assert !list.deleteFirst(999) : "Expected false when deleting missing value";
        assert list.size() == 3 : "Expected size unchanged after missing value deletion";

        assert list.deleteFirst(30) : "Expected true when deleting tail value 30";
        assert Arrays.equals(list.toArrayForward(), new int[]{10, 20});
        assert Arrays.equals(list.toArrayBackward(), new int[]{20, 10});
        assert list.validateInvariants();
    }

    private static void testDuplicatesDeletesFirstOnly() {
        DoublyIntLinkedList list = new DoublyIntLinkedList();
        list.insertAtTail(5);
        list.insertAtTail(8);
        list.insertAtTail(5);
        list.insertAtHead(5);
        // Forward order should be: 5, 5, 8, 5
        assert Arrays.equals(list.toArrayForward(), new int[]{5, 5, 8, 5});

        assert list.deleteFirst(5) : "Expected true when deleting first duplicate 5";
        // Remaining forward order should be: 5, 8, 5
        assert Arrays.equals(list.toArrayForward(), new int[]{5, 8, 5});
        assert Arrays.equals(list.toArrayBackward(), new int[]{5, 8, 5});
        assert list.size() == 3;
        assert list.validateInvariants();
    }

    //student-authored assertion test
    private static void testEmptyListInvariantsAssertion() {
        DoublyIntLinkedList list = new DoublyIntLinkedList();
        assert list.validateInvariants() : "Expected invariants to hold on empty list";
    }
}
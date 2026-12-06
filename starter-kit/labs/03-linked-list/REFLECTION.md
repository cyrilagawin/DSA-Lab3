# Lab 3 Reflection — Doubly Linked List (`DoublyIntLinkedList`)

## 1. Doubly Linked List Invariants & Pointer Discipline
Working on `DoublyIntLinkedList` showed me that most doubly linked list bugs happen at boundary transitions rather than in the middle of a long chain. Keeping `size`, `head`, `tail`, and every node's `prev` and `next` pointers synchronized requires strict discipline during:
- **Empty-to-one and one-to-empty transitions:** Using a single consistent empty check (`size == 0` with `head == null && tail == null`) prevents mismatched state when the first node is inserted or the last node is deleted.
- **Head, middle, and tail removal in `deleteFirst`:** Rewiring `prev` and `next` neighbors—and updating `head` or `tail` when removing an endpoint—keeps links intact while clearing unlinked node pointers and decrementing `size` only on a match.
- **Invariant validation (`validateInvariants`):** Running iterative forward and backward walks bounded by `size` (`fwdCount < size`, `bwdCount < size`) and verifying end-of-walk alignment (`prevNode == tail` and `nextNode == head`) prevents infinite loops on cycles and catches disconnected or broken chains without adding recursion stack frames.
- **Direction-sensitive verification:** Non-palindromic sequences (such as `[10, 20, 30, 40]` after deleting `20`) are essential when checking `toArrayForward()` against `toArrayBackward()` so a symmetric sequence does not hide a reversed or broken `prev` link.

## 2. Time & Auxiliary Space Trade-Offs (n = size)
- **`insertAtHead` and `insertAtTail`:** Both run in O(1) time and O(1)  auxiliary space per call because `head`, `tail`, and `size` are maintained directly instead of scanning the list.

- **`deleteFirst`:** Unlinking a found node takes O(1) pointer updates, and an empty list or head match takes O(1) time, but searching from `head` takes O(n) time in average (uniform target position or miss-dominated search) and worst cases (tail match or miss), using O(1) auxiliary space.

- **`toArrayForward` and `toArrayBackward`:** Both run in O(n) time and allocate a new `int[size]` array (O(n) returned array space, O(1) working loop variables), bounded by `size` and node pointers.

- **`validateInvariants`:** Takes O(1) time on an empty list (`size == 0`) and O(n) time on non-empty lists via two bounded iterative passes, keeping auxiliary space at O(1) with no recursion stack growth.

## 3. Workflow & AI Collaboration Lessons
Following the **Plan → Red Test → Build → Audit** workflow kept implementation deliberate and verifiable:
- **Plan critique & reconciliation:** Catching ambiguities before writing `src/`— including reconciling the `insertAtTail` empty-state rule (`size == 0`) and hardening `validateInvariants()` bounds—avoided rework later.
- **Test-first failure capture:** Running with `-ea` against unimplemented stubs before editing `src/` confirmed that assertions were active and failing for the right reason.
- **Diff review & audit:** Inspecting the Build diff line by line, running test coverage and complexity checks, and independently verifying environment issues (such as anchoring `run-test.bat` with `%~dp0` inside `labs/03-linked-list/`) made the final solution much easier to defend.

## 4. Testing, Edge Cases & Verification Confidence
- **What the test suite verified:** Running `LabTestRunner` with assertions enabled (`-ea`) confirmed baseline empty-list behavior, single-node removal back to empty, non-palindromic forward/backward traversal on head/tail cases, and invariant checks across mutations.
- **Remaining edge-case gaps identified during audit:** Direct review surfaced specific areas to strengthen or defend carefully—such as exercising middle-node deletion with both neighbors non-null, avoiding palindromic sequences in duplicate backward checks, checking full list state after a missing-value `deleteFirst`, testing `2 -> 1` head/tail transitions and drain-and-reuse, and testing `0` alongside `Integer.MIN_VALUE` and `Integer.MAX_VALUE`.

## 5. Future Improvements & Key Takeaways
- **Future code & test improvements:** Expand `LabTestRunner` with dedicated tests for middle deletion, non-palindromic duplicate traversal, miss state preservation, `2 -> 1` transitions, drain-and-reuse, and boundary `int` values, and keep `validateInvariants()` guards tight and well-documented.
- **Core takeaway:** A doubly linked list is straightforward in concept, but reliability comes from explicit invariants, bounded iterative checks, test-first verification under `-ea`, and independent auditing rather than assuming code or tooling behaves as intended on the first try.

## Submission checklist
- [✓] No TODOs remain in src/ or test/
- [✓] Terminal output pasted, run with -ea
- [✓] AGENT_LOG.md complete
- [✓] REFLECTION.md complete
- [✓] out/, credentials, session links excluded
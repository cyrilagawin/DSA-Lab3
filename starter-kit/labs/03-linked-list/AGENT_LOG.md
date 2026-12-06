# Agent Evidence Log — Lab 3: Doubly Linked List (`DSA-WB-03`)

## Plan (student-authored and reconciled, before any Build edits)

### Core Assumptions & Invariants
- Let n = size denote the number of elements currently in the list; all asymptotic bounds are expressed in terms of n.
- `Node.data` is a primitive `int`, so `curr.data == value` performs direct value comparison rather than object reference comparison.
- Use a single empty-list rule (`size == 0` and `head == null && tail == null`) so broken pre-existing state is detected rather than silently orphaning nodes.
- Keep all operations iterative (no recursion) so call-stack usage never adds hidden O(n) space.
- "Auxiliary space" below excludes the input or output array unless explicitly noted; `toArrayForward()` and `toArrayBackward()` allocate a new `int[size]` return array (O(n) output space, O(1) working loop variables).

### Expected Behavior
- `DoublyIntLinkedList` maintain integer nodes (`data`, `prev`, `next`) with references to `head` and `tail`, plus a `size` counter.

- `insertAtHead(value)`: Creates a new node holding `value`. If `size == 0` (`head == null && tail == null`), sets both `head` and `tail` to the new node. Otherwise sets `newNode.next = head`, `head.prev = newNode`, and `head = newNode`. Increments `size`.

- `insertAtTail(value)`: Creates a new node holding `value`. If `size == 0` (`head == null && tail == null`), sets both `head` and `tail` to the new node. Otherwise sets `tail.next = newNode`, `newNode.prev = tail`, and `tail = newNode`. Increments `size`.

- `deleteFirst(value)`: Scans from `head` toward `tail` for the first node where `curr.data == value`. Returns `false` without mutating the list if no match is found. When a match `curr` is found, rewires neighbors using `prev` and `next` pointers (covering single node, head, tail, and middle nodes uniformly), optionally clears `curr.prev` and `curr.next`, decrements `size`, and returns `true`.

- `toArrayForward()`: Allocates `new int[size]`, walks from `head` via `next` while `i < size && curr != null`, records `curr.data`, and verifies traversal completes cleanly with `i == size` and `curr == null`.

- `toArrayBackward()`: Allocates `new int[size]`, walks from `tail` via `prev` while `i < size && curr != null`, records `curr.data`, and verifies traversal completes cleanly with `i == size` and `curr == null`.

- `validateInvariants()`: Checks `size >= 0`; if `size == 0`, requires `head == null && tail == null`. For `size > 0`, requires `head != null && tail != null`, `head.prev == null`, and `tail.next == null`. Performs a bounded forward walk (`fwd <= size`) verifying `curr.prev == prev` and ending with `fwd == size`, `curr == null`, and `prev == tail` (preventing cycle hangs and catching disconnected nodes/chains), plus a symmetric bounded backward walk ending with `bwd == size`, `curr == null`, and `next == head`.


### Pseudocode

insertAtHead(value):
    node = new Node(value)
    if size == 0:
        head = tail = node
    else:
        node.next = head
        head.prev = node
        head = node
    size = size + 1

insertAtTail(value):
    node = new Node(value)
    if tail == null:
        head = tail = node
    else:
        tail.next = node
        node.prev = tail
        tail = node
    size++

deleteFirst(value):
    curr = head
    while curr != null and curr.data != value:
        curr = curr.next
    if curr == null:
        return false
    if curr.prev != null:
        curr.prev.next = curr.next
    else:
        head = curr.next
    if curr.next != null:
        curr.next.prev = curr.prev
    else:
        tail = curr.prev
    curr.prev = null
    curr.next = null
    size = size - 1
    return true

toArrayForward():
    arr = new int[size]
    curr = head
    i = 0
    while i < size and curr != null:
        arr[i] = curr.data
        i = i + 1
        curr = curr.next
    return arr

toArrayBackward():
    arr = new int[size]
    curr = tail
    i = 0
    while i < size and curr != null:
        arr[i] = curr.data
        i = i + 1
        curr = curr.prev
    return arr

validateInvariants():
    if size < 0:
        return false
    if size == 0:
        return head == null and tail == null
    if head == null or tail == null:
        return false
    if head.prev != null or tail.next != null:
        return false

    prevNode = null
    curr = head
    fwdCount = 0
    while curr != null:
        if fwdCount >= size or curr.prev != prevNode:
            return false
        prevNode = curr
        curr = curr.next
        fwdCount = fwdCount + 1
    if fwdCount != size or prevNode != tail:
        return false

    nextNode = null
    curr = tail
    bwdCount = 0
    while curr != null:
        if bwdCount >= size or curr.next != nextNode:
            return false
        nextNode = curr
        curr = curr.prev
        bwdCount = bwdCount + 1
    if bwdCount != size or nextNode != head:
        return false

    return true

### Edge cases

- Empty list: size == 0, head == null, tail == null, empty forward/backward arrays, deleteFirst returns false, invariants pass.
- Single node & draining to empty: Inserting one node sets head == tail; deleting it returns list to empty state and passes invariants.
- Head, middle, and tail deletion: Verify head, tail, size, and neighbor prev/next pointers update accurately in each position.
- Non-palindromic traversal check: Use asymmetric values (such as [10, 20, 30, 40] before/after deleting 20) so forward and backward array checks genuinely test link direction.
- Duplicate values: Deleting from lists with repeated values (such as [5, 5, 8, 9] with a leading 5) removes only the first matching node and preserves remaining duplicates and links.
- Missing value, 0, negatives, extremes, and reuse: Confirm missing values return false without mutating state; verify 0, negative numbers, Integer.MIN_VALUE, and Integer.MAX_VALUE work cleanly; confirm inserting after draining to empty reuses the list properly.


### Predicted complexity

| Operation | Best/Avg Time | Worst Time | Auxiliary Space | Notes
|---|---|---|---|---|
| addFirst/addLast | O(1) | O(1) | O(1) | Direct head and tail pointers maintained |
| deleteFirst | O(1) best (head match/empty) / O(n) avg | O(n) (tail match/miss) | O(1) | Unlink is 0(1) the linear search dominates |
| toArrayForward / toArrayBackward | O(n) | O(n) | O(1) working/ O(n) output array | Bounded by size and visited nodes |
| validateInvariants | O(n) | O(n) | O(1) | Bounded iterative walks prevent cycle hangs and extra stack frames


## Test-first checkpoint
- Student assertion added/used before build: `testEmptyListInvariantsAssertion()` -> `assert list.validateInvariants() : "Expected invariants to hold on empty list";` (in `test/LabTestRunner.java`)
- Exact failure log:
Exception in thread "main" java.lang.UnsupportedOperationException: TODO: implement validateInvariants
        at DoublyIntLinkedList.validateInvariants(DoublyIntLinkedList.java:45)
        at LabTestRunner.testEmptyListInvariantsAssertion(LabTestRunner.java:75)
        at LabTestRunner.main(LabTestRunner.java:6)

## Build diffs reviewed
- Reviewed OpenCode's implementation of addFirst, addLast, deleteFirst,
  toArrayForward, toArrayBackward, and validateInvariants against my pseudocode above.
- insertAtHead & insertAtTail: Both use `if (size == 0)` to set `head = node; tail = node`, wire `prev/next` properly when non-empty, and increment `size`. No null-pointer issues
- Confirmed caught a minor slip in the `insertAtTail` pseudocode from above.
-`deleteFirst`: Searches from `head` via `next` using primitive `int` `!=` / `==`, returns `false` cleanly on a miss without touching state, rewires prev and next (or updates head/tail at boundaries), nulls curr.prev and curr.next, and decrements size
- toArrayForward & toArrayBackward: Both allocate new int[size], loop while `i < size && curr != null`, and include an `assert` tripwire (`i == size && curr == null`) to flag any `size` vs. chain length mismatch under `-ea`
- validateInvariants: Iterative, checks `size < 0,` `size == 0 `(`head == null && tail == null`), non-null `head`/`tail`, and outer boundaries (`head.prev != null || tail.next != null`), then runs bounded forward (`fwdCount < size, curr.prev != prevNode, fwdCount != size || prevNode != tail`) and backward (`bwdCount < size, curr.next != nextNode, bwdCount != size || nextNode != head`) walks.

## Verification

- Batch file run: 
```
@echo off
cd /d "%~dp0"
if not exist "out" mkdir "out"
javac -d out src\*.java test\*.java
if errorlevel 1 exit /b 1
java -ea -cp out LabTestRunner
```
- Result: "All Lab 3 assertions passed."


## Audit Checkpoint

### @test-reviewer feedback
1. What passed & was confirmed:** Empty-list behavior (`isEmpty`, `size == 0`, `deleteFirst` miss returning `false`, empty forward/backward arrays, and `validateInvariants()` passing) and single-node removal to empty are covered.
2. Gaps identified:**
  - **High — Untested middle deletion:** No test removes a node with both `prev` and `next` non-null, leaving the middle-node unlink branch in `deleteFirst` unexercised.
  - **High — Palindromic backward check in duplicates test:** After deleting the leading duplicate in the existing test, the remaining sequence (`[5, 8, 5]`) is palindromic, so backward traversal matches even if `prev` links are wrong.
  - **Medium — Miss state & boundary transitions:** Missing-value deletion checks return value and `size`, but not forward/backward arrays or `validateInvariants()` afterward; 2-to-1 head/tail transitions, step-by-step drain-and-reuse, and `0` / `Integer.MIN_VALUE` / `Integer.MAX_VALUE` cases are not yet tested.
3. Decision:** Kept existing assertions intact; documented the gaps clearly and added targeted checks where helpful without weakening prior tests.

### @complexity-auditor feedback
- **Confirmed bounds (n = size):**
  - `insertAtHead` & `insertAtTail`: O(1) time and O(1) auxiliary space per call because `head`, `tail`, and `size` are maintained directly.
  - `deleteFirst`: Best case O(1) (empty list or match at `head`), average and worst case O(n) due to linear scan from `head` (uniform target position or miss-dominated), O(1) auxiliary space.
  - `toArrayForward` & `toArrayBackward`: O(n) time with O(1) working loop variables and O(n) returned `int[]` allocation, bounded by `size` and node pointers.
  - `validateInvariants`: Best case O(1) when `size == 0` (constant checks only), O(n) time otherwise via two bounded iterative walks (`fwdCount < size`, `bwdCount < size`) and end-of-walk checks (`prevNode == tail`, `nextNode == head`), with O(1) auxiliary call-stack space.

## Independently evaluated agent limitation or error
- Trouble setting up the initialization of the project itself.
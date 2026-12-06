
# Lab 3: Doubly Linked List

## Overview

Java implementation of a doubly linked list (`DoublyIntLinkedList`) with head/tail insertion, first-match deletion, forward/backward array conversion, and iterative invariant validation.

## Directory Structure

03-linked-list/
├── src/
│   └── DoublyIntLinkedList.java
├── test/
│   └── LabTestRunner.java
├── AGENT_LOG.md
├── REFLECTION.md
└── run-test.bat

out/ is generated locally during compilation and removed before submission.

## Implementation

| Method | Description |
|---|---|
| inseinsertAtHead(int value) | Insert a node at the head |
insertAtTail(int value) | Insert a node at the tail |
deleteFirst(int value)  | Remove first matching int; return true or false |
size()  |  Return current element count |
isEmpty() | Return true if size == 0 |
toArrayForward()  | Return elements head-to-tail as int[] |
toArrayBackward()  | Return elements tail-to-head as int[] |
validateInvariants()  | Iteratively check size, head/tail, reciprocal prev/next links, and cycle/disconnection bounds |

## Testing
LabTestRunner.java — -ea assertion suite covering empty list, single-node removal to empty, head/middle/tail deletion, missing values, duplicates, non-palindromic traversal, and invariant checks.

## Building & Running
From labs/03-linked-list:
`.\run-test.bat`
Compiles src/ and test/ into out/ and runs LabTestRunner with -ea.

## Complexity
| Operation | Best/Avg Time | Worst Time | Auxiliary Space | Notes
|---|---|---|---|---|
| addFirst/addLast | O(1) | O(1) | O(1) | Direct head and tail pointers maintained |
| deleteFirst | O(1) best (head match/empty) / O(n) avg | O(n) (tail match/miss) | O(1) | Unlink is 0(1) the linear search dominates |
| toArrayForward / toArrayBackward | O(n) | O(n) | O(1) working/ O(n) output array | Bounded by size and visited nodes |
| validateInvariants | O(n) | O(n) | O(1) | Bounded iterative walks prevent cycle hangs and extra stack frames

## Agent Workflow
Built using a checkpointed **`Plan → Red Test → Build → Audit workflow in OpenCode`**. Plan reconciliation, test failure/pass evidence, diff review, and direct test/complexity audit notes are in AGENT_LOG.md.

## Submission checklist
- [✓] No TODOs remain in src/ or test/
- [✓] Terminal output pasted, run with -ea
- [✓] AGENT_LOG.md complete
- [✓] REFLECTION.md complete
- [✓] out/, credentials, session links excluded
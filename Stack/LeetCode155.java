// LeetCode 155 - Min Stack
// Approach: Two Stacks
// Time Complexity: O(1) amortized per operation
// Space Complexity: O(n)

import java.util.Stack;

class MinStack {

    Stack<Integer> stack = new Stack<>();
    Stack<Integer> minStack = new Stack<>();

    public MinStack() {
    }

    // Push operation
    public void push(int val) {

        stack.push(val);

        if (minStack.isEmpty()) {
            minStack.push(val);
        } else {
            minStack.push(Math.min(val, minStack.peek()));
        }
    }

    // Pop operation
    public void pop() {
        stack.pop();
        minStack.pop();
    }

    // Top element
    public int top() {
        return stack.peek();
    }

    // Minimum element
    public int getMin() {
        return minStack.peek();
    }
}

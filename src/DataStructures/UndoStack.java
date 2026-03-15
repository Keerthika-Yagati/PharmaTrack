package DataStructures;

import java.util.Stack;

public class UndoStack {

    private Stack<String> stack = new Stack<>();

    public void pushAction(String action) {
        stack.push(action);
    }

    public void undo() {
        if (!stack.isEmpty()) {
            System.out.println("Undo Action: " + stack.pop());
        } else {
            System.out.println("Nothing to undo");
        }
    }
}
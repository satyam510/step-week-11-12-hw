import java.util.*;

public class UndoFeature {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter command (TYPE <word>/UNDO/SHOW/EXIT): ");
            String cmd = sc.next();
            if (cmd.equalsIgnoreCase("TYPE")) stack.push(sc.next());
            else if (cmd.equalsIgnoreCase("UNDO")) if (!stack.isEmpty()) stack.pop();
            else if (cmd.equalsIgnoreCase("SHOW")) System.out.println(stack);
            else if (cmd.equalsIgnoreCase("EXIT")) break;
        }
    }
}


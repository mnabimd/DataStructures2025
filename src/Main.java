//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    // Linear Search and Binary
    public static void main(String[] args) {

        BinaryTree tree = new BinaryTree();

        tree.insertRecord(7);
        tree.insertRecord(3);
        tree.insertRecord(6);
        tree.insertRecord(1);
        tree.insertRecord(50);
        tree.insertRecord(31);
        tree.insertRecord(9);

        tree.printInOrder();
    }
}
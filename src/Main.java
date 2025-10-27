//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        LinkedList my_list = new LinkedList();

        my_list.deleteFromEnd();

        my_list.insertAtBeginning( 1);
        my_list.insertAtBeginning( 0);

        my_list.insertAtEnd(2);

        my_list.deleteFromBeginning();

        my_list.deleteFromEnd();

        my_list.traverseIterative();
    }
}
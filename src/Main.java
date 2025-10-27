//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Queue");

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

//        Queue
//        Definition:
//        Queue: First In, First Out
        Queue list = new Queue(4);

        list.Enqueue(5);
        list.Enqueue(6);
        list.Enqueue(7);

        list.Dequeue();

        list.Enqueue(4);
        list.Enqueue(3);
        list.Enqueue(2);

        list.Display();
    }
}
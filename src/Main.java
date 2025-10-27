//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("DeQueue");

        Dequeue dq = new Dequeue(5);

        dq.InsertAtFront(50);
        dq.InsertAtFront(0);
        dq.InsertAtFront(5);

        dq.DeleteAtFront();
        dq.InsertAtRear(99);

        dq.DeleteAtRear();


        System.out.println(dq.GetFront());
        System.out.println(dq.GetRear());
    }
}
public class Queue {
    int front, rear, capacity;
    int[] queue;

    public Queue(int c)
    {
        front = 0;
        rear = -1;
        capacity = c;
        queue = new int[capacity];
    }

    public Boolean IsEmpty()
    {
        if (front == 0 && rear == -1)
        {
            return true;
        }
        return false;
    }

    public Boolean IsFull()
    {
        if (rear == capacity - 1)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public void Enqueue(int data)
    {
        if (IsFull() == true)
        {
            System.out.println("Queue is Full");
            return;
        }

        queue[++rear] = data;
    }

    public void Dequeue()
    {
        if (IsEmpty() == true)
        {
            System.out.println("Queue is empty");
            return;
        }


        for (int i = 0; i < rear; i++)
        {
            queue[i] = queue[i + 1];
        }

        rear--;


    }

    public void Display()
    {
        if (IsEmpty() == true)
        {
            System.out.println("Queue is empty");
            return;
        }

        for (int i = front; i <= rear; i++)
        {
            System.out.println(queue[i] + "<--------");
        }
        System.out.println();
    }


}

public class Dequeue
{
    int front, rear, size;
    int[] arr;

    public Dequeue(int capacity)
    {
        front = -1;
        rear = 0;
        size = capacity;
        arr = new int[capacity];
    }

    public Boolean IsFull()
    {
        if (front == 0 && rear == size - 1)
        {
            return true;
        }

        if (front == rear + 1)
        {
            return true;
        }

        return false;
    }
    public Boolean IsEmpty()
    {
        return front == -1;
    }

    public void InsertAtFront(int item)
    {
        if (IsFull())
        {
            System.out.println("Array is Full");
            return;
        }

        if (IsEmpty())
        {
            front = 0;
            rear = 0;
        }
        else if (front == 0)
        {
            front = size - 1;
        }
        else
        {
            front = front - 1;
        }

        arr[front] = item;

    }
    public void InsertAtRear(int item)
    {
        if (IsFull())
        {
            System.out.println("Array is Full");
            return;
        }

        if (IsEmpty())
        {
            front = 0;
            rear = 0;
        }
        // if a case where REAR is at (size - 1) but still not Full()
        // because
        // the 0 index has been cleared by deleteFront()
        else if (rear == size - 1)
        {
            rear = 0;
        }
        else
        {
            rear = rear + 1;
        }
        arr[rear] = item;
    }
    public void DeleteAtFront()
    {
        if (IsEmpty())
        {
            System.out.println("Array is Empty");
            return;
        }

        // array has only 1 element
        if (rear == front)
        {
            front = -1;
            rear = 0;
        }

        else
        {
//        when array has two items
            if (front == size - 1)
            {
                front = 0;
            }
            // when array has more than two items
            else
            {
                front = front + 1;
            }

        }

    }
    public void DeleteAtRear()
    {
        if (IsEmpty())
        {
            System.out.println("Array is Empty");
            return;
        }

        // array has only 1 element
        if (rear == front)
        {
            front = -1;
            rear = 0;
        }
        // if there are more than 1 item and the rear is still at 0,
        //  then that means
        else if (rear == 0)
        {
            rear = size - 1;
        }
        else
        {
            rear = rear - 1;
        }
    }

    public int GetFront()
    {
        if (IsEmpty())
        {
            System.out.println("array is empty");
            return -1;
        }
        return arr[front];
    }


    public int GetRear()
    {
        if (IsEmpty())
        {
            System.out.println("array is empty");
            return -1;
        }
        return arr[rear];
    }
}
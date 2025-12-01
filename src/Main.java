//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Generics

        MyList<Integer> list = new MyList<Integer>();

        list.insert_data(5);
        list.insert_data(4);
        list.insert_data(2);

        list.showAllData();

        MyList<String> list2 = new MyList<String>();

        list2.insert_data("Hello");
        list2.insert_data("World");

        Test<String, Integer> ahmad = new Test<String, Integer>();


    }
}
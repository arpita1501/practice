//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Container<T> {
    private T[] arr= (T[]) new Object[3];    //private Object[] arr= new Object[3];
    private int count=0;
    public void add(T x)
    {
        if(count==arr.length)
        {
            arr = java.util.Arrays.copyOf(arr,arr.length * 2); //https://www.javaspring.net/blog/arrayscopy-java/
        }
        arr[count++]= x;
    }
    public T get(int i)
    {
        return arr[i];
    }
    public int size()
    {
        return count;
    }
    public void printAll()
    {
        for(int i =0;i<count;i++)
        {
            System.out.println(arr[i]);
        }
    }
    public static <T extends Number> double sum(Container<T> c) {
        double s = 0;
        for (int i = 0; i < c.size(); i++) {
            s += c.get(i).doubleValue();
        }
        return s;
    }
    public static <T extends Number> double avg(Container<T> c) {
        double s = 0;
        for (int i = 0; i < c.size(); i++) {
            s += c.get(i).doubleValue();
        }
        return s / c.size();
    }
    public static void main(String[] args) {
            Container<String> t = new Container<>();
            t.add("Complete homework");
            t.add("Buy groceries");
            t.add("Call friend");
            System.out.println("To-Do List: ");
            t.printAll();

        Container<Integer> b = new Container<>();
        b.add(67);
        b.add(82);
        b.add(45);
        System.out.println("\nInteger Scores: ");
        b.printAll();
        System.out.println("Sum = " + sum(b));
        System.out.println("Average = " + avg(b));

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

    }
}
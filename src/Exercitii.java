import java.util.ArrayList;
import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.List;

public class Exercitii {
    public static void main(String[] args)
    {
        System.out.println("Exercitiul 1");
        Exercitiul1<String> stringExercitiul1=new Exercitiul1<>("Hello");
        Exercitiul1<Integer> intergerExercitiul1=new Exercitiul1<>(3);
        System.out.println("String: "+stringExercitiul1.getValue());
        System.out.println("Integer: "+intergerExercitiul1.getValue());

        System.out.println("Exercitiul 2");
        Integer numbers=10;
        String words="Demo";
        printTwice(numbers);
        printTwice(words);

        System.out.println("Exercitiul 3");
        System.out.println("Maximul dintre numere: "+max(10,34));
        System.out.println("Maximul dintre zecimale: "+max(5.5,4.5));
        System.out.println("Maximul dintre siruri: "+max("Ana","ana"));

        System.out.println("Exercitiul 4");
        List<Integer> intList=Arrays.asList(1,2,3);
        List<Double> doubleList=Arrays.asList(1.5,2.5);
        System.out.println("Total of number: "+ countElements(intList));
        System.out.println("Total of number: "+countElements(doubleList));

        System.out.println("Exercitiul 5");
        List<Integer> srcList = Arrays.asList(10, 20, 30);
        List<Number> destList = new ArrayList<>();
        copy(srcList, destList);
        System.out.println("Dest list after copy: " + destList);

        System.out.println("Exercitiul 6");
        GenericStack<String> stack = new GenericStack<>();
        System.out.println("Is stack empty? " + stack.isEmpty());
        stack.push("ana");
        stack.push("are");
        stack.push("mere");

        System.out.println("Peek top element: " + stack.peek());
        System.out.println("Pop top element: " + stack.pop());
        System.out.println("Pop next element: " + stack.pop());
        System.out.println("Is stack empty now? " + stack.isEmpty());
    }
    //1.Create a generic class that contains:
    //-private field of type T
    //-constructor
    //-getValue() and setValue()
    //and test it at the end
    static class Exercitiul1<T>
    {
        private T value;
        public Exercitiul1(T value)
        {
            this.value=value;
        }
        public T getValue()
        {
            return value;
        }
        public void setValue(T value)
        {
            this.value=value;
        }
    }

    //2. Create a generic method printTwice(T value) and test it
    public static <T> void printTwice(T value)
    {
        System.out.println(value);
        System.out.println(value);
    }

    //3. Create a method that introduces bounded types: public static <T extends Comparable<T>> T max(T a, T b)
    public static <T extends Comparable<T>> T max(T a, T b)
    {
        T max=a;
        if(a.compareTo(b)>0)
        {
            max=a;
        }
        else
        {
            max=b;
        }
        return max;
    }

    //4.Create a method countElements that takes in as a parameter a list of generics elements
    //and returns the total nr of elements inside that array
    public static int countElements(List <? extends Number> list)
    {
        int contor=0;
        for(Number n: list)
        {
            contor++;
        }
        return contor;
    }

    //5. Copy lists: fix this method:
    //public static void copy(List<?> src, List<?> dest) {
    //    for (Object o : src) {
    //        dest.add(o);   // ❌ error
    //    }
    //}
    public static <T> void copy(List<? extends T> src, List<? super T> dest) {
        for(T o:src)
        {
            dest.add(o);
        }
    }

    //6. Create a generic Stack implementation
    //  methods: push(T item), pop(), peek(), isEmpty()
    public static class GenericStack<T>
    {
        private List<T> elements = new ArrayList<>();
        public void push(T item)
        {
            elements.add(item);
        }
        public T pop()
        {
            if (isEmpty())
            {
                throw new EmptyStackException();
            }
            return elements.remove(elements.size() - 1);
        }
        public T peek()
        {
            if (isEmpty())
            {
                throw new EmptyStackException();
            }
            return elements.get(elements.size() - 1);
        }

        public boolean isEmpty()
        {
            return elements.isEmpty();
        }
    }
}

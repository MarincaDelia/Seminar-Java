import java.util.*;//importul aici e important

public class Main {
    public static void main(String[] args) {
        //1. Create an ArrayList<String> of student names
        List<String> names=new ArrayList<>();
        names.add("Ana");
        names.add("Bogdan");
        names.add("Cristi");
        names.add("Diana");
        names.add("Elena");
        System.out.println("Toate numele: "+names);
        names.remove(2);//eliminam al 3-lea element
        System.out.println("Dupa stergere: "+names);

        //2. Sum of Integers
       List<Integer>  numbers=Arrays.asList(10,20,30,40,50,60,70,80,90,100);
       int sum=0;
       for(int i : numbers)
        {
            sum+=i;
        }
       double medie=(double)sum/numbers.size();
        System.out.println("Suma: "+sum);
        System.out.println("Medie: "+medie);

        //3. Reverse a list
        List<Integer> listaInitiala=Arrays.asList(1,2,3,4);
        List<Integer> listaInversata=new ArrayList<>();
        for(int i=listaInitiala.size()-1;i>=0;i--)
        {
            listaInversata.add(listaInitiala.get(i));
        }
        System.out.println("Lista initiala: "+listaInitiala);
        System.out.println("Lista inversata: "+listaInversata);

        //4. Unique Words Counter
        String propozitie="facem exercitii";
        String[] cuvinte=propozitie.split(" ");
        Set<String> cuvinte_unice=new HashSet<>(Arrays.asList(cuvinte));
        System.out.println("Cuvinte unice: "+cuvinte_unice);
        System.out.println("Numarul total de cuv unice "+cuvinte_unice.size());

        //5. Word Frequency Counter
        String sir="apple banana apple orange banana apple";
        Map<String,Integer> nrCuvinte=new HashMap<>();
        for(String cuv : sir.split(" "))
        {
            nrCuvinte.put(cuv,nrCuvinte.getOrDefault(cuv,0)+1);
        }
        System.out.println("Frecventa cuvinte: "+nrCuvinte);

        //6.Phone Book
        Map<String,String> carte=new HashMap<>();
        carte.put("Alex", "0722111222");
        carte.put("Maria", "0733444555");
        carte.put("Ion", "0744999888");
        System.out.println("Numaul Mariei: "+carte.get("Maria"));
        System.out.println("Toata agenda: "+carte);

        //7. Students management system
        List<Student> students = new ArrayList<>();
        students.add(new Student("Vlad", 8));
        students.add(new Student("Elena", 10));
        students.add(new Student("Alin", 7));
        students.add(new Student("Diana", 9));
        students.add(new Student("Vlad", 8));

        for (Student s : students)
        {
            System.out.println(s);
        }
        Student bestStudent = students.get(0);
        for (Student s : students)
        {
            if (s.grade > bestStudent.grade)
            {
                bestStudent = s;
            }
        }
        System.out.println("\nStudentul cu cea mai mare notă este: " + bestStudent);

        //8.Sort students by:
        //       Name (alphabetically)
        //       Grade (descending)
        students.sort((s1, s2) -> s1.name.compareTo(s2.name));
        System.out.println("Sortați alfabetic: " + students);
        students.sort((s1, s2) -> Integer.compare(s2.grade, s1.grade));
        System.out.println("Sortați după notă (descrescător): " + students);

        //9.Remove Duplicates from Objects
        //Given a list of students (with duplicates), remove duplicates
        Set<Student> uniqueStudents = new LinkedHashSet<>(students);
        List<Student> cleanList = new ArrayList<>(uniqueStudents);
        System.out.println("Lista finală (fără duplicate): " + cleanList);
    }
}
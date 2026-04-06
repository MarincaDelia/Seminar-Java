public class Main {
    public static void main(String[] args)
    {
        //adnotari ca un fel de headere cu mai multe functionalitati
        //1.Creati o clasa "Books", adaugam in ea 3 atribute, creati constructori, creati 2 obiecte, un obiect gol si unu cu 3 parametrii
        Books carte1 =new Books();
        Books carte2=new Books("Mihai Eminescu", 100,"Luceafaru");

        System.out.println(carte1);
        System.out.println(carte2.autor);
        System.out.println(carte2.nrPagini);
        System.out.println(carte2.titlu);

        //2.Aplicati principiul de incapsulare pt clasa noastra
        //facem atributele private si facem getteri si setteri

        //mostenirea
        //avem mai multe clase animale de exemplu
        //avem name, age, species, makeSound() elemente comune- clasa Animal
        //clasa Dog va mosteni proprietatile din clasa Animal si metoda
        //pt dog putem adauga si proprietati suplimentare de ex: nickname, play()
        //folosim extends ca sa se mosteneasca
        //in java nu se accepta mostenirea multipla, adica sa aiba mai multe clase parinte
        //in schimb putem avea implementare de mai multe interfete
        //@override pt supraincarcarea metodelor din clasa de baza(supradefinire?)

        //suprascriere/supradefinire
        //makeSound() {sout("ceva");}
        //makeSound(){...}

        //supraincarcarea difera prin nr de parametrii
        //orice clasa java mosteneste de clasa object!!!

        //implements Ibehaviour
        //sunt interfete, contracte care trebuiesc respectate clasele, sunt gandite doar pt metode nu si pt atribute
        //daca implementezi interfata tre sa implementezi si metoda
        //in interfete nu ai atribute

        //new Horse(); instatiem un obiect nou, creat in memoria programului, referinta mea este insa temporara
        //Horse x=, atribuirea, daca fac cu null ramane captiv in memorie
        //Animal x=new Horse(); cauta mai intai in clasa parinte(de baza), si daca nu e implementat in clasa copil, cauta in parinte


        //super()-cand fac o clasa copil, ne va face referinta catre constructorul clasei parinte, cu parametrii sau fara
        //super mai poate fi folosit pt metode, ca sa le apelez pe alea din clasa parinte

        //final nu permite modificarea unei clase, si tot ce are ea
       Dog a;
       a=new Dog();
       a.sound();
       Cat c=new Cat();
       c.sound();
    }
}
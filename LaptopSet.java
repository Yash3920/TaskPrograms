package taskprogram;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;

class LaptopSet
{
    public static void main(String[] args)
    {
        // HashSet
        HashSet<Laptop> hs = new HashSet<>();

        hs.add(new Laptop("Dell", 55000));
        hs.add(new Laptop("HP", 60000));
        hs.add(new Laptop("Lenovo", 50000));
        hs.add(new Laptop("Asus", 70000));
        hs.add(new Laptop("Acer", 45000));

        System.out.println("HashSet");
        System.out.println(hs);

        // For Each Loop
        System.out.println("For Each");
        for (Laptop ele : hs)
        {
            System.out.println(ele);
        }

        // Iterator
        System.out.println("Iterator");
        Iterator<Laptop> itr = hs.iterator();
        while (itr.hasNext())
        {
            System.out.println(itr.next());
        }

        // Forward Access
        System.out.println("Forward Access");
        ArrayList<Laptop> al = new ArrayList<>(hs);
        for (int i = 0; i < al.size(); i++)
        {
            System.out.println(al.get(i));
        }

        // Reverse Access
        System.out.println("Reverse Access");
        for (int i = al.size() - 1; i >= 0; i--)
        {
            System.out.println(al.get(i));
        }

        // LinkedHashSet
        LinkedHashSet<Laptop> lhs = new LinkedHashSet<>();

        lhs.add(new Laptop("Dell", 55000));
        lhs.add(new Laptop("HP", 60000));
        lhs.add(new Laptop("Lenovo", 50000));
        lhs.add(new Laptop("Asus", 70000));
        lhs.add(new Laptop("Acer", 45000));

        System.out.println("\nLinkedHashSet");
        System.out.println(lhs);

        for (Laptop ele : lhs)
        {
            System.out.println(ele);
        }

        Iterator<Laptop> itr2 = lhs.iterator();
        while (itr2.hasNext())
        {
            System.out.println(itr2.next());
        }

        ArrayList<Laptop> al2 = new ArrayList<>(lhs);

        System.out.println("Forward");
        for (int i = 0; i < al2.size(); i++)
        {
            System.out.println(al2.get(i));
        }

        System.out.println("Reverse");
        for (int i = al2.size() - 1; i >= 0; i--)
        {
            System.out.println(al2.get(i));
        }

        // TreeSet
        TreeSet<Laptop> ts = new TreeSet<>();

        ts.add(new Laptop("Dell", 55000));
        ts.add(new Laptop("HP", 60000));
        ts.add(new Laptop("Lenovo", 50000));
        ts.add(new Laptop("Asus", 70000));
        ts.add(new Laptop("Acer", 45000));

        System.out.println("\nTreeSet");
        System.out.println(ts);

        for (Laptop ele : ts)
        {
            System.out.println(ele);
        }

        Iterator<Laptop> itr3 = ts.iterator();
        while (itr3.hasNext())
        {
            System.out.println(itr3.next());
        }

        ArrayList<Laptop> al3 = new ArrayList<>(ts);

        System.out.println("Forward");
        for (int i = 0; i < al3.size(); i++)
        {
            System.out.println(al3.get(i));
        }

        System.out.println("Reverse");
        for (int i = al3.size() - 1; i >= 0; i--)
        {
            System.out.println(al3.get(i));
        }
    }
}

class Laptop implements Comparable<Laptop>
{
    String brand;
    int price;

    Laptop(String brand, int price)
    {
        this.brand = brand;
        this.price = price;
    }

    public String toString()
    {
        return "Brand : " + brand + " Price : " + price;
    }

    public int compareTo(Laptop l)
    {
        return this.brand.compareTo(l.brand);
    }
}
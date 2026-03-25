import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class metodos {
    Scanner sc = new Scanner(System.in);
    public Stack<obj> LlenarPila(Stack<obj> p){
        boolean Bandera = true;
        while (Bandera) {
            obj o = new obj();
            System.out.println("Ingrese");
            o.setNumero(sc.nextInt());
            p.push(o);
            System.out.println("Mas?");
            int opt = sc.nextInt();
            if(opt==2){
                Bandera = false;
            }
        }
        return p;
    }

    public Queue<obj> LlenarCola(Queue<obj> c){
        boolean Bandera = true;
        while (Bandera) {
            obj o = new obj();
            System.out.println("Ingrese");
            o.setNumero(sc.nextInt());
            c.offer(o);
            System.out.println("Mas?");
            int opt = sc.nextInt();
            if(opt==2){
                Bandera = false;
            }
        }
        return c;
    }

    public LinkedList<obj> LlenarLista(LinkedList<obj> l){
        boolean Bandera = true;
        while (Bandera) {
            obj o = new obj();
            System.out.println("Ingrese");
            o.setNumero(sc.nextInt());
            l.add(o);
            System.out.println("Mas?");
            int opt = sc.nextInt();
            if(opt==2){
                Bandera = false;
            }
        }
        return l;
    }
     public void MostrarPila(Stack<obj> p) {
        for (obj o : p) {
            System.out.print(" " + o.getNumero());
        }
        System.out.println();
    }

    public void MostrarCola(Queue<obj> c) {
        for (obj o : c) {
            System.out.print(" " + o.getNumero());
        }
        System.out.println();
    }

    public void MostrarLista(LinkedList<obj> l) {
        for (obj o : l) {
            System.out.print(" " + o.getNumero());
        }
        System.out.println();
    }
}

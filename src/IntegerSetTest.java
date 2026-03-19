import service.IntegerSet;

public class IntegerSetTest {


    public static void main(String[] args) {

        IntegerSet conjuntoA = new IntegerSet();
        IntegerSet conjuntoB = new IntegerSet();

        conjuntoA.insertElement(1, 2, 3, 4, 5);
        conjuntoB.insertElement(3, 4, 5, 6);
        conjuntoA.deleteElement(5);
        System.out.print(conjuntoA.union(conjuntoB).toString());
        System.out.print(conjuntoA.intersection(conjuntoB).toString());




    }
}

package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import service.IntegerSet;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IntegerSetTest {


    @Test
    @DisplayName("Testa se inseir elemento esta funcionando")
    void testaSeEstaInserindoElementosNoCOnjunto() {

        IntegerSet conjunto = new IntegerSet();

        conjunto.insertElement(1, 2, 3, 4);

        assertEquals("( 1 2 3 4 )", conjunto.toString());
    }

    @Test
    @DisplayName("Testa se deletar elemento esta funcinando")
    void testaSeDeletarElementoEstaFuncionado() {

        IntegerSet conjunto = new IntegerSet();

        conjunto.insertElement(1, 2, 3, 4);
        conjunto.deleteElement(4);

        assertEquals("( 1 2 3 )", conjunto.toString());
    }

    @Test
    @DisplayName("Testa se uniao de dois conjuntos")
    void testarUniaoDeConjuntos() {

        IntegerSet conjuntoA = new IntegerSet();
        IntegerSet conjuntoB = new IntegerSet();

        conjuntoA.insertElement(1, 2, 3, 4, 5);
        conjuntoB.insertElement(3, 4, 5, 6, 7);

        assertEquals("( 1 2 3 4 5 6 7 )", conjuntoA.union(conjuntoB).toString());
    }

    @Test
    @DisplayName("Testa a Interseccao de Conjuntos")
    void testarInterseccaoDeConjuntos() {

        IntegerSet conjuntoA = new IntegerSet();
        IntegerSet conjuntoB = new IntegerSet();

        conjuntoA.insertElement(1, 2, 3, 4, 5);
        conjuntoB.insertElement(3, 4, 5, 6, 7);

        assertEquals("( 3 4 5 )", conjuntoA.intersection(conjuntoB).toString());

    }

    @Test
    @DisplayName("Testa se conjuntos sao iguais")
    void testaSeConjuntosSaoIguais() {

        IntegerSet conjuntoA = new IntegerSet();
        IntegerSet conjuntoB = new IntegerSet();

        conjuntoA.insertElement(1, 2, 3, 4);
        conjuntoB.insertElement(1, 2, 3, 5);

        assertEquals(false, conjuntoA.isEqualTo(conjuntoB));
    }

    void testaStringDeConjuntos() {

        IntegerSet conjuntoA = new IntegerSet();

        assertEquals("( --- )", conjuntoA);
    }


}
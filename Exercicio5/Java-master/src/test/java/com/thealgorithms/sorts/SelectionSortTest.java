package com.thealgorithms.sorts;
import com.thealgorithms.sorts.SelectionSort;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class SelectionSortTest extends SortingAlgorithmTest {
    @Override
    SortAlgorithm getSortAlgorithm() {
        return new SelectionSort();
    }

    private final SelectionSort selectionSort = new SelectionSort();
    @Test
    void testandoArrayPadraoInteiros() {
        Integer[] input = {64, 25, 12, 22, 11};
        Integer[] expected = {11, 12, 22, 25, 64};
        Integer[] result = selectionSort.sort(input);
        assertArrayEquals(expected, result, "Array padrão não foi ordenado corretamente.");
    }
    @Test
    void testandoArrayVasio() {
        Integer[] input = {};
        Integer[] expected = {};
        Integer[] result = selectionSort.sort(input);
        assertArrayEquals(expected, result, "Array vazio deve permanecer vazio.");
    }

    @Test
    void testandoOrdenacaoDecrescente() {
        Integer[] input = {5, 4, 3, 2, 1};
        Integer[] expected = {1, 2, 3, 4, 5};
        Integer[] result = selectionSort.sort(input);
        assertArrayEquals(expected, result, "Array em ordem decrescente não foi ordenado corretamente.");
    }

    @Test
    void testandoArrayComValorDuplicado() {
        Integer[] input = {4, 2, 5, 2, 1, 4};
        Integer[] expected = {1, 2, 2, 4, 4, 5};
        Integer[] result = selectionSort.sort(input);
        assertArrayEquals(expected, result, "Array com duplicatas não foi ordenado corretamente.");
    }
    @Test
    void testandoArrayJaOrdenado() {
        Integer[] input = {1, 2, 3, 4, 5};
        Integer[] expected = {1, 2, 3, 4, 5};
        Integer[] result = selectionSort.sort(input);
        assertArrayEquals(expected, result, "Array já ordenado deve permanecer inalterado.");
    }
}
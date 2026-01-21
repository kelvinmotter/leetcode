package br.com.kelvindev;

import br.com.kelvindev.record.TwoSumInput;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TwoSumTest {

    @Test
    void deveRetornarIndicesCorretosQuandoExisteSolucao() {
        TwoSum twoSum = new TwoSum();
        TwoSumInput input = new TwoSumInput(new int[]{2, 7, 11, 15}, 9);

        int[] resultado = twoSum.solve(input);

        assertArrayEquals(new int[]{0, 1}, resultado);
    }

    @Test
    void deveRetornarIndicesCorretosComNumerosNegativos() {
        TwoSum twoSum = new TwoSum();
        TwoSumInput input = new TwoSumInput(new int[]{-3, 4, 3, 90}, 0);

        int[] resultado = twoSum.solve(input);

        assertArrayEquals(new int[]{0, 2}, resultado);
    }

    @Test
    void deveLancarExcecaoQuandoNaoExisteSolucao() {
        TwoSum twoSum = new TwoSum();
        TwoSumInput input = new TwoSumInput(new int[]{1, 2, 3}, 10);

        assertThrows(IllegalArgumentException.class, () -> twoSum.solve(input));
    }
}

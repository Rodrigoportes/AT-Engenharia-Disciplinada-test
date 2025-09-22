package br.com.infnet;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Suíte de testes para CalculoIMC.
 *
 * - "PartitionAndBoundaryTests" : testes de partição e limites (esperados passar com a implementação atual).
 * - "ReproducibilityBugTests"  : testes que reproduzem o comportamento incorreto observado (passam hoje,
 *                                servem como evidência do problema).
 * - "ExpectedBehaviorTests"    : testes que descrevem o comportamento correto desejado (DEVEM FALHAR com o código atual
 *                                — mostram o que precisa ser corrigido).
 *
 * Ajuste as mensagens / expectativas conforme você for alterando o código da classe CalculoIMC.
 */
public class CalculoIMCTest {

    // ---------- Partições e limites (espera-se que PASSEM com o código atual) ----------
    @Nested
    @DisplayName("Partições e Limites (comportamento atual)")
    class PartitionAndBoundaryTests {

        @Test
        @DisplayName("Valor extremamente baixo")
        void extremoBaixo() {
            assertEquals("Magreza grave", CalculoIMC.classificarIMC(10.0));
        }

        @Test
        @DisplayName("P_EQ: Magreza grave (< 16.0)")
        void magrezaGrave() {
            assertEquals("Magreza grave", CalculoIMC.classificarIMC(15.5));
        }

        @Test
        @DisplayName("Valor logo abaixo do limite 16.0 -> Magreza grave")
        void abaixoDe16() {
            assertEquals("Magreza grave", CalculoIMC.classificarIMC(15.9999999));
        }


        @Test
        @DisplayName("Valor logo acima do limite 16.0 -> Magreza moderada")
        void acimaDe16() {
            assertEquals("Magreza moderada", CalculoIMC.classificarIMC(16.0000001));
        }

        @Test
        @DisplayName("Meio da faixa: Magreza moderada")
        void meioMagrezaModerada() {
            assertEquals("Magreza moderada", CalculoIMC.classificarIMC(16.5));
        }



        @Test
        @DisplayName("Limite: IMC == 16.0 -> Magreza moderada")
        void limite16() {
            assertEquals("Magreza moderada", CalculoIMC.classificarIMC(16.0));
        }

        @Test
        @DisplayName("Limite: IMC == 17.0 -> Magreza leve")
        void limite17() {
            assertEquals("Magreza leve", CalculoIMC.classificarIMC(17.0));
        }

        @Test
        @DisplayName("Limite: IMC == 18.5 -> Saudável")
        void limite185() {
            assertEquals("Saudável", CalculoIMC.classificarIMC(18.5));
        }

        @Test
        @DisplayName("Meio da faixa: Saudável")
        void meioSaudavel() {
            assertEquals("Saudável", CalculoIMC.classificarIMC(21.5));
        }

        @Test
        @DisplayName("Limite: IMC == 25.0 -> Sobrepeso")
        void limite25() {
            assertEquals("Sobrepeso", CalculoIMC.classificarIMC(25.0));
        }

        @Test
        @DisplayName("Limite: IMC == 30.0 -> Obesidade Grau I")
        void limite30() {
            assertEquals("Obesidade Grau I", CalculoIMC.classificarIMC(30.0));
        }

        @Test
        @DisplayName("Limite: IMC == 35.0 -> Obesidade Grau II")
        void limite35() {
            assertEquals("Obesidade Grau II", CalculoIMC.classificarIMC(35.0));
        }

        @Test
        @DisplayName("Limite: IMC == 40.0 -> Obesidade Grau III")
        void limite40() {
            assertEquals("Obesidade Grau III", CalculoIMC.classificarIMC(40.0));
        }

        @Test
        @DisplayName("Valor extremamente alto")
        void extremoAlto() {
            assertEquals("Obesidade Grau III", CalculoIMC.classificarIMC(50.0));
        }
    }

    // ---------- Testes que documentam o comportamento INCORRETO observado (reprodutibilidade) ----------
    @Nested
    @DisplayName("Reproduzindo bugs observados (evidências) — estes TESTES DEVEM PASSAR hoje")
    class ReproducibilityBugTests {

        @Test
        @DisplayName("BUG: calcularPeso(0, 0) retorna NaN")
        void calcularPesoZeroZero_deveRetornarNaN() {
            double resultado = CalculoIMC.calcularPeso(0.0, 0.0);
            assertTrue(Double.isNaN(resultado), "Esperado NaN para 0/0 (comportamento atual)");
        }

        @Test
        @DisplayName("BUG: calcularPeso(70, 0) retorna +Infinity (divisão por zero não tratada)")
        void calcularPesoAlturaZero_retornaInfinity() {
            double resultado = CalculoIMC.calcularPeso(70.0, 0.0);
            assertEquals(Double.POSITIVE_INFINITY, resultado, "Esperado Infinity quando altura = 0 (comportamento atual)");
        }

        @Test
        @DisplayName("BUG: altura negativa é aceita (70 / (-1.7)^2) -> IMC positivo (comportamento atual)")
        void alturaNegativa_retornaIMCpositivo() {
            double resultado = CalculoIMC.calcularPeso(70.0, -1.7);
            // atualmente a implementação usa altura*altura, então o resultado é positivo ~24.22145
            assertEquals(24.221453287197235, resultado, 1e-12);
        }

        @Test
        @DisplayName("BUG: peso negativo é calculado (comportamento atual)")
        void pesoNegativo_retornaIMCnegativo() {
            double resultado = CalculoIMC.calcularPeso(-70.0, 1.7);
            assertEquals(-24.221453287197235, resultado, 1e-12);
        }

        @Test
        @DisplayName("BUG: classificarIMC(Double.NaN) atualmente retorna 'Obesidade Grau III' (comportamento observado)")
        void classificarNaN_atualComportamento() {
            String classificacao = CalculoIMC.classificarIMC(Double.NaN);
            // Observado nas execuções: classification falls into final else -> Obesidade Grau III
            assertEquals("Obesidade Grau III", classificacao);
        }


        // testes sobre parsing (entrada do usuário) — demonstram falhas de tratamento
        @Test
        @DisplayName("Entrada inválida: Double.parseDouble(\"abc\") lança NumberFormatException")
        void parseDouble_abc_lancaNumberFormatException() {
            assertThrows(NumberFormatException.class, () -> Double.parseDouble("abc"));
        }

        @Test
        @DisplayName("Entrada inválida: Double.parseDouble(\"#\") lança NumberFormatException")
        void parseDouble_simbolo_lancaNumberFormatException() {
            assertThrows(NumberFormatException.class, () -> Double.parseDouble("#"));
        }

        @Test
        @DisplayName("Entrada com vírgula: Double.parseDouble(\"60,5\") lança NumberFormatException (comportamento atual)")
        void parseDouble_virgula_lancaNumberFormatException() {
            assertThrows(NumberFormatException.class, () -> Double.parseDouble("60,5"));
        }
    }

    // ---------- Testes que definem o comportamento CORRETO esperado (DEVEM FALHAR com o código atual) ----------
    @Nested
    @DisplayName("Comportamento correto esperado (estes testes devem FALHAR até você implementar validação no código)")
    class ExpectedBehaviorTests {

        @Test
        @DisplayName("VAL_01: altura = 0 deveria ser inválida (deve lançar IllegalArgumentException)")
        void alturaZero_deveriaLancar() {
            // comportamento esperado: validar e lançar exceção
            assertThrows(IllegalArgumentException.class, () -> CalculoIMC.calcularPeso(70.0, 0.0));
        }

        @Test
        @DisplayName("VAL_02: peso <= 0 deveria ser inválido (deve lançar IllegalArgumentException)")
        void pesoNegativoOuZero_deveriaLancar() {
            assertThrows(IllegalArgumentException.class, () -> CalculoIMC.calcularPeso(0.0, 1.7));
            assertThrows(IllegalArgumentException.class, () -> CalculoIMC.calcularPeso(-70.0, 1.7));
        }

        @Test
        @DisplayName("VAL_03: altura negativa deveria ser inválida (deve lançar IllegalArgumentException)")
        void alturaNegativa_deveriaLancar() {
            assertThrows(IllegalArgumentException.class, () -> CalculoIMC.calcularPeso(70.0, -1.7));
        }

        @Test
        @DisplayName("VAL_04: classificarIMC(Double.NaN) deveria lançar/indicar entrada inválida")
        void classificarNaN_deveriaTratar() {
            // Esperamos que a função trate NaN (lançando exceção ou retornando uma mensagem específica).
            assertThrows(IllegalArgumentException.class, () -> CalculoIMC.classificarIMC(Double.NaN));
        }

    }
}

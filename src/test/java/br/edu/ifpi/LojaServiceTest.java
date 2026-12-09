package br.edu.ifpi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LojaServiceTest {
    private final LojaService loja = new LojaService();

    // Questão 01 - Cálculo de desconto
    @Test
    void descontoDeUmaCompraAbaixoDeCemReaisDeveSerZero() {
        // Arrange
        double valor = 99.99;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void descontoNoLimiteDeCemReaisDeveSerCincoPorcento() {
        // Arrange
        double valor = 100.0;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(5.0, resultado, 0.0001);
    }

    @Test
    void descontoAcimaDeCemReaisDeveSerCincoPorcento() {
        // Arrange
        double valor = 100.01;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(5.0005, resultado, 0.0001);
    }

    @Test
    void descontoNaFaixaIntermediariaDeveSerCincoPorcento() {
        // Arrange
        double valor = 199.99;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(9.9995, resultado, 0.0001);
    }

    @Test
    void descontoNoLimiteDeDuzentosReaisDeveSerDezPorcento() {
        // Arrange
        double valor = 200.0;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(20.0, resultado, 0.0001);
    }

    @Test
    void descontoAcimaDeDuzentosReaisDeveSerDezPorcento() {
        // Arrange
        double valor = 200.01;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(20.001, resultado, 0.0001);
    }

    // Questão 02 - Cálculo de frete
    @Test
    void premiumAbaixoDoLimitePagaDezReaisDeFrete() {
        // Arrange
        double valor = 299.99;

        // Act
        double resultado = loja.calcularFrete(valor, true);

        // Assert
        assertEquals(10.0, resultado, 0.0001);
    }

    @Test
    void clienteComumAbaixoDoLimitePagaVinteReaisDeFrete() {
        // Arrange
        double valor = 299.99;

        // Act
        double resultado = loja.calcularFrete(valor, false);

        // Assert
        assertEquals(20.0, resultado, 0.0001);
    }

    @Test
    void noLimiteDeTrezentosReaisFreteEGratuitoParaPremium() {
        // Arrange
        double valor = 300.0;

        // Act
        double resultado = loja.calcularFrete(valor, true);

        // Assert
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void noLimiteDeTrezentosReaisFreteEGratuitoParaClienteComum() {
        // Arrange
        double valor = 300.0;

        // Act
        double resultado = loja.calcularFrete(valor, false);

        // Assert
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void acimaDoLimiteFreteEGratuitoParaClienteComum() {
        // Arrange
        double valor = 300.01;

        // Act
        double resultado = loja.calcularFrete(valor, false);

        // Assert
        assertEquals(0.0, resultado, 0.0001);
    }

    // Questão 03 - Validação de cupom
    @Test
    void cupomValidoNoValorMinimoDeveSerAceito() {
        // Arrange
        String codigo = "PROMO10";
        double valor = 100.0;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void cupomComCodigoDiferenteDeveSerRejeitado() {
        // Arrange
        String codigo = "OUTRO";
        double valor = 200.0;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void cupomComLetrasMinusculasDeveSerRejeitado() {
        // Arrange
        String codigo = "promo10";
        double valor = 200.0;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void cupomAbaixoDoValorMinimoDeveSerRejeitado() {
        // Arrange
        String codigo = "PROMO10";
        double valor = 99.99;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void cupomExpiradoDeveSerRejeitado() {
        // Arrange
        String codigo = "PROMO10";
        double valor = 200.0;
        boolean expirado = true;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    // Questão 04 - Autorização de compra: tabela completa das 8 combinações
    @Test
    void deveAutorizarQuandoTodasAsCondicoesSaoVerdadeiras() {
        assertTrue(loja.autorizarCompra(true, true, true));
    }

    @Test
    void naoDeveAutorizarQuandoEstoqueEDisponivelMasPagamentoNaoEAprovado() {
        assertFalse(loja.autorizarCompra(true, true, false));
    }

    @Test
    void naoDeveAutorizarQuandoPagamentoEAprovadoMasEstoqueNaoEDisponivel() {
        assertFalse(loja.autorizarCompra(true, false, true));
    }

    @Test
    void naoDeveAutorizarQuandoEstoqueEPagamentoNaoSaoAprovados() {
        assertFalse(loja.autorizarCompra(true, false, false));
    }

    @Test
    void naoDeveAutorizarQuandoNaoEstaAutenticadoMasEstoqueEPagamentoEstaoOk() {
        assertFalse(loja.autorizarCompra(false, true, true));
    }

    @Test
    void naoDeveAutorizarQuandoNaoEstaAutenticadoEstoqueOkPagamentoRejeitado() {
        assertFalse(loja.autorizarCompra(false, true, false));
    }

    @Test
    void naoDeveAutorizarQuandoNaoEstaAutenticadoEstoqueIndisponivelPagamentoOk() {
        assertFalse(loja.autorizarCompra(false, false, true));
    }

    @Test
    void naoDeveAutorizarQuandoTodasAsCondicoesSaoFalsas() {
        assertFalse(loja.autorizarCompra(false, false, false));
    }
}

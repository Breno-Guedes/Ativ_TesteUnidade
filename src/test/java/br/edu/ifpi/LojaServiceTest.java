package br.edu.ifpi;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LojaServiceTest {
    private final LojaService loja = new LojaService();

    @Test
    @DisplayName("Q1: valor zero não recebe desconto")
    void descontoParaValorZeroDeveSerZero() {
        // Arrange
        double valor = 0.00;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(0.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q1: interior da faixa abaixo de R$ 100,00")
    void descontoParaValorDeCinquentaReaisDeveSerZero() {
        // Arrange
        double valor = 50.00;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(0.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q1: fronteira imediatamente abaixo de R$ 100,00")
    void descontoParaValorDe99E99DeveSerZero() {
        // Arrange
        double valor = 99.99;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(0.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q1: fronteira de R$ 100,00")
    void descontoParaValorDe100ReaisDeveSerCincoPorcento() {
        // Arrange
        double valor = 100.00;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(5.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q1: fronteira imediatamente acima de R$ 100,00")
    void descontoParaValorDe100E01DeveSerCincoPorcento() {
        // Arrange
        double valor = 100.01;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(5.0005, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q1: interior da faixa de R$ 100,00 a R$ 199,99")
    void descontoParaValorDe150ReaisDeveSerCincoPorcento() {
        // Arrange
        double valor = 150.00;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(7.50, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q1: fronteira de R$ 199,99")
    void descontoParaValorDe199E99DeveSerCincoPorcento() {
        // Arrange
        double valor = 199.99;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(9.9995, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q1: fronteira de R$ 200,00")
    void descontoParaValorDe200ReaisDeveSerDezPorcento() {
        // Arrange
        double valor = 200.00;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(20.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q1: interior da faixa a partir de R$ 200,00")
    void descontoParaValorDe250ReaisDeveSerDezPorcento() {
        // Arrange
        double valor = 250.00;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(25.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q1: fronteira imediatamente acima de R$ 200,00")
    void descontoParaValorDe200E01DeveSerDezPorcento() {
        // Arrange
        double valor = 200.01;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(20.001, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q2: premium paga R$ 10,00 abaixo do limite")
    void fretePremiumAbaixoDoLimiteDeveCustarDezReais() {
        // Arrange
        double valor = 100.00;
        boolean clientePremium = true;

        // Act
        double resultado = loja.calcularFrete(valor, clientePremium);

        // Assert
        assertEquals(10.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q2: cliente comum paga R$ 20,00 abaixo do limite")
    void freteComumAbaixoDoLimiteDeveCustarVinteReais() {
        // Arrange
        double valor = 100.00;
        boolean clientePremium = false;

        // Act
        double resultado = loja.calcularFrete(valor, clientePremium);

        // Assert
        assertEquals(20.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q2: premium paga R$ 10,00 imediatamente abaixo de R$ 300,00")
    void fretePremiumEm299E99DeveCustarDezReais() {
        // Arrange
        double valor = 299.99;
        boolean clientePremium = true;

        // Act
        double resultado = loja.calcularFrete(valor, clientePremium);

        // Assert
        assertEquals(10.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q2: cliente comum paga R$ 20,00 imediatamente abaixo de R$ 300,00")
    void freteComumEm299E99DeveCustarVinteReais() {
        // Arrange
        double valor = 299.99;
        boolean clientePremium = false;

        // Act
        double resultado = loja.calcularFrete(valor, clientePremium);

        // Assert
        assertEquals(20.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q2: frete grátis no limite para cliente premium")
    void fretePremiumEm300ReaisDeveSerGratis() {
        // Arrange
        double valor = 300.00;
        boolean clientePremium = true;

        // Act
        double resultado = loja.calcularFrete(valor, clientePremium);

        // Assert
        assertEquals(0.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q2: frete grátis no limite para cliente comum")
    void freteComumEm300ReaisDeveSerGratis() {
        // Arrange
        double valor = 300.00;
        boolean clientePremium = false;

        // Act
        double resultado = loja.calcularFrete(valor, clientePremium);

        // Assert
        assertEquals(0.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q2: frete grátis acima do limite para cliente comum")
    void freteComumAcimaDe300ReaisDeveSerGratis() {
        // Arrange
        double valor = 300.01;
        boolean clientePremium = false;

        // Act
        double resultado = loja.calcularFrete(valor, clientePremium);

        // Assert
        assertEquals(0.00, resultado, 0.0001);
    }

    @Test
    @DisplayName("Q3: cupom exato válido no valor mínimo")
    void cupomValidoNoValorMinimoDeveSerAceito() {
        // Arrange
        String codigo = "PROMO10";
        double valor = 100.00;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertTrue(resultado);
    }

    @Test
    @DisplayName("Q3: cupom válido logo acima do valor mínimo")
    void cupomValidoEm100E01DeveSerAceito() {
        // Arrange
        String codigo = "PROMO10";
        double valor = 100.01;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertTrue(resultado);
    }

    @Test
    @DisplayName("Q3: código diferente deve ser rejeitado")
    void cupomComCodigoDiferenteDeveSerRejeitado() {
        // Arrange
        String codigo = "OUTRO";
        double valor = 200.00;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Q3: código com letras minúsculas deve ser rejeitado")
    void cupomComLetrasMinusculasDeveSerRejeitado() {
        // Arrange
        String codigo = "promo10";
        double valor = 200.00;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Q3: valor abaixo do mínimo deve ser rejeitado")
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
    @DisplayName("Q3: cupom expirado deve ser rejeitado")
    void cupomExpiradoDeveSerRejeitado() {
        // Arrange
        String codigo = "PROMO10";
        double valor = 200.00;
        boolean expirado = true;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Q3: múltiplas condições falsas com código incorreto")
    void cupomComCodigoIncorretoValorBaixoEExpiradoDeveSerRejeitado() {
        // Arrange
        String codigo = "OUTRO";
        double valor = 99.99;
        boolean expirado = true;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Q3: valor baixo e cupom expirado devem ser rejeitados")
    void cupomComValorBaixoEExpiradoDeveSerRejeitado() {
        // Arrange
        String codigo = "PROMO10";
        double valor = 99.99;
        boolean expirado = true;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Q4: autoriza quando todas as condições são verdadeiras")
    void autorizaQuandoTodasAsCondicoesSaoVerdadeiras() {
        // Arrange
        boolean autenticado = true;
        boolean estoqueDisponivel = true;
        boolean pagamentoAprovado = true;

        // Act
        boolean resultado = loja.autorizarCompra(autenticado, estoqueDisponivel, pagamentoAprovado);

        // Assert
        assertTrue(resultado);
    }

    @Test
    @DisplayName("Q4: rejeita quando pagamento não foi aprovado")
    void rejeitaQuandoPagamentoNaoFoiAprovado() {
        // Arrange
        boolean autenticado = true;
        boolean estoqueDisponivel = true;
        boolean pagamentoAprovado = false;

        // Act
        boolean resultado = loja.autorizarCompra(autenticado, estoqueDisponivel, pagamentoAprovado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Q4: rejeita quando estoque não está disponível")
    void rejeitaQuandoEstoqueNaoEstaDisponivel() {
        // Arrange
        boolean autenticado = true;
        boolean estoqueDisponivel = false;
        boolean pagamentoAprovado = true;

        // Act
        boolean resultado = loja.autorizarCompra(autenticado, estoqueDisponivel, pagamentoAprovado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Q4: rejeita quando estoque e pagamento são falsos")
    void rejeitaQuandoEstoqueEPagamentoSaoFalsos() {
        // Arrange
        boolean autenticado = true;
        boolean estoqueDisponivel = false;
        boolean pagamentoAprovado = false;

        // Act
        boolean resultado = loja.autorizarCompra(autenticado, estoqueDisponivel, pagamentoAprovado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Q4: rejeita quando não está autenticado, mesmo com estoque e pagamento")
    void rejeitaQuandoNaoAutenticadoComEstoqueEPagamentoAprovados() {
        // Arrange
        boolean autenticado = false;
        boolean estoqueDisponivel = true;
        boolean pagamentoAprovado = true;

        // Act
        boolean resultado = loja.autorizarCompra(autenticado, estoqueDisponivel, pagamentoAprovado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Q4: rejeita quando não está autenticado, estoque sim e pagamento não")
    void rejeitaQuandoNaoAutenticadoComEstoqueDisponivelEPagamentoReprovado() {
        // Arrange
        boolean autenticado = false;
        boolean estoqueDisponivel = true;
        boolean pagamentoAprovado = false;

        // Act
        boolean resultado = loja.autorizarCompra(autenticado, estoqueDisponivel, pagamentoAprovado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Q4: rejeita quando não está autenticado, estoque não e pagamento sim")
    void rejeitaQuandoNaoAutenticadoComEstoqueIndisponivelEPagamentoAprovado() {
        // Arrange
        boolean autenticado = false;
        boolean estoqueDisponivel = false;
        boolean pagamentoAprovado = true;

        // Act
        boolean resultado = loja.autorizarCompra(autenticado, estoqueDisponivel, pagamentoAprovado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    @DisplayName("Q4: rejeita quando não está autenticado e estoque e pagamento são falsos")
    void rejeitaQuandoTodasAsCondicoesSaoFalsas() {
        // Arrange
        boolean autenticado = false;
        boolean estoqueDisponivel = false;
        boolean pagamentoAprovado = false;

        // Act
        boolean resultado = loja.autorizarCompra(autenticado, estoqueDisponivel, pagamentoAprovado);

        // Assert
        assertFalse(resultado);
    }
}

package steps;

import calculadora.Calculadora;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class CalculadoraSteps {

    private Calculadora calc;
    private int resultado;
    private String mensagemErro = "";

    @Given("que a calculadora está ligada")
    public void que_a_calculadora_esta_ligada() {
        calc = new Calculadora();
    }

    @When("eu somo {int} e {int}")
    public void eu_somo(int a, int b) {
        resultado = calc.somar(a, b);
    }

    @When("eu subtraio {int} e {int}")
    public void eu_subtraio(int a, int b) {
        resultado = calc.subtrair(a, b);
    }

    @When("eu multiplico {int} e {int}")
    public void eu_multiplico(int a, int b) {
        resultado = calc.multiplicar(a, b);
    }

    @When("eu divido {int} por {int}")
    public void eu_divido(int a, int b) {
        try {
            resultado = calc.dividir(a, b);
        } catch (IllegalArgumentException e) {
            mensagemErro = e.getMessage();
        }
    }

    @When("eu elevo {int} à potência de {int}")
    public void eu_elevo_a_potencia_de(int a, int b) {
        resultado = calc.elevarAPotencia(a, b);
    }

    @Then("o resultado deve ser {int}")
    public void o_resultado_deve_ser(int esperado) {
        assertEquals(esperado, resultado);
    }

    @Then("deve exibir uma mensagem de erro {string}")
    public void o_resultado_deve_exibir_uma_mensagem_de_erro(String esperado) {
        assertEquals(mensagemErro, esperado);
        assertThrows(IllegalArgumentException.class, () -> {
            throw new IllegalArgumentException(esperado);
        });
    }
}

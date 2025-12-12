package steps;

import calculadora.Calculadora;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.Assert.assertEquals;

public class CalculadoraSteps {

    private Calculadora calc;
    private int resultado;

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

    @Then("o resultado deve ser {int}")
    public void o_resultado_deve_ser(int esperado) {
        assertEquals(esperado, resultado);
    }

    @Then("o resultado da multiplicação deve ser {int}")
    public void o_resultado_da_multiplicacao_deve_ser(int esperado) {
        assertEquals(esperado, resultado);
    }
}

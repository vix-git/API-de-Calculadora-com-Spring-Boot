package br.edu.ifrn.calculadora.controller;

import java.util.Locale;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {

    @GetMapping("/somar/{numero1}/{numero2}")
    public double somar(@PathVariable double numero1, @PathVariable double numero2) {
        return numero1 + numero2;
    }

    @GetMapping("/subtrair")
    public double subtrair(@RequestParam double numero1, @RequestParam double numero2) {
        return numero1 - numero2;
    }

    @GetMapping("/calcular/{operacao}")
    public String calcular(@PathVariable String operacao, @RequestParam double numero1,
                           @RequestParam double numero2,
                           @RequestParam(defaultValue = "2") int casasDecimais) {
        if (casasDecimais < 0) {
            return "Erro: casasDecimais não pode ser negativo.";
        }

        double resultado;
        switch (operacao) {
            case "somar":
                resultado = numero1 + numero2;
                break;
            case "subtrair":
                resultado = numero1 - numero2;
                break;
            case "multiplicar":
                resultado = numero1 * numero2;
                break;
            case "dividir":
                if (numero2 == 0) {
                    return "Erro: não é possível dividir por zero.";
                }
                resultado = numero1 / numero2;
                break;
            default:
                return "Erro: operação inexistente.";
        }

        return "Operação: " + operacao + "\nNúmero 1: " + numero1 + "\nNúmero 2: " + numero2
                + "\nResultado: " + String.format(Locale.US, "%." + casasDecimais + "f", resultado);
    }

    @GetMapping("/par-ou-impar/{numero}")
    public String parOuImpar(@PathVariable int numero) {
        return numero % 2 == 0 ? "PAR" : "ÍMPAR";
    }

    @GetMapping("/analisar/{numero}")
    public String analisar(@PathVariable int numero) {
        String paridade = numero % 2 == 0 ? "PAR" : "ÍMPAR";
        String classificacao = numero > 0 ? "POSITIVO" : numero < 0 ? "NEGATIVO" : "ZERO";
        return "Número: " + numero + "\nPar ou ímpar: " + paridade
                + "\nPositivo, negativo ou zero: " + classificacao
                + "\nDobro: " + (numero * 2L) + "\nMetade: " + (numero / 2.0)
                + "\nQuadrado: " + ((long) numero * numero);
    }

    @GetMapping("/media")
    public String media(@RequestParam double nota1, @RequestParam double nota2, @RequestParam double nota3) {
        double media = (nota1 + nota2 + nota3) / 3;
        String situacao = media >= 7 ? "APROVADO" : media >= 4 ? "RECUPERAÇÃO" : "REPROVADO";
        return "Média: " + media + "\nSituação: " + situacao;
    }
}

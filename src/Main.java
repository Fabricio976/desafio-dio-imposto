import br.com.exemplo.strategy.Icms;
import br.com.exemplo.strategy.ImpostoStrategy;
import br.com.exemplo.strategy.Ipi;
import br.com.exemplo.strategy.model.Orcamento;

public class Main {
    public static void main(String[] args) {
        Orcamento orcamento = new Orcamento(1000.00);

        // Calculando o ICMS
        ImpostoStrategy icms = new Icms();
        double valorIcms = orcamento.calcularImposto(icms);
        System.out.println("Valor do ICMS: R$ " + String.format("%.2f", valorIcms));

        // Calculando o IPI
        ImpostoStrategy ipi = new Ipi();
        double valorIpi = orcamento.calcularImposto(ipi);
        System.out.println("Valor do IPI: R$ " + String.format("%.2f", valorIpi));
    }
}
package ListaExercicios3Unidade.Exercise9;

public class CalculadoraMultaPadrao implements CalculadoraMulta {
    private static final Double VALOR_MULTA_POR_DIA = 2.50;

    @Override
    public Double calcularMulta(Integer diasAtraso) {
        if (diasAtraso == null || diasAtraso <= 0) {
            return 0.0;
        }
        // Unboxing implícito de Integer e Double para cálculo aritmético e autoboxing no retorno
        double total = diasAtraso * VALOR_MULTA_POR_DIA;
        return total;
    }
}

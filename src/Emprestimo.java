public class Emprestimo {
    double valor;
    int parcelas;

    public Emprestimo(double valor, int parcelas){
        this.valor = valor;
        this.parcelas = parcelas;
    }
        public void calcular(){
            double total = valor / parcelas;
            System.out.println("Cada parcela: R$ " + total);
        }

}

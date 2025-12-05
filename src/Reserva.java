public class Reserva {
    private String nome;
    private String tipo;
    private int dias;
    private double valor;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double valorTotal() {
        double total = this.dias * this.valor;
        return total;
    }

    @Override
    public String toString() {
        return "Reserva{" + "nome=" + this.nome + ", tipo=" + this.tipo + ", dias=" + String.valueOf(this.dias) + ", valor=" + String.valueOf(this.valor) + "}";
    }
}

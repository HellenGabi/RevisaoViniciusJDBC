package org.example.MODEL;

public class MateriaisUtilizados {

    private int idOrdem;
    private int idMateriaPrima;
    private double quantidade;

    public MateriaisUtilizados(int idOrdem, int idMateriaPrima, double quantidade) {
        this.idOrdem = idOrdem;
        this.idMateriaPrima = idMateriaPrima;
        this.quantidade = quantidade;
    }

    public int getIdOrdem() {
        return idOrdem;
    }

    public void setIdOrdem(int idOrdem) {
        this.idOrdem = idOrdem;
    }

    public int getIdMateriaPrima() {
        return idMateriaPrima;
    }

    public void setIdMateriaPrima(int idMateriaPrima) {
        this.idMateriaPrima = idMateriaPrima;
    }

    public double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(double quantidade) {
        this.quantidade = quantidade;
    }
}

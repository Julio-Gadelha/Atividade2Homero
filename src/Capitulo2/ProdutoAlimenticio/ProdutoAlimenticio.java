package Capitulo2.ProdutoAlimenticio;

import java.time.LocalDate;

public class ProdutoAlimenticio extends  Produto {
    LocalDate dataValidade;

    public boolean estaVencido() {

        return dataValidade.isBefore(LocalDate.now());
    }

}

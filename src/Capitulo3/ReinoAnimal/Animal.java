package Capitulo3.ReinoAnimal;

public  class Animal {
    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

   public void FazerSom(){

   }

    @Override
    public String toString() {
        return "O nome do animal é   " +getNome() ;
    }
}

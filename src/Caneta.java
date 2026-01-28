public class Caneta {
    private String cor;
    private String marca;
    private float ponta;
    private boolean tampada;

    public Caneta(String cor, String marca, float ponta, boolean tampada) {
        this.cor = cor;
        this.marca = marca;
        this.ponta = ponta;
        this.tampada = tampada;
    }

    public String getCor() {
        return cor;
    }

    public String getMarca() {
        return marca;
    }

    public float getPonta() {
        return ponta;
    }

    public boolean isTampada() {
        return tampada;
    }

    public void tampar(){
        this.tampada = true;
    }
    public void destampar(){
        this.tampada = false;
    }

    public String escrever(){
        if (this.tampada){
            return "Não posso escrever, estou tampada.";
        }else {
            return "Estou escrevendo...";
        }
    }

}

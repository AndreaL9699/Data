import java.time.LocalDate;
public class ProdottoAlimentare{
    public String nome;
    public double prezzo;
    public  LocalDate datascadenza;
    public ProdottoAlimentare(String nome,double prezzo, LocalDate datascadenza ){
        this.nome = nome;
        this.prezzo = prezzo;
        this.datascadenza = datascadenza;
    }

    public double calcolaprezzo( LocalDate dataodierna){
        if(dataodierna.isBefore(datascadenza.minusDays(3))){
            return prezzo -(prezzo*20/100);
        }else{
            return prezzo;
        }
    }
}
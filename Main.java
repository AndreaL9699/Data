import java.time.LocalDate;
public class Main{
    public static void main(String [] args){
        LocalDate dataodierna = LocalDate.now();
        LocalDate datascadenza = LocalDate.of(2025, 9, 5);

        ProdottoAlimentare p1 = new ProdottoAlimentare("pane", 25.0, datascadenza);
        double prezzoFinale = p1.calcolaprezzo(dataodierna);

        System.out.println("Prezzo finale: " + prezzoFinale);
    }
}
    

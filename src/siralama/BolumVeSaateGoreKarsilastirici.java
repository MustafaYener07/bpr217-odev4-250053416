package siralama;

import java.util.Comparator;
import model.Randevu;

public class BolumVeSaateGoreKarsilastirici implements Comparator<Randevu> {
    @Override
    public int compare(Randevu birinci, Randevu ikinci) {
        int bolumFarki = birinci.getBolum().compareTo(ikinci.getBolum());
        if (bolumFarki != 0) {
            return bolumFarki;
        }
        return birinci.getSaat().compareTo(ikinci.getSaat());
    }
}

package siralama;

import java.util.Comparator;
import model.Randevu;

public class SaateGoreKarsilastirici implements Comparator<Randevu> {
    @Override
    public int compare(Randevu birinci, Randevu ikinci) {
        return birinci.getSaat().compareTo(ikinci.getSaat());
    }
}

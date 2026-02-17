/**
 * Bölümdeki bir dersi temsil eder.
 * Ders adı, ders kodu ve AKTS değeri tutulur.
 */
public class Ders {

    /** Dersin adı. */
    private String dersAdi;

    /** Dersin kodu. */
    private String dersKodu;

    /** Dersin AKTS değeri (tamsayı). */
    private int akts;

    /**
     * Ders nesnesi oluşturur.
     *
     * @param dersAdi ders adı
     * @param dersKodu ders kodu
     * @param akts dersin AKTS değeri
     */
    public Ders(String dersAdi, String dersKodu, int akts) {
        this.dersAdi = dersAdi;
        this.dersKodu = dersKodu;
        this.akts = akts;
    }

    /**
     * @return ders adını döndürür
     */
    public String getDersAdi() {
        return dersAdi;
    }

    /**
     * @return ders kodunu döndürür
     */
    public String getDersKodu() {
        return dersKodu;
    }

    /**
     * @return dersin AKTS değerini döndürür
     */
    public int getAkts() {
        return akts;
    }

    /**
     * Ders bilgisini kısa metin olarak döndürür.
     *
     * @return dersin kısa metni
     */
    @Override
    public String toString() {
        return dersAdi + " [" + dersKodu + "] (AKTS=" + akts + ")";
    }
}

import java.time.LocalDate;

/**
 * Üniversitedeki bir bölümü temsil eder.
 * Proje gereksinimlerine göre bölüm adı, web sayfası ve kuruluş tarihi tutulur.
 */
public class Bolum {

    /** Bölümün adı. */
    private String bolumAdi;

    /** Bölümün resmi web sayfası adresi. */
    private String webSayfasi;

    /** Bölümün kuruluş tarihi. */
    private LocalDate kurulusTarihi;

    /**
     * Bölüm nesnesi oluşturur.
     *
     * @param bolumAdi bölüm adı
     * @param webSayfasi bölüm web sayfası
     * @param kurulusTarihi kuruluş tarihi
     */
    public Bolum(String bolumAdi, String webSayfasi, LocalDate kurulusTarihi) {
        this.bolumAdi = bolumAdi;
        this.webSayfasi = webSayfasi;
        this.kurulusTarihi = kurulusTarihi;
    }

    /**
     * @return bölüm adını döndürür
     */
    public String getBolumAdi() {
        return bolumAdi;
    }

    /**
     * @return bölüm web sayfasını döndürür
     */
    public String getWebSayfasi() {
        return webSayfasi;
    }

    /**
     * @return bölüm kuruluş tarihini döndürür
     */
    public LocalDate getKurulusTarihi() {
        return kurulusTarihi;
    }

    /**
     * Bölümü kısa metin olarak döndürür.
     *
     * @return bölüm bilgisi
     */
    @Override
    public String toString() {
        return bolumAdi + " (" + webSayfasi + ", " + kurulusTarihi + ")";
    }
}

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Bir öğrenciyi temsil eder.
 * Öğrencinin kişisel bilgileri, bağlı olduğu bölüm ve ders notları tutulur.
 */
public class Ogrenci {

    /** Öğrencinin adı. */
    private String isim;

    /** Öğrencinin soyadı. */
    private String soyisim;

    /** Öğrencinin numarası (tamsayı). */
    private int ogrenciNumarasi;

    /** Öğrencinin doğum tarihi. */
    private LocalDate dogumTarihi;

    /** Öğrencinin bağlı olduğu bölüm. */
    private Bolum bolum;

    /**
     * Öğrencinin ders notları.
     * Anahtar: Ders, Değer: HarfNotu (AA/BA/...)
     */
    private Map<Ders, HarfNotu> notlar = new LinkedHashMap<>();

    /** Hesaplanan genel not ortalaması (GPA). */
    private double gpa;

    /**
     * Öğrenci nesnesi oluşturur.
     *
     * @param isim öğrenci adı
     * @param soyisim öğrenci soyadı
     * @param ogrenciNumarasi öğrenci numarası
     * @param dogumTarihi doğum tarihi
     * @param bolum bağlı olduğu bölüm
     */
    public Ogrenci(String isim, String soyisim, int ogrenciNumarasi, LocalDate dogumTarihi, Bolum bolum) {
        this.isim = isim;
        this.soyisim = soyisim;
        this.ogrenciNumarasi = ogrenciNumarasi;
        this.dogumTarihi = dogumTarihi;
        this.bolum = bolum;
    }

    /** @return öğrencinin adını döndürür */
    public String getIsim() {
        return isim;
    }

    /** @return öğrencinin soyadını döndürür */
    public String getSoyisim() {
        return soyisim;
    }

    /** @return öğrenci numarasını döndürür */
    public int getOgrenciNumarasi() {
        return ogrenciNumarasi;
    }

    /** @return öğrencinin doğum tarihini döndürür */
    public LocalDate getDogumTarihi() {
        return dogumTarihi;
    }

    /** @return öğrencinin bölümünü döndürür */
    public Bolum getBolum() {
        return bolum;
    }

    /** @return ders-not koleksiyonunu döndürür */
    public Map<Ders, HarfNotu> getNotlar() {
        return notlar;
    }

    /**
     * Bir ders için harf notu atar.
     *
     * @param ders ders
     * @param harfNotu harf notu
     */
    public void setNot(Ders ders, HarfNotu harfNotu) {
        notlar.put(ders, harfNotu);
    }

    /** @return hesaplanan GPA değerini döndürür */
    public double getGpa() {
        return gpa;
    }

    /**
     * GPA değerini ayarlar.
     *
     * @param gpa genel not ortalaması
     */
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    /**
     * @return "İsim Soyisim" birleşik metnini döndürür
     */
    public String getAdSoyad() {
        return isim + " " + soyisim;
    }

    /**
     * Öğrenciyi kısa metin olarak döndürür.
     *
     * @return "no - ad soyad"
     */
    @Override
    public String toString() {
        return ogrenciNumarasi + " - " + getAdSoyad();
    }
}

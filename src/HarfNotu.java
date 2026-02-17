/**
 * Harf notlarını ve sayısal karşılıklarını temsil eder.
 * Baremler proje dokümanında verilen tabloya göre sabittir.
 */
public enum HarfNotu {

    /** 4.00 */
    AA(4.00),
    /** 3.50 */
    BA(3.50),
    /** 3.25 */
    BB(3.25),
    /** 3.00 */
    CB(3.00),
    /** 2.50 */
    CC(2.50),
    /** 2.25 */
    DC(2.25),
    /** 2.00 */
    DD(2.00),
    /** 1.50 */
    FD(1.50),
    /** 0.00 */
    FF(0.00);

    /** Harf notunun sayısal katsayısı. */
    private final double katsayi;

    /**
     * Enum sabitini katsayı ile oluşturur.
     *
     * @param katsayi sayısal karşılık
     */
    HarfNotu(double katsayi) {
        this.katsayi = katsayi;
    }

    /**
     * @return harf notunun sayısal karşılığını döndürür
     */
    public double getKatsayi() {
        return katsayi;
    }

    /**
     * Girilen metni HarfNotu enum tipine dönüştürür.
     * Metin başındaki ve sonundaki boşluklar temizlenir ve
     * büyük harfe çevrilerek kontrol edilir.
     * Geçerli bir harf notu değilse {@code null} döndürülür.
     *
     * @param s Harf notunu temsil eden metin (ör: "aa", " BB ", "cb")
     * @return Eşleşen HarfNotu değeri, eşleşme yoksa {@code null}
     */
    public static HarfNotu parse(String s) {

        if (s == null) {
            return null;
        }

        String giris = s.trim().toUpperCase();

        for (HarfNotu not : HarfNotu.values()) {
            if (not.name().equals(giris)) {
                return not;
            }
        }

        return null;
    }

}

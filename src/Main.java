import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/**
 * BM445 Java Programlama Final Projesi - CLI Uygulaması
 * Gereksinimler:
 * - Bölüm bilgileri alınır.
 * - İstenildiği kadar öğrenci girilir, "son" ile bitirilir.
 * - İstenildiği kadar ders girilir, "son" ile bitirilir.
 * - Her öğrenci için her dersin harf notu alınır (AA, BA, ...).
 * - AKTS ağırlıklı GPA hesaplanır ve azalan sırada yazdırılır.
 * - Aynı çıktı sonuclar.txt dosyasına yazılır.
 * Not: Tüm girişler beklenmedik durumlara karşı güvenli hale getirilmiştir;
 * program çökmeden kontrollü şekilde sonlanır.
 */
public class Main {

    /**
     * Program giriş noktası.
     *
     * @param args komut satırı argümanları
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Bolum bolum = bolumBilgisiAl(sc);

            List<Ogrenci> ogrenciler = ogrenciBilgileriAl(sc, bolum);
            List<Ders> dersler = dersBilgileriAl(sc);

            if (!ogrenciler.isEmpty() && !dersler.isEmpty()) {
                notlariAl(sc, ogrenciler, dersler);
                gpaHesapla(ogrenciler, dersler);
            } else {
                System.out.println("Uyarı: Öğrenci veya ders listesi boş. GPA hesaplanmadı.");
            }

            ogrenciler.sort(Comparator.comparingDouble(Ogrenci::getGpa).reversed());
            yazdirVeDosyayaYaz(ogrenciler);

        } catch (Exception e) {
            System.out.println("Beklenmedik bir hata oluştu, program güvenli şekilde sonlandırılıyor.");
        } finally {
            sc.close();
        }
    }

    /**
     * Konsoldan bölüm bilgilerini alır.
     *
     * @param sc scanner
     * @return Bolum nesnesi
     */
    private static Bolum bolumBilgisiAl(Scanner sc) {
        System.out.println("Bölüm bilgilerini giriniz");

        String bolumAdi = InputUtil.readNonEmpty(sc, "Bölüm adı: ");
        String web = InputUtil.readNonEmpty(sc, "Bölüm web sayfası: ");
        LocalDate kurulus = InputUtil.readDate(sc, "Kuruluş tarihi");

        return new Bolum(bolumAdi, web, kurulus);
    }

    /**
     * Konsoldan istenildiği kadar öğrenci alır. "son" ile biter.
     *
     * @param sc scanner
     * @param bolum öğrencilerin bağlı olacağı bölüm
     * @return öğrenci listesi
     */
    private static List<Ogrenci> ogrenciBilgileriAl(Scanner sc, Bolum bolum) {
        System.out.println("Öğrenci bilgilerini giriniz");

        List<Ogrenci> ogrenciler = new ArrayList<>();

        while (true) {
            String kontrol = InputUtil.readLine(sc, "Yeni öğrenci eklemek için ENTER, bitirmek için 'son' yazınız: ");
            if (InputUtil.isSon(kontrol)) break;

            String isim = InputUtil.readName(sc, "İsim: ");
            String soyisim = InputUtil.readName(sc, "Soy isim: ");
            int no = InputUtil.readInt(sc, "Öğrenci numarası: ");
            LocalDate dogum = InputUtil.readDate(sc, "Doğum tarihi");

            Ogrenci o = new Ogrenci(isim, soyisim, no, dogum, bolum);
            ogrenciler.add(o);

            System.out.println("Öğrenci eklendi: " + o);
        }

        return ogrenciler;
    }

    /**
     * Konsoldan istenildiği kadar ders alır. "son" ile biter.
     *
     * @param sc scanner
     * @return ders listesi
     */
    private static List<Ders> dersBilgileriAl(Scanner sc) {
        System.out.println("Ders bilgilerini giriniz");

        List<Ders> dersler = new ArrayList<>();

        while (true) {
            String kontrol = InputUtil.readLine(sc, "Yeni ders eklemek için ENTER, bitirmek için 'son' yazınız: ");
            if (InputUtil.isSon(kontrol)) break;

            String dersAdi = InputUtil.readNonEmpty(sc, "Ders adı: ");
            String dersKodu = InputUtil.readNonEmpty(sc, "Ders kodu: ");
            int akts = InputUtil.readIntMin(sc, "AKTS: ", 1);

            dersler.add(new Ders(dersAdi, dersKodu, akts));
            System.out.println("Ders eklendi.");
        }

        return dersler;
    }

    /**
     * Her öğrenci için her dersin harf notunu kullanıcıdan alır.
     *
     * @param sc scanner
     * @param ogrenciler öğrenci listesi
     * @param dersler ders listesi
     */
    private static void notlariAl(Scanner sc, List<Ogrenci> ogrenciler, List<Ders> dersler) {
        for (Ogrenci ogr : ogrenciler) {
            System.out.println("" + ogr.getAdSoyad() + " için tüm ders sonuçlarını giriniz");

            for (Ders ders : dersler) {
                while (true) {
                    String giris = InputUtil.readNonEmpty(sc,
                            ders.getDersAdi() + " dersi için ders notunu giriniz (AA, BA, BB, ...): ");

                    HarfNotu hn = HarfNotu.parse(giris);
                    if (hn != null) {
                        ogr.setNot(ders, hn);
                        break;
                    }
                    System.out.println("Geçersiz harf notu. Örn: AA, BA, BB, CB, CC, DC, DD, FD, FF");
                }
            }
        }
    }

    /**
     * AKTS ağırlıklı GPA hesaplar:
     * GPA = sum(AKTS_i * Not_i) / sum(AKTS_i)
     *
     * @param ogrenciler öğrenci listesi
     * @param dersler ders listesi
     */
    private static void gpaHesapla(List<Ogrenci> ogrenciler, List<Ders> dersler) {
        for (Ogrenci ogr : ogrenciler) {
            int toplamAkts = 0;
            double toplamAgirlikli = 0.0;

            for (Ders ders : dersler) {
                HarfNotu hn = ogr.getNotlar().get(ders);
                if (hn == null) continue;

                toplamAkts += ders.getAkts();
                toplamAgirlikli += ders.getAkts() * hn.getKatsayi();
            }

            double gpa = (toplamAkts == 0) ? 0.0 : (toplamAgirlikli / toplamAkts);
            ogr.setGpa(gpa);
        }
    }

    /**
     * Öğrencileri konsola yazar ve aynı çıktıyı sonuclar.txt dosyasına kaydeder.
     *
     * @param ogrenciler sıralanmış öğrenci listesi
     */
    /**
     * Öğrencileri konsola yazar ve aynı çıktıyı sonuclar.txt dosyasına kaydeder.
     *
     * @param ogrenciler sıralanmış öğrenci listesi
     */
    private static void yazdirVeDosyayaYaz(List<Ogrenci> ogrenciler) {

        String header = "--- SONUÇLAR (GPA'ya göre azalan) ---";

        // Boş listeyse bile crash yok; raporda da gösterilebilir.
        if (ogrenciler == null || ogrenciler.isEmpty()) {
            System.out.println("\n" + header);
            System.out.println("Kayıt bulunamadı.");
            // Dosyaya da yaz
            try (PrintWriter pw = new PrintWriter(new FileWriter("sonuclar.txt"))) {
                pw.println(header);
                pw.println("Kayıt bulunamadı.");
            } catch (IOException e) {
                System.out.println("sonuclar.txt yazılırken hata oluştu: " + e.getMessage());
            }
            return;
        }

        // Konsol
        System.out.println("\n" + header);
        for (int i = 0; i < ogrenciler.size(); i++) {
            Ogrenci o = ogrenciler.get(i);
            System.out.println(buildResultLine(i + 1, o));
        }

        // Dosya: aynı dizin (çalıştırılan klasör) -> proje isterine uygun
        try (PrintWriter pw = new PrintWriter(new FileWriter("sonuclar.txt"))) {
            pw.println(header);
            for (int i = 0; i < ogrenciler.size(); i++) {
                Ogrenci o = ogrenciler.get(i);
                pw.println(buildResultLine(i + 1, o));
            }
        } catch (IOException e) {
            System.out.println("sonuclar.txt yazılırken hata oluştu: " + e.getMessage());
        }
    }

    /**
     * GPA değerini iki ondalık basamakla yazmak için güvenli format üretir.
     *
     * @param gpa genel not ortalaması
     * @return formatlı metin (örn: 3.25)
     */
    private static String formatGpa(double gpa) {
        return String.format(java.util.Locale.US, "%.2f", gpa);
    }

    /**
     * Tek bir satır sonuç üretir (hem konsol hem dosya aynı satırı kullanır).
     *
     * @param sira sıra numarası (1’den başlar)
     * @param o öğrenci
     * @return sonuç satırı
     */
    private static String buildResultLine(int sira, Ogrenci o) {
        // Format: "1) 2023001 - Ali Veli | GPA: 3.25"
        return sira + ") " + o.toString() + " | GPA: " + formatGpa(o.getGpa());
    }

}

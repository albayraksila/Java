import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Basit veri giriş yardımcı sınıfı.
 * nextLine() ile okur, parse edilecekse try/catch ile tekrar sorar.
 */
public class InputUtil {

    private static final DateTimeFormatter DATE_FMT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /** Ekrana mesaj basıp satır okur. */
    public static String readLine(Scanner sc, String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    /** Boş geçilemeyen metin okur. */
    public static String readNonEmpty(Scanner sc, String message) {
        while (true) {
            String s = readLine(sc, message).trim();
            if (!s.isEmpty()) return s;
            System.out.println("Boş bırakılamaz, tekrar giriniz.");
        }
    }

    /**
     * Kullanıcıdan isim bilgisi okur.
     * Girilen metin boş olamaz ve rakam içeremez.
     * Hatalı girişte tekrar sorar.
     *
     * @param sc Scanner nesnesi
     * @param message ekranda gösterilecek mesaj
     * @return rakam içermeyen isim metni
     */
    public static String readName(Scanner sc, String message) {
        while (true) {
            String s = readNonEmpty(sc, message);
            boolean hasDigit = false;

            for (int i = 0; i < s.length(); i++) {
                if (Character.isDigit(s.charAt(i))) {
                    hasDigit = true;
                    break;
                }
            }

            if (!hasDigit) {
                return s.trim();
            }

            System.out.println("İsim alanına sayı girilemez. Tekrar giriniz.");
        }
    }

    /**
     * "son" yazılana kadar veri alınacak yerlerde kullanışlı.
     * Kullanıcı "son" yazarsa null döner, yoksa metni döner.
     */
    public static String readTextOrSon(Scanner sc, String message) {
        String s = readNonEmpty(sc, message);
        if (isSon(s)) return null;
        return s;
    }

    /** Tamsayı okur. */
    public static int readInt(Scanner sc, String message) {
        while (true) {
            String s = readNonEmpty(sc, message);
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Hatalı giriş. Lütfen tamsayı giriniz.");
            }
        }
    }

    /**
     * Girilen tamsayının en az belirtilen değer kadar olmasını sağlar.
     * Şart sağlanmazsa kullanıcıdan tekrar giriş ister.
     *
     * @param sc Scanner nesnesi
     * @param message ekranda gösterilecek mesaj
     * @param min alınabilecek en küçük değer
     * @return min veya daha büyük bir tamsayı
     */
    public static int readIntMin(Scanner sc, String message, int min) {
        while (true) {
            int value = readInt(sc, message);

            if (value >= min) {
                return value;
            }

            System.out.println("Girilen değer en az " + min + " olmalıdır.");
        }
    }


    /** dd.MM.yyyy formatında tarih okur. */
    public static LocalDate readDate(Scanner sc, String message) {
        while (true) {
            String s = readNonEmpty(sc, message + " (dd.MM.yyyy): ");
            try {
                return LocalDate.parse(s, DATE_FMT);
            } catch (DateTimeParseException e) {
                System.out.println("Hatalı tarih. Örnek: 05.01.2004");
            }
        }
    }

    /** Kullanıcı "son" yazdı mı? */
    public static boolean isSon(String s) {
        return s != null && s.trim().equalsIgnoreCase("son");
    }
}

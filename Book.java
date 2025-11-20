package Books;

public class Book {
    private int id;
    private String nazva;
    private String avtor;
    private String vydavnytstvo;
    private int rik;
    private int storinky;
    private double tsina;

    // конструктор
    public Book(int id, String nazva, String avtor, String vydavnytstvo, int rik, int storinky, double tsina) {
        this.id = id;
        this.nazva = nazva;
        this.avtor = avtor;
        this.vydavnytstvo = vydavnytstvo;
        this.rik = rik;
        this.storinky = storinky;
        this.tsina = tsina;
    }

    // get/set
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNazva() { return nazva; }
    public void setNazva(String nazva) { this.nazva = nazva; }

    public String getAvtor() { return avtor; }
    public void setAvtor(String avtor) { this.avtor = avtor; }

    public String getVydavnytstvo() { return vydavnytstvo; }
    public void setVydavnytstvo(String vydavnytstvo) { this.vydavnytstvo = vydavnytstvo; }

    public int getRik() { return rik; }
    public void setRik(int rik) { this.rik = rik; }

    public int getStorinky() { return storinky; }
    public void setStorinky(int storinky) { this.storinky = storinky; }

    public double getTsina() { return tsina; }
    public void setTsina(double tsina) { this.tsina = tsina; }

    // toString для виводу в консоль
    @Override
    public String toString() {
        return "Книга{" +
                "№=" + id +
                ", назва='" + nazva + '\'' +
                ", автор='" + avtor + '\'' +
                ", видавництво='" + vydavnytstvo + '\'' +
                ", рік=" + rik +
                ", сторінки=" + storinky +
                ", ціна=" + tsina +
                '}';
    }

    // метод для форматування книги для запису у файл
    public String toFileString() {
        return id + ";" + nazva + ";" + avtor + ";" + vydavnytstvo + ";" + rik + ";" + storinky + ";" + tsina;
    }
}
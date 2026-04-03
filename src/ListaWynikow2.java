public class ListaWynikow2 {
    private String Nazwa;
    private int Wynik;

    public ListaWynikow2(String Nazwa, int Wynik) {
        this.Nazwa = Nazwa;
        this.Wynik = Wynik;
    }

    public String getNazwa() {
        return Nazwa;
    }

    public void setNazwa(String nazwa) {
        Nazwa = nazwa;
    }

    public int getWynik() {
        return Wynik;
    }

    public void setWynik(int wynik) {
        Wynik = wynik;
    }

    public String toString() { return "  Proba:  " +Nazwa + "    Wynik:  " + Wynik; }
}


public class Controller {

    private final Model model;
    private final View view;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;

        view.getPrzyciskOblicz().addActionListener(e -> oblicz());
    }

    void oblicz() {
        try {
            int liczba = Integer.parseInt(view.getLiczbaText());
            int wynik = model.obliczKwadrat(liczba);
            view.setWynik(String.valueOf(wynik));
        } catch (NumberFormatException e) {
            view.setWynik("podaj liczbe");
        }
    }
}
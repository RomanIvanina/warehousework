import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage pervoeOkno) {
        Sklad sklad = new Sklad(500);
        Magazin magazin = new Magazin();
        IgrovoyDvizhok dvizhok = new IgrovoyDvizhok(sklad, magazin);
        KontrollerSklada upravitel = new KontrollerSklada(dvizhok);

        Scene scena = new Scene(upravitel.createView(), 600, 500);
        pervoeOkno.setTitle("Борьба с вредителями на складе");
        pervoeOkno.setScene(scena);
        pervoeOkno.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
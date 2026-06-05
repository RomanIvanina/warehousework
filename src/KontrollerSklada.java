import java.util.ArrayList;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class KontrollerSklada {
    private IgrovoyDvizhok dvizhok;
    private Label metkaDnya;
    private Label metkaDeneg;
    private TextArea poleResursov;
    private TextArea poleVrediteley;
    private TextArea poleInventar;
    private ComboBox<String> vyborYada;
    private Button knopkaSledDen;
    private Button knopkaKupitYad;
    private Button knopkaTravit;
    private Button knopkaAvtoShag;
    private Timeline avtoShagTimeline;
    private boolean avtoShagActive = false;

    public KontrollerSklada(IgrovoyDvizhok dvizhok) {
        this.dvizhok = dvizhok;
    }

    public BorderPane createView() {
        BorderPane koren = new BorderPane();
        koren.setPadding(new Insets(10));

        VBox verh = new VBox(5);
        metkaDnya = new Label("День: 0");
        metkaDeneg = new Label("Деньги: 0");
        verh.getChildren().addAll(metkaDnya, metkaDeneg);
        koren.setTop(verh);

        HBox centr = new HBox(20);
        poleResursov = new TextArea();
        poleResursov.setPrefColumnCount(20);
        poleResursov.setPrefRowCount(15);
        poleResursov.setEditable(false);
        poleVrediteley = new TextArea();
        poleVrediteley.setPrefColumnCount(20);
        poleVrediteley.setPrefRowCount(15);
        poleVrediteley.setEditable(false);
        poleInventar = new TextArea();
        poleInventar.setPrefColumnCount(20);
        poleInventar.setPrefRowCount(15);
        poleInventar.setEditable(false);
        centr.getChildren().addAll(poleResursov, poleVrediteley, poleInventar);
        koren.setCenter(centr);

        VBox niz = new VBox(10);
        HBox panelYada = new HBox(5);
        vyborYada = new ComboBox<String>();
        vyborYada.getItems().add("Крысиный яд");
        vyborYada.getItems().add("Инсектицид");
        vyborYada.getItems().add("Антиплесень");
        vyborYada.setValue("Крысиный яд");
        knopkaKupitYad = new Button("Купить средство");
        knopkaTravit = new Button("Травить!");
        panelYada.getChildren().addAll(vyborYada, knopkaKupitYad, knopkaTravit);

        HBox panelShagov = new HBox(10);
        knopkaSledDen = new Button("Следующий день");
        knopkaAvtoShag = new Button("Автошаг");
        panelShagov.getChildren().addAll(knopkaSledDen, knopkaAvtoShag);

        niz.getChildren().addAll(panelYada, panelShagov);
        koren.setBottom(niz);

        avtoShagTimeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            dvizhok.nextDay();
            obnovitEkran();
            if (dvizhok.getWarehouse().getTotalResourceQuantity() == 0 || dvizhok.getWarehouse().getMoney() < 0) {
                ostanovitAvtoShag();
            }
        }));
        avtoShagTimeline.setCycleCount(Timeline.INDEFINITE);

        knopkaKupitYad.setOnAction(new KupitHandler());
        knopkaTravit.setOnAction(new TravitiHandler());
        knopkaSledDen.setOnAction(new SledDenHandler());
        knopkaAvtoShag.setOnAction(e -> perekluchitAvtoShag());

        obnovitEkran();
        return koren;
    }

    private void perekluchitAvtoShag() {
        if (avtoShagActive) {
            ostanovitAvtoShag();
        } else {
            zapustitAvtoShag();
        }
    }

    private void zapustitAvtoShag() {
        if (avtoShagActive) return;
        avtoShagActive = true;
        knopkaAvtoShag.setText("Стоп");
        knopkaSledDen.setDisable(true);
        knopkaKupitYad.setDisable(true);
        knopkaTravit.setDisable(true);
        avtoShagTimeline.play();
    }

    private void ostanovitAvtoShag() {
        if (!avtoShagActive) return;
        avtoShagActive = false;
        knopkaAvtoShag.setText("Автошаг");
        knopkaSledDen.setDisable(false);
        knopkaKupitYad.setDisable(false);
        knopkaTravit.setDisable(false);
        avtoShagTimeline.stop();
    }

    private void preervatAvtoShag() {
        if (avtoShagActive) {
            ostanovitAvtoShag();
        }
    }

    private void obnovitEkran() {
        metkaDnya.setText("День: " + dvizhok.getDay());
        metkaDeneg.setText("Деньги: " + dvizhok.getWarehouse().getMoney());

        StringBuilder sbRes = new StringBuilder("РЕСУРСЫ:\n");
        for (int i = 0; i < dvizhok.getWarehouse().getResources().size(); i++) {
            sbRes.append(dvizhok.getWarehouse().getResources().get(i).toString()).append("\n");
        }
        poleResursov.setText(sbRes.toString());

        StringBuilder sbVred = new StringBuilder("ВРЕДИТЕЛИ:\n");
        for (int i = 0; i < dvizhok.getWarehouse().getPests().size(); i++) {
            sbVred.append(dvizhok.getWarehouse().getPests().get(i).toString()).append("\n");
        }
        if (dvizhok.getWarehouse().getPests().isEmpty()) sbVred.append("Нет вредителей\n");
        poleVrediteley.setText(sbVred.toString());

        StringBuilder sbInv = new StringBuilder("ИНВЕНТАРЬ:\n");
        ArrayList<Yad> inventar = dvizhok.getInventory();
        if (inventar.isEmpty()) {
            sbInv.append("Пусто\n");
        } else {
            for (int i = 0; i < inventar.size(); i++) {
                Yad y = inventar.get(i);
                sbInv.append(y.getName()).append(" (против ").append(y.getTargetPestName()).append(")\n");
            }
        }
        poleInventar.setText(sbInv.toString());
    }

    private class KupitHandler implements EventHandler<ActionEvent> {
        public void handle(ActionEvent sobytie) {
            preervatAvtoShag();
            String vybran = vyborYada.getValue();
            if (dvizhok.buyPoison(vybran)) {
                pokazatSoobshenie("Успех", "Вы купили " + vybran + ". Он добавлен в инвентарь.");
                obnovitEkran();
            } else {
                pokazatSoobshenie("Ошибка", "Недостаточно денег!");
            }
        }
    }

    private class TravitiHandler implements EventHandler<ActionEvent> {
        public void handle(ActionEvent sobytie) {
            preervatAvtoShag();
            String vybran = vyborYada.getValue();
            if (dvizhok.usePoison(vybran)) {
                pokazatSoobshenie("Успех", "Яд использован! Вредители уничтожены.");
                obnovitEkran();
            } else {
                pokazatSoobshenie("Ошибка", "Нет такого яда в инвентаре или нет вредителей!");
            }
        }
    }

    private class SledDenHandler implements EventHandler<ActionEvent> {
        public void handle(ActionEvent sobytie) {
            preervatAvtoShag();
            dvizhok.nextDay();
            obnovitEkran();
        }
    }

    private void pokazatSoobshenie(String zagolovok, String text) {
        Alert opoveshenie = new Alert(Alert.AlertType.INFORMATION);
        opoveshenie.setTitle(zagolovok);
        opoveshenie.setHeaderText(null);
        opoveshenie.setContentText(text);
        opoveshenie.showAndWait();
    }
}
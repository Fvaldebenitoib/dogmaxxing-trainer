package cl.duoc.dogmaxxingtrainer.controller;

import cl.duoc.dogmaxxingtrainer.App;
import javafx.animation.Animation;
import javafx.animation.TranslateTransition;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.SVGPath;
import javafx.scene.shape.StrokeLineJoin;
import javafx.scene.transform.Scale;
import javafx.util.Duration;

final class Mascotas {
    // Contornos en las coordenadas originales de cada foto.
    private static final String DRAKO = """
        M130 514 Q122 469 158 371 Q178 349 223 334
        C297 193 402 150 537 154 Q595 74 655 106
        Q759 65 774 149 L805 266 Q811 313 753 300
        L716 259 L680 283 Q708 418 671 517
        C710 684 613 755 456 728 Q392 710 385 632
        Q322 602 271 522 Q208 547 193 475
        Q143 629 130 514 Z
        """;
    private static final String KIMBU = """
        M75 270 Q59 224 94 171 L81 163 L120 162 L103 143
        Q140 146 173 121 L210 136 Q266 106 307 113
        L357 48 L340 103 L383 94 L369 106 L461 133
        L452 154 L466 168 L453 179 L465 197 L449 207
        Q470 246 448 271 L460 282 L438 298
        Q456 363 392 423 L398 434 L350 450 L342 464
        L308 453 Q271 483 217 456 Q165 450 144 411
        Q101 383 118 291 L102 302 L110 273 L86 286 Z
        """;
    private static final String LUNA = """
        M226 398 Q236 370 258 350 Q268 320 270 300
        L246 278 Q238 242 250 218 Q264 196 292 194
        Q340 186 382 194 Q432 190 468 218
        Q494 248 496 300 Q499 345 478 370
        Q440 425 360 445 Q310 452 285 440
        Q262 435 245 425 Q232 418 230 408 Z
        """;
    private static final String BJORN = """
        M92 282 Q96 255 112 240 Q110 180 135 130
        Q165 85 232 64 Q300 20 358 2 Q358 50 330 90
        Q360 110 380 125 Q430 118 458 130 Q440 190 360 215
        Q330 260 300 280 Q250 300 210 315 Q175 330 155 330
        Q150 348 120 345 Q96 330 92 282 Z
        """;
    private static final String EMMA = """
        M145 105 Q190 115 240 150 Q262 130 285 95
        Q300 30 322 12 Q350 40 372 140 Q390 180 395 240
        Q408 268 413 295 Q408 325 385 335 Q355 348 320 340
        Q270 345 220 320 Q185 290 178 240 Q150 190 145 105 Z
        """;
    private static final String ROCKY = """
        M150 95 Q215 70 300 88 Q335 100 350 125
        Q372 160 365 195 Q352 225 325 232 Q300 270 262 290
        Q225 305 190 290 Q155 270 140 235 Q112 230 102 195
        Q98 150 120 125 Q132 105 150 95 Z
        """;
    private static final String CELIA = """
        M250 300 Q300 160 420 90 Q560 10 760 5
        Q960 0 1050 60 Q1100 140 1110 300 Q1125 460 1110 620
        Q1150 760 1110 860 Q1040 920 900 920 Q800 920 720 860
        Q620 800 520 760 Q430 730 360 710 Q300 650 270 520
        Q235 420 250 300 Z
        """;

    static void decorar(Button drako, Button kimbu, Button luna, Button bjorn, Button emma, Button rocky, Button celia) {
        decorar(drako, "drako.jpeg", DRAKO, 1.65);
        decorar(kimbu, "kimbu.png", KIMBU, 2.05);
        decorar(luna, "luna.jpeg", LUNA, 1.85);
        decorar(bjorn, "bjorn.png", BJORN, 1.75);
        decorar(emma, "emma.jpeg", EMMA, 1.95);
        decorar(rocky, "rocky.png", ROCKY, 1.7);
        decorar(celia, "celia.jpeg", CELIA, 1.9);
    }

    private static void decorar(Button boton, String archivo, String contorno, double segundos) {
        var recurso = App.class.getResource(archivo);
        if (recurso == null) {
            System.err.println("No se encontró la foto de " + boton.getText() + ": " + archivo);
            return;
        }
        Image foto = new Image(recurso.toExternalForm());
        SVGPath cara = new SVGPath();
        cara.setContent(contorno);
        cara.setFill(new ImagePattern(foto, 0, 0, foto.getWidth(), foto.getHeight(), false));
        double escala = 62 / cara.getBoundsInLocal().getHeight();
        cara.setStroke(Color.FLORALWHITE);
        cara.setStrokeWidth(2.5 / escala);
        cara.setStrokeLineJoin(StrokeLineJoin.ROUND);
        cara.getTransforms().add(new Scale(escala, escala));
        boton.setGraphic(new Group(cara));
        boton.setTooltip(new Tooltip("Ver ficha de " + boton.getText()));

        TranslateTransition flotar = new TranslateTransition(Duration.seconds(segundos), boton.getGraphic());
        flotar.setFromY(3);
        flotar.setToY(-3);
        flotar.setAutoReverse(true);
        flotar.setCycleCount(Animation.INDEFINITE);
        boton.sceneProperty().addListener((obs, anterior, actual) -> {
            if (actual == null) flotar.stop();
            else flotar.play();
        });
    }
}

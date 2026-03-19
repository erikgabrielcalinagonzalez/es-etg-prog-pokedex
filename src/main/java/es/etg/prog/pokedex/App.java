package es.etg.prog.pokedex;

import es.etg.prog.pokedex.controller.PokedexController;
import es.etg.prog.pokedex.view.PokedexView;

public class App {
    public static void main(String[] args) {
        PokedexView vew = new PokedexView();
        PokedexController cont = new PokedexController(vew);

        cont.init();
    }
}
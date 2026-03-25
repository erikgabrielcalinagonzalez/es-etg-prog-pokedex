package es.etg.prog.pokedex.controller;


import es.etg.prog.pokedex.view.PokedexView;

public class PokedexController {
    private PokedexView pokedexView;

    public PokedexController(PokedexView pokedexView) {
        this.pokedexView = pokedexView;
    }
    
    public void init(){
        boolean salir = false;
        int opcion;

        while (!salir) {
            pokedexView.mostrarMenu();
            opcion = pokedexView.leerEntero();
            switch (opcion){
                case pokedexView.O
            }
        }
        
    }

    
}

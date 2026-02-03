package it.sportovunque.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import it.sportovunque.model.Palestra;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;

public class GestioneFile {

    public static List<Palestra> leggiPalestre(String path) {
        try {
            Gson gson = new Gson();
            Type tipoLista = new TypeToken<List<Palestra>>() {}.getType();
            return gson.fromJson(new FileReader(path), tipoLista);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

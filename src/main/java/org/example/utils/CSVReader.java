package org.example.utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CSVReader {

    public static List<Map<String, String>> leer(String ruta) throws Exception {
        List<Map<String, String>> testdata = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(Objects.requireNonNull(
                        CSVReader.class.getClassLoader().getResourceAsStream(ruta))))) {

            List<String> headers = Arrays.asList(br.readLine().split(","));

            String linea;
            while ((linea = br.readLine()) != null) {
                String[] valores = linea.split(",");
                Map<String, String> fila = new HashMap<>();
                for (int i = 0; i < headers.size(); i++) {
                    String key = headers.get(i).trim();
                    String value = i < valores.length ? valores[i].trim() : "";
                    fila.put(key, value);
                }
                testdata.add(fila);
            }
        }

        return testdata;
    }


}

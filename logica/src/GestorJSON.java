package src;

import java.io.*;

public class GestorJSON {
    public static ListaLigada cargar(String ruta) {
        ListaLigada lista = new ListaLigada();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.startsWith("{")) {
                    String l1 = br.readLine().trim(); // nota
                    String l2 = br.readLine().trim(); // figura
                    String l3 = br.readLine().trim(); // octava
                    String nota = l1.split(":")[1].replace("\"", "").replace(",", "").trim();
                    String figura = l2.split(":")[1].replace("\"", "").replace(",", "").trim();
                    int octava = Integer.parseInt(l3.split(":")[1].replace(",", "").replace("}", "").trim());
                    lista.agregar(new NotaMusical(Nota.valueOf(nota), Figura.valueOf(figura), octava));
                }
            }
        } catch (Exception e) {
            System.out.println("Archivo JSON no encontrado, iniciando lista vacía.");
        }
        return lista;
    }
}
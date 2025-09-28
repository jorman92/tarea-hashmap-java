/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package informacionpersonal;

import java.util.HashMap;

/**
 *
 * @author HP
 */
public class InformacionPersonal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // 1. Crear el mapa
        HashMap<String, Object> informacion = new HashMap<>();
        informacion.put("nombre", "Yorman Hurtado");
        informacion.put("edad", 33);
        informacion.put("ciudad", "Venecia");
        
        // 2. Acceder y modificar valores
        informacion.put("ciudad", "Padua");
        informacion.put("profesion", "Estudiante");
        
        // 3. Verificar existencia de claves
        if (!informacion.containsKey("telefono")) {
        informacion.putIfAbsent("telefono", "00393391238926");
        
        }
    
        // 4. Eliminar una clave
        informacion.remove("edad");
        
        // 5. Imprimir el resultado
        System.out.println("Contenido final del HashMap:");
        for (String clave : informacion.keySet()) {
            System.out.println(clave + ": " + informacion.get(clave));
        }
    }
}
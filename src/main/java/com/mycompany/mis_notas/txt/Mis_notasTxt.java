/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mis_notas.txt;
import java.io.*;
/**
 *
 * @author HP
 */
public class Mis_notasTxt {

    public static void main(String[] args) {
        String nombreArchivo = "mis_notas.txt";
        try {
            FileWriter fw = new FileWriter(nombreArchivo);
            PrintWriter pw = new PrintWriter(fw);
           pw.println("En cada tarea aprendo algo nuevo.");
           pw.println("FileWriter y PrintWriter ayudan a escribir lineas.");
          pw.println("BufferedReader ayuda a leer linea por linea.");
           pw.close();
           fw.close();
        System.out.println("Nuevo archivo creado correctamente.\n");
        } catch (IOException e){
            System.out.println("Nose puede escribir en el archivo:" + e.getMessage());
        }
            try {
              FileReader fr = new FileReader(nombreArchivo);
                BufferedReader br = new BufferedReader(fr);
                String linea;
                while ((linea = br.readLine()) != null){
                 System.out.println("Notas:" + linea);
                }
               br.close();
               fr.close();
                } catch (IOException e){
                 System.out.println("Nose puede leer el archivo: " + e.getMessage());
                }        
                
            }
        }



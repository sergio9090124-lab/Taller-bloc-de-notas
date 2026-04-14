package es.Studium.Ejercicios;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Ejercicio11
{
	public static void main(String[] args)
	{
		// Teclado
		BufferedReader lectura = new BufferedReader(new
				InputStreamReader(System.in));
		// Ficheros
		String nombreFichero1 = "";
		FileWriter fichero1;
		BufferedWriter buffer1;
		PrintWriter salida1;
		String nombreFichero2 = "";
		FileReader fichero2;
		BufferedReader entrada2;
		// Cadena para guardar líneas de fichero2
		String linea2;
		try
		{
			// Pedir nombre fichero
			System.out.println("Indicar el nombre del primer fichero:");
			nombreFichero1 = lectura.readLine();
			// Pedir nombre fichero
			System.out.println("Indicar el nombre del segundo fichero:");
			nombreFichero2 = lectura.readLine();
			// Abrir el fichero1 en modo escritura añadiendo
			fichero1 = new FileWriter(nombreFichero1, true);
			buffer1 = new BufferedWriter(fichero1);
			salida1 = new PrintWriter(buffer1);
			// Abrir el fichero2 en modo lectura
			fichero2 = new FileReader(nombreFichero2);
			entrada2 = new BufferedReader(fichero2);
			while((linea2 = entrada2.readLine())!=null)
			{
				salida1.println(); // Añadir salto de línea
				salida1.print(linea2);
			}
			System.out.println("¡Archivo actualizado correctamente!");
			// Cerrar objetos
			entrada2.close();
			buffer1.close();
			fichero1.close();
			fichero2.close();
		}
		catch(FileNotFoundException e)
		{
			System.err.println("Archivo NO encontrado");
		}
		catch(IOException i)
		{
			System.err.println("Se produjo un error de Archivo");
		}
	}
}
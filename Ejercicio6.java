package es.Studium.Ejercicios;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ejercicio6
{
	public static void main(String[] args)
	{
		Scanner teclado = new Scanner(System.in);
		String nombreFichero1, nombreFichero2;
		System.out.println("Dame el nombre del fichero original:");
		nombreFichero1 = teclado.nextLine();
		System.out.println("Dame el nombre del fichero copia:");
		nombreFichero2 = teclado.nextLine();
		teclado.close();

		String contenidoFichero = "";
		try
		{
			// Obtener contenido fichero1
			// Origen de los datos en el proyecto anterior
			FileReader fr = new FileReader(nombreFichero1);
			// Buffer de lectura
			BufferedReader entrada = new BufferedReader(fr);
			String linea;
			// Sacar texto línea a línea del fichero
			while((linea=entrada.readLine())!=null)
			{
				contenidoFichero += linea + "\n";
			}
			FileWriter fw = new FileWriter(nombreFichero2);
			BufferedWriter bw = new BufferedWriter(fw);
			// Objeto para la escritura
			PrintWriter salida = new PrintWriter(bw);
			salida.println(contenidoFichero);
			salida.close();
			bw.close();
			fw.close();
			entrada.close();
			fr.close();
			System.out.println("Información copiada correctamente");
		}
		catch(FileNotFoundException fnfe)
		{
			System.err.println("No se encuentra el fichero");
		}
		catch(IOException ioe)
		{
			System.err.println("Error de lectura de fichero");
		}
	}
}
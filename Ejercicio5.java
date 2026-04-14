package es.Studium.Ejercicios;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio5
{
	public static void main(String[] args)
	{
		Scanner teclado = new Scanner(System.in);
		String nombreFichero1, nombreFichero2;
		System.out.println("Dame el nombre del primer fichero:");
		nombreFichero1 = teclado.nextLine();
		System.out.println("Dame el nombre del segundo fichero:");
		nombreFichero2 = teclado.nextLine();
		teclado.close();

		String contenidoFichero1 = "", contenidoFichero2 = "";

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
				contenidoFichero1 += linea;
			}
			// Obtener contenido fichero2
			fr = new FileReader(nombreFichero2);
			entrada = new BufferedReader(fr);
			linea = "";
			while((linea=entrada.readLine())!=null)
			{
				contenidoFichero2 = contenidoFichero2 + linea;
			}
			// Cerrar elementos orden inverso
			entrada.close();
			fr.close();
			// Comparar
			if(contenidoFichero1.equals(contenidoFichero2))
			{
				System.out.println("Los contenidos son iguales");
			}
			else
			{
				System.out.println("Los contenidos NO son iguales");
			}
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
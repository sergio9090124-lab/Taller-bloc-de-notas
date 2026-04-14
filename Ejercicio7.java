package es.Studium.Ejercicios;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ejercicio7
{
	public static void main(String[] args)
	{
		Scanner teclado = new Scanner(System.in);
		String fichero1 = "";
		String fichero2 = "";
		String respuesta = "";
		String lineaTexto = "";

		try
		{
			// Preguntamos al usuario por el nombre de los ficheros
			System.out.println("Indicar el nombre del primer fichero:");
			fichero1 = teclado.nextLine();
			System.out.println("Indicar el nombre del segundo fichero:");
			fichero2 = teclado.nextLine();
			// Origen de los datos
			FileReader fr1 = new FileReader(fichero1);
			// Destino de los datos
			FileWriter fw2 = null;
			File file = new File(fichero2);
			// El fichero Existe
			if (file.exists())
			{
				System.out.println("El segundo fichero YA existe. ¿Quieres sobreescribir (Sí/No)?:");
				respuesta = teclado.nextLine();
				if(respuesta.equals("No"))
				{
					fw2 = new FileWriter(fichero2, true);
				}
				else
				{
					fw2 = new FileWriter(fichero2, false);
				}
			}
			// El fichero NO existe
			else
			{
				fw2 = new FileWriter(fichero2);
			}
			// Buffer de lectura
			BufferedReader entrada = new BufferedReader(fr1);
			// Buffer de salida
			BufferedWriter bw = new BufferedWriter(fw2);
			// Objeto para "guardar" en fichero
			PrintWriter salida = new PrintWriter(bw);
			// Bucle para sacar la información del fichero origen
			while((lineaTexto=entrada.readLine())!=null)
			{
				salida.println(lineaTexto);
			}
			System.out.println("Archivo "+ fichero1 + " copiado en " + fichero2);
			//Cerrar los objetos
			entrada.close();
			bw.close();
			fr1.close();
			fw2.close();
			teclado.close();
			salida.close();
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
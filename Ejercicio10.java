package es.Studium.Ejercicios;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejercicio10
{
	public static void main(String[] args)
	{
		// Teclado
		BufferedReader lectura = new BufferedReader(new
				InputStreamReader(System.in));
		// Fichero
		String nombreFichero = "";
		FileReader fichero;
		BufferedReader entrada;
		// Palabra buscada
		String palabraBuscada = "";
		// Cadena para sacar líneas del fichero
		String linea = "";
		// Booleano que indica el resultado final
		int contador = 0;
		try
		{
			// Pedir el nombre del fichero
			System.out.println("Indicar el nombre del fichero:");
			nombreFichero = lectura.readLine();
			// Abrir el fichero
			fichero = new FileReader(nombreFichero);
			entrada = new BufferedReader(fichero);
			// Pedir la palabra a buscar
			System.out.println("Indicar la palabra a buscar en el fichero:");
			palabraBuscada = lectura.readLine();
			// Sacar las líneas del fichero y buscar la palabra
			while(((linea = entrada.readLine())!=null))
			{
				for(int i=0; i<linea.length();i++)
				{
					int pos = linea.indexOf(palabraBuscada,i);
					if(pos == i)
					{
						contador++;
						i = i + palabraBuscada.length();
					}
				}
			}
			// Mostrar el resultado
			if(contador>=1)
			{
				System.out.println("La palabra " + palabraBuscada + " está en el fichero indicado " + contador + " veces." );
			}
			else
			{
				System.out.println("La palabra " + palabraBuscada + " no está en el fichero indicado");
			}
			// Cerrar componentes abiertos
			entrada.close();
			fichero.close();
			lectura.close();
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
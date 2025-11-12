package ficheros_nutricionista;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.text.NumberFormat;
import java.text.ParseException;

public class nutricionista {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		String linea=null;
		String [] campos;
		String[] arrayNombre = new String[404];
		String[] arrayEstado = new String[404];
		double[] arrayCalorias = new double[404];
		double[] arrayGrasas = new double[404];
		double[] arrayProteinas = new double[404];
		double[] arrayCarbohidratos = new double[404];
		String[] arrayTipos = new String[404];
		
		File file = new File("C:\\Users\\1AWA-9\\Documents\\ficheros\\janariak.txt");
		try {
			
			Scanner scFile = new Scanner (file);
			int i=0;
			while (scFile.hasNext()) {
				linea=scFile.nextLine();
				campos=linea.split(";");
				arrayNombre[i]=campos[0];
				arrayEstado[i] = campos[1];
				arrayCalorias[i] = Double.parseDouble(campos[2].replace(",", "."));
				arrayGrasas[i] = Double.parseDouble(campos[3].replace(",", "."));
				arrayProteinas[i] = Double.parseDouble(campos[4].replace(",", "."));
				arrayCarbohidratos[i] = Double.parseDouble(campos[5].replace(",", "."));
				arrayTipos[i] = campos[6];
				i++;
			}
			
			scFile.close();
			for( i = 0; i < arrayNombre.length; i++) {
				
				System.out.println(arrayNombre[i] + " | " + arrayEstado[i] + " | " + arrayCalorias[i] + " | " + arrayGrasas[i] + " | " + arrayProteinas[i] + " | " + arrayCarbohidratos[i] + " | " + arrayTipos[i]);
			
			}
			scFile.close();
		}
		catch (FileNotFoundException e){
			e.printStackTrace();
		}
		
		
		int input;
		do {
			System.out.println("Que opcion quieres consultar? "
					+ "\r\n"
					+ "    1. Dado un tipo de alimento, mostrar todos los alimentos de ese tipo.\r\n"
					+ "    2. Dado un tipo de alimento, mostrar la media de calorías de los alimentos de ese tipo.\r\n"
					+ "    3. Dado un tipo de alimento, mostrar la cantidad de ese tipo de alimentos.\r\n"
					+ "    4. Dado el alimento y el estado, mostrar sus valores nutricionales.\r\n"
					+ "    5. Dado el alimento, mostrar los valores nutricionales según el estado.\r\n"
					+ "");
			input = sc.nextInt();
			
		switch (input) {
		case 1: {
			mostrarAlimento(arrayNombre, arrayTipos);
			break;
		}
		
		case 2: {
			calcularMediaCalorias(arrayCalorias, arrayTipos, arrayNombre);
			break;
		}
		case 3: {
			mostrar_cantidad(arrayTipos, arrayNombre);
			break;
		}
		case 4: {
			mostrarValoresNutricionales(arrayTipos,arrayNombre,arrayEstado, arrayProteinas, arrayCalorias, arrayGrasas, arrayCarbohidratos);
			break;
		}
		case 5: {
			estadoValoresNutricionales(arrayTipos, arrayNombre, arrayEstado, arrayProteinas, arrayCalorias, arrayGrasas, arrayCarbohidratos);
			break;
		}	
		}
		} while (input < 6);

	}

	/*Dado un tipo de alimento, mostrar todos los alimentos de ese tipo */
	public static void mostrarAlimento (String[] arrayNombre, String[] arrayTipos) {
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Dime un tipo de alimento: ");
		String input = sc.nextLine(); 
		System.out.println("\nBuscando:" + input.toUpperCase() + "\n");
		boolean existe = false;
		
		for(int i = 0; i < arrayNombre.length; i++ ) {
			
			if(input.equalsIgnoreCase(arrayTipos[i]) ) {
				existe = true;
				System.out.println("- " + arrayNombre[i]);
			}
			
		} if (existe == false) {
			System.out.println("No existe ese tipo de alimento");
		}
	}
	
/* Dado un tipo de alimento, mostrar la media de calorías de los alimentos de ese tipo. */
	
	public static void calcularMediaCalorias (double[] arrayCalorias, String[] arrayTipos, String[] arrayNombre) {
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Dime un tipo de alimento: ");
		String input = sc.next();
		double suma = 0;
		int cont = 0;
		for(int i = 0; i<arrayNombre.length; i++) {
			
			if (input.equalsIgnoreCase(arrayTipos[i])) {
				cont ++;
				System.out.println(arrayNombre[i] + ": " + arrayCalorias[i]);
				
				suma = suma + arrayCalorias[i];
				 
				
				
			}
		}
		System.out.println(suma + " / " + cont);
		suma = suma / cont;
		System.out.printf("la media de calorias es de : %.4f", suma );
	}
	
	/*Dado un tipo de alimento, mostrar la cantidad de ese tipo de alimentos.*/
	
	public static void mostrar_cantidad (String [] array_tipo, String[] array_nombre) 	{
		
		Scanner sc = new Scanner (System.in);	
		System.out.println("Introduce un tipo de alimento");
		String input = sc.next();
		
		int cont = 0;
		
		for(int i = 0; i < array_nombre.length; i++) {
			if (input.equalsIgnoreCase(array_tipo[i])) {
				cont ++;
				System.out.println(array_tipo[i]);
				
			}
		}
		System.out.println("La cantidad total para el alimento: " + input.toUpperCase() + " es de: " + cont );
	}
	
	/* Dado el alimento y el estado, mostrar sus valores nutricionales. */
	public static void mostrarValoresNutricionales (String [] arrayTipo, String [] arrayNombre, String[] estado, double[] proteinas, double[] calorias, double[] grasas, double[] carbs) {
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Introduce un  alimento");
		String alimentoIntroducido = sc.next();
		
		System.out.println("Introduce el estado del alimento");
		String estadoIntroducido = sc.next();
		
		for (int i = 0; i < arrayNombre.length; i++) {
			
			if (alimentoIntroducido.equalsIgnoreCase(arrayNombre[i]) && estadoIntroducido.equalsIgnoreCase(estado[i])) {
				System.out.println("proteinas: "+ proteinas[i]);
				System.out.println("calorias: "+ calorias[i]);
				System.out.println("proteinas: "+ proteinas[i]);
				System.out.println("grasas: "+ grasas[i]);
				System.out.println("carbohidratos: "+ carbs[i]);
			}
		}
	}
	
	/* Dado el alimento, mostrar los valores nutricionales según el estado.*/
	public static void estadoValoresNutricionales (String [] arrayTipo, String [] arrayNombre, String[] estado, double[] proteinas, double[] calorias, double[] grasas, double[] carbs) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Introduce un alimento");
		String input = sc.next();
		
		for (int i = 0; i < arrayNombre.length; i++) {
			
			if (input.equalsIgnoreCase(arrayNombre[i]) ) {
				System.out.println("Estado :" + estado[i]);
				System.out.println("proteinas: "+ proteinas[i]);
				System.out.println("calorias: "+ calorias[i]);
				System.out.println("proteinas: "+ proteinas[i]);
				System.out.println("grasas: "+ grasas[i]);
				System.out.println("carbohidratos: "+ carbs[i]);
			}
				
		}
	}
}

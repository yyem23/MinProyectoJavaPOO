package POOI;

import java.io.*;
import java.util.ArrayList;

public class ArchivoEmpresa {
	
	
	private static final String ARCHIVO = "empleados.txt";
	
	
	//guardad
	public static void guardar(ArrayList<Empleado> empleados) {
		
		try(PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))){
		
			for(Empleado e : empleados) {
				
				if(e instanceof Gerente) {
					Gerente g = (Gerente) e;
					
					pw.println("GERENTE" + g.nombre + "," + g.salario + g.calcularSalarioAnual());
				}else {
					pw.println("EMPLEADO" + e.nombre + e.salario);
				}
				
			}
		}catch(IOException e) {
			System.out.println("Error al guardar los archivos");
		}
		
	}
	
	
	
	
	
	
	
	public static ArrayList<Empleado> cargar(){
		
		ArrayList<Empleado> lista = new ArrayList<>();
		
		File archivo = new File(ARCHIVO);
		if(!archivo.exists()) return lista;
		
		try(BufferedReader br = new BufferedReader(new FileReader(archivo))){
			
			String linea;
			
			while((linea = br.readLine()) !=null) {
				
				String [] datos = linea.split(",");
				
				if(datos[0].equals("EMPLEADO")) {
					lista.add(new Empleado(
							datos[1],
							Double.parseDouble(datos[2])));
				}
				

                if (datos[0].equals("GERENTE")) {
                    double salario = Double.parseDouble(datos[2]);
                    double totalAnual = Double.parseDouble(datos[3]);
                    double bono = totalAnual - (salario * 12);

                    lista.add(new Gerente(
                            datos[1],
                            salario,
                            bono
                    ));
                }
				
				
			}
		}catch(IOException e) {
			 System.out.println("Error al cargar archivo.");
			
			 
		}
		
		return lista;
		
	}

}








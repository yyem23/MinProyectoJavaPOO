package POOI;

import java.util.Scanner;

public class MAIN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner sc = new Scanner(System.in);
		
		Empresa empresa = new Empresa();
		
		
		
		int opcion;
		
		do {
		     System.out.println("\n===== PANEL ADMINISTRADOR =====");
	            System.out.println("1. Agregar Empleado");
	            System.out.println("2. Agregar Gerente");
	            System.out.println("3. Mostrar empleados");
	            System.out.println("4. Buscar empleado");
	            System.out.println("5. Eliminar empleado");
	            System.out.println("6. Estadísticas");
	            System.out.println("7. Salir");
	            
	            opcion = sc.nextInt();
	            sc.nextLine();
	            
	            
	            switch(opcion) {
	            
	            case 1:
	            	System.out.println("Nombre:");
	            	String n1 = sc.nextLine();
	            	
	            	System.out.println("Salario mensual:");
	            	double s1 = sc.nextDouble();
	            	
	            	empresa.agregarEmpleado(new Empleado(n1, s1));;
	            	  break;
	            	  
	            	  
	            case 2:
	            	
	               	System.out.println("Nombre:");
	            	String n2 = sc.nextLine();
	            	
	            	System.out.println("Salario mensual:");
	            	double s2 = sc.nextDouble();
	            	
	            	System.out.println("Bono anual:");
	            	double b = sc.nextDouble();
	            	
	            	empresa.agregarEmpleado(new Gerente(
	            			n2, s2, b));
	            	 System.out.println("Gerente agregado ✅");
	                    break;
	                    
	            case 3:
	            	empresa.mostrarEmpleados();
	            	break;
	            	
	            case 4:
	            	System.out.println("Nombre a buscar: ");
	            	empresa.buscarPorNombre(sc.nextLine());
	            	break;
	            	
	            case 5:
	            	System.out.println("ID A eliminar");
	            	empresa.eliminarEmpleado(sc.nextInt());
	            	break;
	            	
	            case 6:
	            	empresa.estadisticas();
	            	break;
	            		
	            }
			
			
		}while( opcion !=7);
		sc.close();
		
	

	}

}

package POOI;

public class Empleado {
	
	private static int contador = 1;
	
	protected int id;
	protected String nombre;
	protected double salario;
	
	
	public Empleado(String nombre, double salario) {
		this.id = contador++;
		this.nombre=nombre;
		this.salario=salario;
	}
	
	
	
	public int getId() {
		return id;
	}
	
	
	public String getNombre() {
		return nombre;
	}
	
	
	
	public double calcularSalarioAnual() {
		return salario * 12;
	}
	
	public void mostrarInfo() {
		System.out.println("ID: " + id);
        System.out.println("Empleado: " + nombre);
        System.out.println("Salario mensual: $" + salario);
		
	}
	



}





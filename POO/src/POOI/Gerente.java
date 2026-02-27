package POOI;

public class Gerente  extends Empleado{
	
	private double bono;
	
	
	public Gerente(String nombre, double salario, double bono) {
		super(nombre, salario);
		this.bono=bono;
	}
	
	
	@Override
	public double calcularSalarioAnual() {
		return (salario * 12) + bono;
	}
	
	
	
	
	@Override
	public void mostrarInfo() {
		
		System.out.println("Gerente :" + nombre);
		System.out.println("Salario mensual: $" + salario);
		System.out.println("Bono anual: $" + bono);
		System.out.println("Salario total anual: $" + calcularSalarioAnual());
		
		
	}
	


}

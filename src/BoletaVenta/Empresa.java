package BoletaVenta;

public class Empresa {
	
	public static final String RUC = "00000000000";
	private String nombre;
	private String direccion;
	
	public Empresa() {
	}

	public Empresa(String nombre, String direccion) {
		super();
		this.nombre = nombre;
		this.direccion = direccion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

}

package BoletaVenta;

import java.util.ArrayList;
import java.util.List;

public class BoletaVenta {
	
	private Empresa empresa;
	private Cliente cliente;
	private List<ItemBoleta> items;
	private String fecha;
	
	public BoletaVenta() {
	}

	public BoletaVenta(Empresa empresa, Cliente cliente, String fecha) {
		super();
		this.empresa = empresa;
		this.cliente = cliente;
		this.items = new ArrayList<>();
		this.fecha = fecha;
		
	}
	
	public void agregarItems(ItemBoleta item) {
		items.add(item);
	}
	
	public double calcularTotal() {
		double total = 0;
		for (ItemBoleta d : items) {
			total+=d.getSubtotal();
		}
		return total;
	}
	
	public void imprimirBoleta() {
		System.out.println("============= BOLETA =============");
		System.out.println("Empresa: " +empresa.getNombre() + "\nRUC: " +Empresa.RUC);
		System.out.println("Cliente: " +cliente.getNombre() + " |DNI: " +cliente.getDni());
		System.out.println("Fecha: " +fecha);
		System.out.println("----------------------------------");
		for (ItemBoleta d : items) {
			System.out.println(d.getCantidad() + "x " +d.getProducto().getNombre() + " - S/ " +d.getSubtotal());
		}
		System.out.println("----------------------------------");
		System.out.println("TOTAL: S/ " + calcularTotal());
		System.out.println("==================================");
	}
	
	

}

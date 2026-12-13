package BoletaVenta;

public class Main {
	
	public static void main(String[] args) {
		
		Empresa empresa = new Empresa("SNACK RESTAURANT TESITA", "AV.PARRA 301D");
		Cliente cliente = new Cliente("Juan Perez", "12345678", "VALLECITO");
		
		Producto prod1 = new Producto("MENU PARA LLEVAR", 11.50 );
		
		BoletaVenta boleta = new BoletaVenta(empresa, cliente, "30/08/25");
		boleta.agregarItems(new ItemBoleta(prod1, 1));
		
		boleta.imprimirBoleta();
	}
	
}		

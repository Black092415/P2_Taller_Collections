import java.util.ArrayList;
import java.util.List;

public class CarritoCompras {
  private List<String> carrito = new ArrayList<>();

  public void agregarProducto(String producto) {
    carrito.add(producto);
    System.out.println("Producto agregado: " + producto);
  }

  public void eliminarProducto(String producto) {
    if (carrito.remove(producto)) {
      System.out.println("Producto eliminado: " + producto);
    } else {
      System.out.println("Producto no encontrado: " + producto);
    }
  }

  public void mostrarCarrito() {
    if (carrito.isEmpty()) {
      System.out.println("El carrito está vacío.");
    } else {
      System.out.println("Contenido del carrito:");
      for (String p : carrito) {
        System.out.println("  - " + p);
      }
    }
  }

  public static void main(String[] args) {
    CarritoCompras carrito = new CarritoCompras();
    carrito.agregarProducto("Tenis Nike");
    carrito.agregarProducto("Botas Adidas");
    carrito.agregarProducto("Sandalias Reef");
    carrito.mostrarCarrito();
    carrito.eliminarProducto("Botas Adidas");
    carrito.mostrarCarrito();
  }
}
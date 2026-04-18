import java.util.HashSet;
import java.util.Set;

public class FarmaciaHospital {
    private Set<String> medicamentos = new HashSet<>();

    public void agregarMedicamento(String medicamento) {
        if (medicamentos.add(medicamento)) {
            System.out.println("Medicamento registrado: " + medicamento);
        } else {
            System.out.println("El medicamento ya existe: " + medicamento);
        }
    }

    public void mostrarMedicamentos() {
        if (medicamentos.isEmpty()) {
            System.out.println("No hay medicamentos registrados.");
        } else {
            System.out.println("Medicamentos disponibles:");
            for (String m : medicamentos) {
                System.out.println("  - " + m);
            }
        }
    }

    public void verificarStock(String medicamento) {
        if (medicamentos.contains(medicamento)) {
            System.out.println(medicamento + " está en stock.");
        } else {
            System.out.println(medicamento + " NO está en stock.");
        }
    }

    public void eliminarMedicamento(String medicamento) {
        if (medicamentos.remove(medicamento)) {
            System.out.println("Medicamento agotado y eliminado: " + medicamento);
        } else {
            System.out.println("Medicamento no encontrado: " + medicamento);
        }
    }

    public static void main(String[] args) {
        FarmaciaHospital farmacia = new FarmaciaHospital();
        farmacia.agregarMedicamento("Ibuprofeno");
        farmacia.agregarMedicamento("Paracetamol");
        farmacia.agregarMedicamento("Amoxicilina");
        farmacia.agregarMedicamento("Ibuprofeno"); // duplicado
        farmacia.mostrarMedicamentos();
        farmacia.verificarStock("Paracetamol");
        farmacia.verificarStock("Aspirina");
        farmacia.eliminarMedicamento("Amoxicilina");
        farmacia.mostrarMedicamentos();
    }
}
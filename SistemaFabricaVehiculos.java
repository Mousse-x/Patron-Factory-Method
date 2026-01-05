/**
 * Sistema de Fabricación de Vehículos
 * Implementación del Patrón Factory Method
 * 
 * Arquitectura de Software - Unidad III
 * Patrones Arquitectónicos
 * 
 * @author Tu Nombre
 * @date Enero 2026
 */

// ============================================
// PRODUCTO (Interfaz base)
// ============================================
/**
 * Interfaz que define el contrato para todos los vehículos
 */
interface Vehiculo {
    void ensamblar();
    void pintar();
    void probar();
    String obtenerDescripcion();
}

// ============================================
// PRODUCTOS CONCRETOS - Fábrica Europea
// ============================================

/**
 * Producto Concreto: Auto Sedan con especificaciones europeas
 */
class AutoSedan implements Vehiculo {
    private String nombre = "Auto Sedan Europeo";
    
    @Override
    public void ensamblar() {
        System.out.println("Ensamblando " + nombre + " con especificaciones europeas");
    }
    
    @Override
    public void pintar() {
        System.out.println("Pintando " + nombre + " con pintura metálica premium");
    }
    
    @Override
    public void probar() {
        System.out.println("Probando " + nombre + " en pista europea");
    }
    
    @Override
    public String obtenerDescripcion() {
        return nombre + " - Motor 2.0L, transmisión automática";
    }
}

/**
 * Producto Concreto: Camioneta SUV con especificaciones europeas
 */
class CamionetaSUV implements Vehiculo {
    private String nombre = "Camioneta SUV Europea";
    
    @Override
    public void ensamblar() {
        System.out.println("Ensamblando " + nombre + " con tecnología alemana");
    }
    
    @Override
    public void pintar() {
        System.out.println("Pintando " + nombre + " con acabado mate");
    }
    
    @Override
    public void probar() {
        System.out.println("Probando " + nombre + " en terreno montañoso");
    }
    
    @Override
    public String obtenerDescripcion() {
        return nombre + " - Motor 3.0L turbo, tracción 4x4";
    }
}

// ============================================
// PRODUCTOS CONCRETOS - Fábrica Americana
// ============================================

/**
 * Producto Concreto: Auto Sedan con especificaciones americanas
 */
class AutoSedanAmericano implements Vehiculo {
    private String nombre = "Auto Sedan Americano";
    
    @Override
    public void ensamblar() {
        System.out.println("Ensamblando " + nombre + " con especificaciones americanas");
    }
    
    @Override
    public void pintar() {
        System.out.println("Pintando " + nombre + " con colores vibrantes");
    }
    
    @Override
    public void probar() {
        System.out.println("Probando " + nombre + " en autopista americana");
    }
    
    @Override
    public String obtenerDescripcion() {
        return nombre + " - Motor V6 3.5L, gran espacio interior";
    }
}

/**
 * Producto Concreto: Camioneta SUV con especificaciones americanas
 */
class CamionetaSUVAmericana implements Vehiculo {
    private String nombre = "Camioneta SUV Americana";
    
    @Override
    public void ensamblar() {
        System.out.println("Ensamblando " + nombre + " con estructura robusta");
    }
    
    @Override
    public void pintar() {
        System.out.println("Pintando " + nombre + " con pintura resistente");
    }
    
    @Override
    public void probar() {
        System.out.println("Probando " + nombre + " en terreno off-road extremo");
    }
    
    @Override
    public String obtenerDescripcion() {
        return nombre + " - Motor V8 5.0L, capacidad de remolque alta";
    }
}

// ============================================
// CREADOR (Clase abstracta)
// ============================================

/**
 * Clase Creadora Abstracta
 * Define el Factory Method que será implementado por las subclases
 */
abstract class FabricaVehiculos {
    
    /**
     * Factory Method - Debe ser implementado por las subclases
     * @param tipo Tipo de vehículo a crear ("sedan" o "suv")
     * @return Instancia de Vehiculo
     */
    protected abstract Vehiculo crearVehiculo(String tipo);
    
    /**
     * Método plantilla que usa el Factory Method
     * Define el proceso estándar de fabricación
     * @param tipo Tipo de vehículo a ordenar
     * @return Vehículo fabricado
     */
    public Vehiculo ordenarVehiculo(String tipo) {
        Vehiculo vehiculo;
        
        // Llamada al Factory Method (implementado por subclases)
        vehiculo = crearVehiculo(tipo);
        
        // Proceso estándar de fabricación para todos los vehículos
        System.out.println("\n--- Fabricando: " + vehiculo.obtenerDescripcion() + " ---");
        vehiculo.ensamblar();
        vehiculo.pintar();
        vehiculo.probar();
        System.out.println("¡Vehículo listo para entrega!\n");
        
        return vehiculo;
    }
}

// ============================================
// CREADORES CONCRETOS
// ============================================

/**
 * Creador Concreto: Fábrica que crea vehículos europeos
 */
class FabricaEuropea extends FabricaVehiculos {
    
    /**
     * Implementación del Factory Method para vehículos europeos
     * @param tipo Tipo de vehículo ("sedan" o "suv")
     * @return Vehículo europeo específico
     */
    @Override
    protected Vehiculo crearVehiculo(String tipo) {
        Vehiculo vehiculo = null;
        
        if (tipo.equals("sedan")) {
            vehiculo = new AutoSedan();
        } else if (tipo.equals("suv")) {
            vehiculo = new CamionetaSUV();
        }
        
        return vehiculo;
    }
}

/**
 * Creador Concreto: Fábrica que crea vehículos americanos
 */
class FabricaAmericana extends FabricaVehiculos {
    
    /**
     * Implementación del Factory Method para vehículos americanos
     * @param tipo Tipo de vehículo ("sedan" o "suv")
     * @return Vehículo americano específico
     */
    @Override
    protected Vehiculo crearVehiculo(String tipo) {
        Vehiculo vehiculo = null;
        
        if (tipo.equals("sedan")) {
            vehiculo = new AutoSedanAmericano();
        } else if (tipo.equals("suv")) {
            vehiculo = new CamionetaSUVAmericana();
        }
        
        return vehiculo;
    }
}

// ============================================
// CLASE PRINCIPAL - DEMOSTRACIÓN
// ============================================

/**
 * Clase principal que demuestra el uso del patrón Factory Method
 */
public class SistemaFabricaVehiculos {
    
    public static void main(String[] args) {
        
        // ====================================
        // Crear instancias de fábricas concretas
        // ====================================
        FabricaVehiculos fabricaEuropea = new FabricaEuropea();
        FabricaVehiculos fabricaAmericana = new FabricaAmericana();
        
        // ====================================
        // Encabezado del sistema
        // ====================================
        System.out.println("========================================");
        System.out.println("SISTEMA DE FABRICACIÓN DE VEHÍCULOS");
        System.out.println("Patrón: Factory Method");
        System.out.println("========================================");
        
        // ====================================
        // PEDIDOS FÁBRICA EUROPEA
        // ====================================
        System.out.println("\n>>> PEDIDOS FÁBRICA EUROPEA <<<");
        
        // Ordenar Auto Sedan Europeo
        Vehiculo vehiculo1 = fabricaEuropea.ordenarVehiculo("sedan");
        System.out.println("Cliente recibió: " + vehiculo1.obtenerDescripcion());
        
        // Ordenar Camioneta SUV Europea
        Vehiculo vehiculo2 = fabricaEuropea.ordenarVehiculo("suv");
        System.out.println("Cliente recibió: " + vehiculo2.obtenerDescripcion());
        
        // ====================================
        // PEDIDOS FÁBRICA AMERICANA
        // ====================================
        System.out.println("\n>>> PEDIDOS FÁBRICA AMERICANA <<<");
        
        // Ordenar Auto Sedan Americano
        Vehiculo vehiculo3 = fabricaAmericana.ordenarVehiculo("sedan");
        System.out.println("Cliente recibió: " + vehiculo3.obtenerDescripcion());
        
        // Ordenar Camioneta SUV Americana
        Vehiculo vehiculo4 = fabricaAmericana.ordenarVehiculo("suv");
        System.out.println("Cliente recibió: " + vehiculo4.obtenerDescripcion());
        
        // ====================================
        // Resumen final
        // ====================================
        System.out.println("\n========================================");
        System.out.println("RESUMEN DE PRODUCCIÓN");
        System.out.println("========================================");
        System.out.println("Total vehículos fabricados: 4");
        System.out.println("- Fábrica Europea: 2 vehículos");
        System.out.println("- Fábrica Americana: 2 vehículos");
        System.out.println("========================================");
        System.out.println("Patrón Factory Method implementado exitosamente");
        System.out.println("========================================");
    }
}
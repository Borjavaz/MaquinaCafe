/**
 * Programa principal para probar la máquina.
 */
fun main() {
    val maquina = MaquinaCafePremium()

    println("--- Encendiendo la máquina ---")
    maquina.mostrarEstado()
    maquina.encender()
    maquina.mostrarEstado()

    println("\n--- Insertando crédito (€2.50) ---")
    maquina.insertarCredito(2.50)
    maquina.mostrarEstado()

    println("\n--- Seleccionando café (€2.50) ---")
    maquina.seleccionarProducto(2.50)
    maquina.mostrarEstado()

    println("\n--- Sirviendo café con leche ---")
    maquina.servirCafeConLeche()
    maquina.mostrarEstado()

    println("\n--- Apagando la máquina ---")
    maquina.apagar()
    maquina.mostrarEstado()

    println("\n--- Reiniciando la máquina ---")
    maquina.reset()
    maquina.mostrarEstado()
}
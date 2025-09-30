/**
 * Programa principal para probar la máquina.
 */
fun main() {
    val maquina = MaquinaCafe()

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

    println("\n--- Apagando la máquina ---")
    maquina.apagar()
    maquina.mostrarEstado()

}
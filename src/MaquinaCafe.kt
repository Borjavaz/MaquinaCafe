/**
 * Máquina de café principal.
 */
open class MaquinaCafe {
    protected var estadoActual: EstadoMaquinaCafe = EstadoMaquinaCafe.Apagada
    protected var creditoActual: Double = 0.0

    //Muestra el estado y el crédito actual.
    fun mostrarEstado() {
        println("Estado actual: $estadoActual")
        println("Crédito actual: €${"%.2f".format(creditoActual)}")
    }

    //Enciende la máquina si estaba apagada.
    fun encender() {
        when (estadoActual) {
            is EstadoMaquinaCafe.Apagada -> {
                println("Máquina encendida.")
                estadoActual = EstadoMaquinaCafe.SeleccionandoProducto
            }
            else -> println("La máquina ya está encendida.")
        }
    }

    //Inserta crédito en la máquina.
    fun insertarCredito(cantidad: Double) {
        creditoActual += cantidad
        println("Crédito insertado: €${"%.2f".format(cantidad)}")

        if (estadoActual is EstadoMaquinaCafe.CreditoInsuficiente) {
            estadoActual = EstadoMaquinaCafe.SeleccionandoProducto
        }
    }

    // Selecciona un producto y gestiona el flujo de preparación del café.
    fun seleccionarProducto(valorProducto: Double) {
        if (estadoActual !is EstadoMaquinaCafe.SeleccionandoProducto) {
            println("Error: Debes estar en estado 'SeleccionandoProducto'. Estado actual: $estadoActual")
            return
        }

        println("Producto seleccionado: €${"%.2f".format(valorProducto)}")

        if (creditoActual >= valorProducto) {
            creditoActual -= valorProducto
            println("Crédito suficiente. Preparando café...")
            estadoActual = EstadoMaquinaCafe.PreparandoCafe
            prepararCafe()
        } else {
            println("Crédito insuficiente. Faltan €${"%.2f".format(valorProducto - creditoActual)}")
            estadoActual = EstadoMaquinaCafe.CreditoInsuficiente
        }
    }

    //Prepara el café y pasa al estado de servir.
    protected open fun prepararCafe() {
        println("Preparando café...")
        Thread.sleep(2000)
        estadoActual = EstadoMaquinaCafe.SirviendoCafe
        servirCafe()
    }

    // Sirve el café y vuelve a seleccionar producto.
    protected open fun servirCafe() {
        println("Sirviendo café... ¡Disfruta!")
        estadoActual = EstadoMaquinaCafe.SeleccionandoProducto
    }

    // Apaga la máquina y resetea crédito.
    fun apagar() {
        println("Apagando la máquina.")
        estadoActual = EstadoMaquinaCafe.Apagada
        creditoActual = 0.0
    }

    // Reinicia la máquina al estado inicial.
    fun reset() {
        println("Reiniciando máquina...")
        estadoActual = EstadoMaquinaCafe.Apagada
        creditoActual = 0.0
    }
}
class MaquinaCafePremium : MaquinaCafe() {
    // Sirve café con leche.
    fun servirCafeConLeche() {
        if (estadoActual is EstadoMaquinaCafe.SeleccionandoProducto) {
            println("Preparando café con leche...")
            estadoActual = EstadoMaquinaCafe.PreparandoCafe
            Thread.sleep(2000)
            println("Sirviendo café con leche... ¡Disfruta!")
            estadoActual = EstadoMaquinaCafe.SeleccionandoProducto
        } else {
            println("No se puede preparar café con leche en el estado actual: $estadoActual")
        }
    }
}
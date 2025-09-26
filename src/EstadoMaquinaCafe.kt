/**
 * Estados posibles de la máquina de café.
 */
sealed class EstadoMaquinaCafe {
    object Apagada : EstadoMaquinaCafe()
    object SeleccionandoProducto : EstadoMaquinaCafe()
    data class Pagando(val valorProducto: Double) : EstadoMaquinaCafe()
    object PreparandoCafe : EstadoMaquinaCafe()
    object SirviendoCafe : EstadoMaquinaCafe()
    object CreditoInsuficiente : EstadoMaquinaCafe()
    data class Mantenimiento(val motivo: String) : EstadoMaquinaCafe() // Nuevo estado con datos
}
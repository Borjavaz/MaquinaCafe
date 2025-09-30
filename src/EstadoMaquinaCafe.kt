/**
 * Estados posibles de la máquina de café.
 */
sealed class EstadoMaquinaCafe {
    object Apagada : EstadoMaquinaCafe()
    object SeleccionandoProducto : EstadoMaquinaCafe()
    object Pagando : EstadoMaquinaCafe()
    object PreparandoCafe : EstadoMaquinaCafe()
    object SirviendoCafe : EstadoMaquinaCafe()
    object CreditoInsuficiente : EstadoMaquinaCafe()
}
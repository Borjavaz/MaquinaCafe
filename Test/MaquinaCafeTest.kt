import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.*

class MaquinaCafeTest {

    private lateinit var maquina: MaquinaCafe

    @BeforeEach
    fun setUp() {
        maquina = MaquinaCafe()
    }

    @Test
    fun `Al encender la maquina pasa de Apagada a SeleccionandoProducto`() {
        val estadoField = maquina::class.java.getDeclaredField("estadoActual").apply { isAccessible = true }
        assertTrue(estadoField.get(maquina) is EstadoMaquinaCafe.Apagada)

        maquina.encender()
        assertTrue(estadoField.get(maquina) is EstadoMaquinaCafe.SeleccionandoProducto)
    }

    @Test
    fun `Insertar credito aumenta el saldo`() {
        maquina.encender()
        maquina.insertarCredito(3.0)

        val creditoField = maquina::class.java.getDeclaredField("creditoActual").apply { isAccessible = true }
        assertEquals(3.0, creditoField.get(maquina))
    }

    @Test
    fun `Seleccionar producto con credito suficiente descuenta saldo y prepara cafe`() {
        maquina.encender()
        maquina.insertarCredito(3.0)
        maquina.seleccionarProducto(2.5)

        val creditoField = maquina::class.java.getDeclaredField("creditoActual").apply { isAccessible = true }
        val estadoField = maquina::class.java.getDeclaredField("estadoActual").apply { isAccessible = true }

        assertEquals(0.5, creditoField.get(maquina))
        assertTrue(
            estadoField.get(maquina) is EstadoMaquinaCafe.SirviendoCafe ||
                    estadoField.get(maquina) is EstadoMaquinaCafe.PreparandoCafe
        )
    }

    @Test
    fun `Seleccionar producto con credito insuficiente cambia a estado CreditoInsuficiente`() {
        maquina.encender()
        maquina.insertarCredito(1.0)
        maquina.seleccionarProducto(2.5)

        val estadoField = maquina::class.java.getDeclaredField("estadoActual").apply { isAccessible = true }
        assertTrue(estadoField.get(maquina) is EstadoMaquinaCafe.CreditoInsuficiente)
    }

    @Test
    fun `Al apagar la maquina resetea el credito y estado`() {
        maquina.encender()
        maquina.insertarCredito(5.0)
        maquina.apagar()

        val creditoField = maquina::class.java.getDeclaredField("creditoActual").apply { isAccessible = true }
        val estadoField = maquina::class.java.getDeclaredField("estadoActual").apply { isAccessible = true }

        assertEquals(0.0, creditoField.get(maquina))
        assertTrue(estadoField.get(maquina) is EstadoMaquinaCafe.Apagada)
    }
}

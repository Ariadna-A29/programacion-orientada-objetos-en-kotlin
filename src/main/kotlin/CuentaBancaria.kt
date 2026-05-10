class CuentaBancaria(
    val titular: String,
    var saldo: Double
) {
    fun depositar(monto: Double){
        if (monto > 0){
            saldo += monto
        }
    }

    fun retirar(monto: Double): Boolean{
        if (monto <= 0) return false

        return if (monto <= saldo){
            saldo -= monto
            true
        } else {
            false
        }
    }
}
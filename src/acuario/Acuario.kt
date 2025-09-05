package acuario

import kotlin.math.PI

// Clase base abierta
open class Acuario(
    open var largo: Int = 100,
    open var ancho: Int = 20,
    open var alto: Int = 40
) {
    open var volumen: Int
        get() = ancho * alto * largo / 1000  // cm³ -> litros
        set(valor) {
            alto = (valor * 1000) / (ancho * largo)
        }

    open val forma: String = "rectángulo"

    open var agua: Double = 0.0
        get() = volumen * 0.9

    constructor(numeroDePeces: Int) : this() {
        val tanque = numeroDePeces * 2000 * 1.1
        alto = (tanque / (largo * ancho)).toInt()
    }

    open fun imprimirTamano() {
        println(forma)
        println("Ancho: $ancho cm " +
                "Largo: $largo cm " +
                "Alto: $alto cm")
        println("Volumen: $volumen l Agua: $agua l (${agua / volumen * 100.0}% lleno)")
    }
}

// 🚀 Subclase TanqueTorre (cilíndrico)
class TanqueTorre(
    override var alto: Int,
    var diametro: Int
) : Acuario(alto = alto, ancho = diametro, largo = diametro) {

    // Fórmula del volumen de cilindro: π * r² * h
    override var volumen: Int
        get() = (ancho / 2.0 * largo / 2.0 * alto / 1000.0 * PI).toInt()
        set(valor) {
            alto = ((valor * 1000.0 / PI) / (ancho / 2.0 * largo / 2.0)).toInt()
        }

    override var agua: Double = volumen * 0.8
    override val forma = "cilindro"

    override fun imprimirTamano() {
        println(forma)
        println("Diámetro: $diametro cm " +
                "Alto: $alto cm")
        println("Volumen: $volumen l Agua: $agua l (${agua / volumen * 100.0}% lleno)")
    }
}


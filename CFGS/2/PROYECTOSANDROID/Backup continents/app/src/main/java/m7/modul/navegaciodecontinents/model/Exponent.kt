package model

class Exponent(val base: Double, val exponent: Int, val unitats: String) {
    override fun toString(): String {
        return "${String.format("%.2f", base)}x10^{$exponent} $unitats"
    }


}


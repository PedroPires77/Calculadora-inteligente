fun main() {

    print("Digite a operação:")
    val partes = readLine()!!.trim().split(" ")

    if (partes.size == 3 && "+-*/".contains(partes[1])) {

        val n1 = partes[0].toDouble()
        val n2 = partes[2].toDouble()

        val resultado = when (partes[1]) {
            "+" -> n1 + n2
            "-" -> n1 - n2
            "*" -> n1 * n2
            "/" -> n1 / n2
            else -> 0.0
        }
        println("Resultado: $resultado")

    }
}

//

fun main() {

    print("Digite a operação: ")
    var e = readLine()!!.trim()

    if (e.contains("(")) {
        val p = e.substringAfter("(").substringBefore(")").split(" ")
        val r = when (p[1]) {
            "+" -> p[0].toDouble() + p[2].toDouble()
            "-" -> p[0].toDouble() - p[2].toDouble()
            "*" -> p[0].toDouble() * p[2].toDouble()
            "/" -> p[0].toDouble() / p[2].toDouble()
            else -> 0.0
        }
        e = e.replaceRange(e.indexOf("("), e.indexOf(")") + 1, r.toString())
    }

    val p = e.split(" ")
    var r = p[0].toDouble()

    for (i in 1 until p.size step 2)
        r = when (p[i]) {
            "+" -> r + p[i + 1].toDouble()
            "-" -> r - p[i + 1].toDouble()
            "*" -> r * p[i + 1].toDouble()
            "/" -> r / p[i + 1].toDouble()
            else -> r
        }

    println("Resultado: $r")
}
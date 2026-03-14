import java.lang.Thread.sleep
import kotlin.random.Random

fun main() {

    val filaCarros: ArrayDeque<String> = ArrayDeque()
    var semaforoAberto = false
    var contador = 1

    val semaforo = Thread {

        while (true) {

            println("\n Semáforo FECHADO")
            semaforoAberto = false
            sleep(10000)

            println("\n Semáforo ABERTO")
            semaforoAberto = true
            sleep(5000)
        }
    }

    semaforo.start()

    val chegadaCarros = Thread {

        while (true) {

            val carro = "Carro $contador"
            filaCarros.addLast(carro)
            println("$carro chegou e entrou na fila")

            contador++
            Thread.sleep(Random.nextInt(1000,3000).toLong())
        }
    }

    chegadaCarros.start()

    while (true) {

        if (semaforoAberto && filaCarros.isNotEmpty()) {
            val carro = filaCarros.removeFirst()
            println("$carro passou pelo semáforo")
        }
        sleep(1000)
    }
}
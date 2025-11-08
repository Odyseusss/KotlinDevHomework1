package homework1

import kotlin.concurrent.thread

fun main() {
    val resourceA = Any()
    val resourceB = Any()

    val consumerA = Consumer("A")
    val consumerB = Consumer("B")

    val t1 = thread { consumerA.lockBoth(resourceA, resourceB) }
    val t2 = thread { consumerB.lockBoth(resourceA, resourceB) }

    t1.join()
    t2.join()

    println("main successfully finished")
}

class Consumer(private val name: String) {
    fun lockBoth(first: Any, second: Any) {
        synchronized(first) {
            println("$name locked first, sleep and wait for second")
            Thread.sleep(1000)
            synchronized(second) {
                println("$name locked second")
            }
        }
    }
}
package vetrov.lesson14

class Industrial(
    name: String,
    speed: Int,
    val numberOfMiner: Int
) : Spaceship(name, speed, unmanned = true) {

    fun launchScanningDrones() {
        println("$name: сканирующие дроны запущены")
    }

    override fun runSystemDiagnostic() {
        super.runSystemDiagnostic()
        println("$name: запущена диагностика дронов ")
    }
}
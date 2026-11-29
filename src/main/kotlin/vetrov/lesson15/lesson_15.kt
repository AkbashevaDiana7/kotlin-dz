package vetrov.lesson15

fun main() {

    val upsilonShuttle = Upsilon(50)

    upsilonShuttle.runDiagnostic()
    upsilonShuttle.prepareForLanding()
    upsilonShuttle.prepareForTakeOf()
    upsilonShuttle.startShooting()
    upsilonShuttle.startEngine()
    upsilonShuttle.reloadGuns()
}
import java.net.ServerSocket
import java.net.Socket
import java.nio.Buffer
import kotlin.system.exitProcess

object Sockets {
    var s: ServerSocket? = null
    var connectionSocket: Socket? = null
    val buffer = ByteArray(8192)

    fun create_server() {
        val serverPort = 12000
        s = ServerSocket(serverPort)

        }


    fun wait_client() {
        connectionSocket = s?.accept()

    }

    fun connect_server(serverAddr: String) {
        val serverPort = 12000
        connectionSocket = Socket(serverAddr, serverPort)
    }

    fun send_msg(msg: String) {
        val message = msg.toByteArray()
        connectionSocket?.getOutputStream()?.write(message)

    }

    fun recv_msg(): String {
        val numberOfBytes = connectionSocket?.getInputStream()?.read(buffer) ?: 0
        val modifiedMessage = String(buffer.sliceArray(0..numberOfBytes - 1))
        return modifiedMessage
    }

    fun send_ready() {
        send_msg("ready")
    }

    fun wait_ready() {
       val isReady = recv_msg()
        if (isReady != "ready") {
            exitProcess(1)
        }

    }

    fun send_shot(x: Int, y: Int) {

        send_msg("shot $x $y")
    }

    fun wait_shot(): Pair<Int, Int> {
        var shot: String
        do {
            shot = recv_msg()
        } while (!shot.startsWith("shot"))
        val shotXY = shot.split(" ")
        val x =shotXY[1].toInt()
        val y =shotXY[2].toInt()
        return Pair(x, y)

    }

    fun send_gameover(status: Boolean) {

        send_msg("gameover ${if (status) "win" else "lose"}")
    }

    fun wait_gameover(): Boolean {

        val gameover = recv_msg()
        return gameover == "gameover win"
    }

    fun send_result(res: Char) {

        send_msg("$res")
    }

    fun wait_result(): Char {

        val result = recv_msg()
        return result[0]
    }
}

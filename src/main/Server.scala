package mcp

import mcp.models.JsonRpcRequest
import upickle.*
import mcp.models.JsonRpcError
import mcp.models.JsonRpcResponse

object Server {
    def main(args: Array[String]): Unit = {
        var stream_open = true
        while stream_open do
            val input = scala.io.StdIn.readLine()
            if input == null then
                stream_open = false
            else
                routeRequest(input)
    }

    // Take the received json, parse it, and direct it to the right handler?
    def routeRequest(input: String): Unit = {
        try {
            val request = upickle.default.read[JsonRpcRequest](input)
            pprint.pprintln("Valid JSON received, now route it.")
        } catch {
            case e: Exception =>
                // Exception type is irrelevant, just send back a JSON RPC error.
                pprint.err.log(s"Invalid JSON-RPC request received.")
                
                val errorResponse = JsonRpcResponse(
                    result = None,
                    error = Some(JsonRpcError(
                        code = JsonRpcError.InvalidRequestCode,
                        message = "Invalid Request - Check your JSON payload for errors."
                    )),
                    id = 999
                )
                pprint.pprintln(upickle.default.write(errorResponse))
        }
    }


}
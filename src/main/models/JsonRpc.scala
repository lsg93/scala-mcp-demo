package mcp.models

import upickle.default.{ReadWriter, macroRW}

case class JsonRpcRequest(
    jsonrpc: String = "2.0",
    method : String,
    params: Option[String],
    id : Int
)

object JsonRpcRequest {
    implicit val rw: ReadWriter[JsonRpcRequest] = macroRW[JsonRpcRequest]
}

case class JsonRpcResponse(
    jsonrpc: String = "2.0",
    result : Option[String] = None,
    error: Option[JsonRpcError] = None,
    id : Int
)

object JsonRpcResponse {
    implicit val rw: ReadWriter[JsonRpcResponse] = macroRW[JsonRpcResponse]
}

case class JsonRpcError(
    code: Int,
    message: String
)

object JsonRpcError {
    implicit val rw: ReadWriter[JsonRpcError] = macroRW[JsonRpcError]
    val InvalidRequestCode = -32600
}
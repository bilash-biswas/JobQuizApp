package com.example.quizappbd.data.remote

data class ApiResponse<T>(
    val status: Status,
    val data: T? = null,
    val message: String? = null
) {
    enum class Status { SUCCESS, ERROR, LOADING }

    companion object {
        fun <T> success(data: T): ApiResponse<T> = ApiResponse(Status.SUCCESS, data)
        fun <T> error(message: String) : ApiResponse<T> = ApiResponse(Status.ERROR, message=message)
        fun <T> loading(): ApiResponse<T> = ApiResponse(Status.LOADING)
    }
}
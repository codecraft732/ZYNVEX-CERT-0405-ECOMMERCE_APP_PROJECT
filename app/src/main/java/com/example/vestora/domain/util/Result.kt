package com.example.vestora.domain.util

// base class  in which we define 4 types of data
// sealed class just use these options restriction for users or developers so they wont go out from particular options
sealed class Result< out T> {

    // through result idle loading access thats why we extend result class
    data object Idle : Result<Nothing>()  // Idle – nothing happen
    data object Loading : Result<Nothing>() //   on going Operation (jaise API request ja rahi hai)


    //data hold response from firebase through the help of outkeyword it give the response where it need ike vm
    data class Success<T>(val data: T) : Result<T>() // Operation successfull we have got data


    data class Failure(
        val message: String? = null,
        val exception: Throwable? = null
    ) : Result<Nothing>() //  Operation failed, we have got error massege

}

inline fun <T> Result<T>.onSuccess(action: (T) -> Unit): Result<T> {
    if (this is Result.Success) action(data)
    return this
}

inline fun <T> Result<T>.onFailure(action: (Result.Failure) -> Unit): Result<T> {
    if (this is Result.Failure) action(this)
    return this
}

/*

data class Success<T>(val data: T) : Result<T>()

when sucessed or u got result —
T kisi bhi type ka ho sakta hai (String, User, List<Product>, etc.)


 */
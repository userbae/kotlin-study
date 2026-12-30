package exercise01

fun main() {
    print("회원 유형: ")
    val userType = readln()

    print("상품 가격: ")
    val price = readln().toInt()

    fun user(userType: String) : Int = when {
        userType == "normal" -> 0
        userType == "vip" -> 10
        userType == "employee" -> 20
        else -> -1
    }

    if (user(userType) >= 0) {
        print(price - user(userType)*0.01*price)
    }else {
        print("다시입력해주세요")
    }
}
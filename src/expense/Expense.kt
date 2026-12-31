package expense

class Expense(
    val name: String,
    val cost: Int,
    val category: String
)

fun calculateTotal(expenses: List<Expense>, type: String?): Int {
    var total = 0
    for (item in expenses) {
        if (item.category == type || type == null) total+=item.cost
    }
    return total
}

fun main () {
    println("=== 가계부 프로그램 ===")
    println("1. 지출 추가")
    println("2. 지출 목록")
    println("3. 전체 지출 금액")
    println("4. 카테고리별 지출 금액")
    println("5. 프로그램 종료")

    val expenses = mutableListOf<Expense>()

    do {
        print("메뉴선택: ")
        val menu = readln()
        when (menu){
            "1" -> {
                print("지출 이름: ")
                val name = readln()
                print("금액: ")
                val cost = readln().toIntOrNull()
                if (cost == null || cost <= 0){
                    println("잘못된 입력입니다.")
                }else {
                print("카테고리: ")
                val category = readln()
                expenses.add(Expense(name, cost, category))}
            }
            "2" -> {
                println("=== 지출 목록 ===")
                for (item in expenses.indices) {
                    println("${item + 1}. ${expenses[item].name} | ${expenses[item].cost} | ${expenses[item].category}")
                }
            }
            "3"-> {
                print("전체 지출: ")
                println(calculateTotal(expenses,null))

            }
            "4"-> {
                print("카테고리 입력:  ")
                val tag = readln()

                println(calculateTotal(expenses,tag))
            }
            "5"-> print("프로그램 종료")
            else -> println("잘못 입력되었습니다.")
        }
    }while (menu != "5")
}
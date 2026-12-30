package todo

class Task(
    val title: String,
    var completed: Boolean = false
) {
    fun status() = if (completed) "완료" else "미완료"
}

fun main() {
    println("=== 할 일 관리 ===")
    println("1. 할 일 추가")
    println("2. 할 일 목록")
    println("3. 할 일 완료")
    println("4. 프로그램 종료")

    val tasks = mutableListOf<Task>()

    do {
        print("메뉴선택: ")
        val menu = readln()
        when (menu) {
            "1" -> tasks.add(Task(readln()))
            "2" -> {
                println("=== 할 일 목록 ===")
                for (v in tasks.indices){
                    println("${v+1}. ${tasks[v].title}  ${tasks[v].status()}")}
            }
            "3" -> {
                print("완료할 할 일 번호")
                val clear = readln().toIntOrNull()
                if(clear == null){
                    println("잘못된 할 일 입니다.")
                }else {
                    val clearN = clear - 1
                    if (clearN in tasks.indices) {
                        tasks[clearN].completed = true
                        println("완료 처리되었습니다.")
                    } else {
                        println("존재하지 않는 할 일입니다.")
                    }
                }
            }
            "4" -> println("프로그램 종료")
            else -> println("잘못된 입력입니다.")
        }
    }while (menu != "4")
}
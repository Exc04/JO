import kotlinx.coroutines.*
import java.util.Scanner

// 1. Модель данных участника
data class Git(val login: String, val repoCount: Int)

fun main() = runBlocking {
    val scanner = Scanner(System.`in`)
    println("Введите имя пользователя/организации GitHub: ")
    val username = scanner.nextLine()
    println("Введите токен (или пароль) GitHub: ")
    val token = scanner.nextLine()
    val selectedOption = "БЛОКИРОВКА"
    println("\nВыбран вариант «SelectedOption»")
    if (selectedOption == "БЛОКИРОВКА") {
        println("[Система]: Нажата кнопка «Загрузить участников»")
        val results = loadDataBlocking()

        println("\n--- Результаты загрузки ---")
        results.forEach { user ->
            println("Участник: ${user.login} | Репозиториев: ${user.repoCount}")
        }
    }
}

suspend fun loadDataBlocking(): List<Git> {
    println("...Интересно связан с какуюсь, идет тяжелая обработка в основном потоке")
    Thread.sleep(3000)
    val Data = listOf(
        Git(login = "Mark2", repoCount = 13),
        Git(login = "Exc04", repoCount = 7),
        Git(login = "JojoS", repoCount = 3),
        Git(login = "Fantom04", repoCount = 5),
        Git(login = "Lancer", repoCount = 17)
    )
    return Data.sortedByDescending { it.repoCount }
}
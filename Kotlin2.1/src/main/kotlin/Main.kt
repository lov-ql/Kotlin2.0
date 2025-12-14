import java.io.File
import java.nio.charset.Charset

fun main(args: Array<String>) {

    val path = if (args.isNotEmpty()) {
        args[0]
    } else {
        print("Введите путь к файлу: ")
        readln().trim()
    }

    val inputFile = File(path)
    if (!inputFile.exists()) {
        println("Файл не найден: ${inputFile.absolutePath}")
        return
    }

    val content = inputFile.readText(Charset.forName("UTF-8"))
    println("Содержимое файла:")
    println(content)

    val outputFile = File("${inputFile.absolutePath}_win1251.txt")
    outputFile.writeText(content, Charset.forName("windows-1251"))
    println("Сохранено в: ${outputFile.absolutePath}")
}
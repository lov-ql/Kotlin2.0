import javax.xml.bind.JAXBContext
import java.io.File

fun main(args: Array<String>)
{
    val path = if (args.isNotEmpty())
    {
        args[0]
    }
    else
    {
        print("Введите путь к XML-файлу: ")
        readln().trim()
    }

    val xmlFile = File(path)
    if (!xmlFile.exists())
    {
        println("Файл не найден: ${xmlFile.absolutePath}")
        return
    }

    val context = JAXBContext.newInstance(Students::class.java)
    val unmarshaller = context.createUnmarshaller()
    val students = unmarshaller.unmarshal(xmlFile) as Students

    val hobbies = extractHobbies(xmlFile)

    for ((index, student) in students.students.withIndex())
    {
        if (index < hobbies.size)
        {
            student.hobby = hobbies[index]
        }
    }

    println("Результат JAXB unmarshalling + hobby:")
    println(students)
    students.students.forEach { println(it) }
}

fun extractHobbies(xmlFile: File): List<String>
{
    val text = xmlFile.readText()
    val regex = "<hobby>(.*?)</hobby>".toRegex()
    return regex.findAll(text)
        .map { it.groupValues[1].trim() }
        .toList()
}

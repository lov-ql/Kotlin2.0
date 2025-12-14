import javax.xml.bind.annotation.XmlAccessType
import javax.xml.bind.annotation.XmlAccessorType
import javax.xml.bind.annotation.XmlElement
import javax.xml.bind.annotation.XmlRootElement

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "students")
class Students
{

    @XmlElement(name = "student")
    var students: MutableList<Student> = mutableListOf()

    override fun toString(): String
    {
        return "Students(students=$students)"
    }
}

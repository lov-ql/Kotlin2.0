import javax.xml.bind.annotation.XmlAccessType
import javax.xml.bind.annotation.XmlAccessorType
import javax.xml.bind.annotation.XmlElement
import javax.xml.bind.annotation.XmlRootElement

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "student")
class Student
{

    @XmlElement(name = "firstName")
    var firstName: String? = null

    @XmlElement(name = "secondName")
    var secondName: String? = null

    @XmlElement(name = "age")
    var age: Int? = null

    @XmlElement(name = "hobby")
    var hobby: String? = null

    override fun toString(): String
    {
        return "Student(firstName=$firstName, secondName=$secondName, age=$age, hobby=$hobby)"
    }
}
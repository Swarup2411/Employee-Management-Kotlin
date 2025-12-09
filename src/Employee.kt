
open class Employee (private val id:Int, private var name:String, private var department:String){
    fun getName()=  name
    fun getId() :Int = id
    fun setName(newName:String){
        name = newName
    }
    fun getDeptName() = {department}
    fun setDept(newDept: String){
        department = newDept
    }

    open fun displayInfo(){
        println("ID: $id | Name: $name | Dept: $department")
    }
}
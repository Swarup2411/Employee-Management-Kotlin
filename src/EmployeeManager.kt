
import java.util.jar.Attributes

class EmployeeManager {
    val employeeList = mutableListOf<Employee>()

    fun addEmployee(emp: Employee){
        employeeList.add(emp)
        println("Employee Added Successfully")
    }

    fun updateEmployee(id:Int,newName: String,newDept: String){
        val emp = employeeList.find{it.getId() == id}
        if(emp != null){
            emp.setName(newName)
            emp.setDept(newDept)
            println("Employee Updated")
        }else{
            println("Employee not found")
        }
    }

    fun removeEmployee(id:Int){
        val emp = employeeList.find{it.getId() == id}
        if(emp != null){
            employeeList.remove(emp)
            println("Employee removed")
        }else{
            println("Employee not found")
        }
    }

    fun searchEmployee(id:Int){
        val emp = employeeList.find { it.getId() == id }
        emp?.displayInfo() ?: println("Employee not found")
    }

    fun displayAllEmp(){
        if(employeeList.isEmpty()){
            println("Employee not found")
        }else{
            employeeList.forEach { it.displayInfo() }
        }

    }
}

fun main(){
    val employeeManager = EmployeeManager()
    val emp1 = FullTimeEmployee(1223,"Swarup","IT",10000.0)
    val emp2 = PartTimeEmployee(2343,"Sachin","Science",155.6,155.5)

    println("Adding employee...")
    employeeManager.addEmployee(emp1)
    employeeManager.addEmployee(emp2)

    println("Searching Employee Id 2344")
    employeeManager.searchEmployee(2344)

    println("All Employee")
    employeeManager.displayAllEmp()

    println("Updating employee 1223")
    employeeManager.updateEmployee(1223,"Ganesh","Research")

    println("Removing employee 2343")
    employeeManager.removeEmployee(2343)

    println("All Employee after update/delete:")
    employeeManager.displayAllEmp()

//    val r1 = EmployeeRecord(emp1.getId(),emp1.getName(), emp1.getDeptName().toString(),emp1.calculateSalary())
//    db.insert(r1)

}

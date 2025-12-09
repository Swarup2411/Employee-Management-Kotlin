
class FullTimeEmployee(private val id:Int,private var name: String,private val dept:String,private var salary: Double)
    : Employee(id,name,dept), SalaryCalculator{

    override fun calculateSalary(): Double {
        return salary
    }


    override fun displayInfo(){
        super.displayInfo()
        println("Type:Full Time | Salary:${salary }₹")
    }

}


class PartTimeEmployee(
    private var id:Int,
    private var name: String,
    private var department:String,
    private var hoursWorked: Double,
    private var ratePerHour: Double
): Employee(id,name,department), SalaryCalculator{

    override fun calculateSalary(): Double {
        return hoursWorked * ratePerHour
    }

    override fun displayInfo() {
        super.displayInfo()
        println("Type:Part Time Employee | ${calculateSalary()}₹")
    }

}
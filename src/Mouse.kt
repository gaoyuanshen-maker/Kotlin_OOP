class Mouse(_name:String="Jerry"):Animal(_name)
{
    private var cheeseAmount :Int = 0
    override fun makeASound()
    {
        squeaks()
    }
    private fun squeaks()
    {
        println("$animalName said squeaks!")
    }
    fun StealCheese(amount: Int)
    {
        cheeseAmount += amount
    }
    fun EatCheese()
    {
        cheeseAmount -= 1
    }
}
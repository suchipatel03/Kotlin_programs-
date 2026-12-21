abstract class demo
{
    abstract fun a()

    fun d()
    {
        println("here")
    }
}
class demo1 : demo()
{
    override fun a() {
        println("this is ")
    }
}
fun main()
{
  val b = demo1()
    b.d()
    b.a()
}

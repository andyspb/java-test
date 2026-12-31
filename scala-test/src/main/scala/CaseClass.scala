

abstract class Vehicle

case class Car(brand: String) extends Vehicle

case class Bike(brand: String, price: Long) extends Vehicle


object CaseClass {
  def main(args: Array[String]): Unit = {
    val myCar = Car("BMW")
    println(myCar.toString())
  }
}

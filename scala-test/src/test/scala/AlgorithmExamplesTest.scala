import org.junit.Assert.assertEquals
import org.junit.Test

class AlgorithmExamplesTest {

  @Test
  def factorialReturnsExpectedValues(): Unit = {
    assertEquals(BigInt(1), Factorial.factorial(BigInt(0)))
    assertEquals(BigInt(120), Factorial.factorial(BigInt(5)))
  }

  @Test
  def mergeSortOrdersValuesAndHandlesEmptyInput(): Unit = {
    assertEquals(List(1, 2, 3, 5), MergeSort.mergeSort(List(5, 2, 3, 1)))
    assertEquals(List.empty[Int], MergeSort.mergeSort(List.empty[Int]))
  }
}

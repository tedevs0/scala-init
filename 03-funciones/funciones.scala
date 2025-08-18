@main def funciones() =
  // Función sin parámetros ni retorno (Unit ~ void en otros lenguajes)
  def saludar(): Unit =
    println("¡Hola desde una función!")

  saludar() // llamada

  // Función con parámetros
  def saludarA(nombre: String): Unit =
    println(s"Hola, $nombre!")

  saludarA("Teddy")
  saludarA("Scala")

  // Función que retorna un valor (usa 'return' implícito)
  def cuadrado(x: Int): Int =
    x * x

  val resultado = cuadrado(5)
  println(s"El cuadrado de 5 es: $resultado")

  // 🔹 Función con varios parámetros
  def sumar(a: Int, b: Int): Int =
    a + b

  println(s"2 + 3 = ${sumar(2, 3)}")

  // Función con parámetro por defecto
  def repetir(texto: String, veces: Int = 2): String =
    texto * veces

  println(repetir("Scala "))
  println(repetir("Scala ", 4))

  // Función anónima (lambda)
  val doble = (x: Int) => x * 2
  println(s"El doble de 10 es: ${doble(10)}")

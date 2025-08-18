@main def variablesYTipos() =
  // val = valor inmutable (no cambia)
  val nombre: String = "Teddy"
  val edad: Int = 29
  val pi: Double = 3.14159
  val activo: Boolean = true

  println(s"Nombre: $nombre")
  println(s"Edad: $edad")
  println(s"Valor de PI: $pi")
  println(s"¿Activo? $activo")

  // var = variable mutable (puede cambiar)
  var contador: Int = 0
  println(s"Contador inicial: $contador")

  contador = contador + 1
  println(s"Contador después de incrementar: $contador")

  // Inferencia de tipos (Scala detecta el tipo automáticamente)
  val mensaje = "Hola, Scala!" // String
  val numero = 42 // Int
  val decimal = 2.5 // Double

  println(s"Mensaje: $mensaje")
  println(s"Número: $numero")
  println(s"Decimal: $decimal")

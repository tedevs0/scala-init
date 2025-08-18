import scala.io.StdIn.readLine

@main def coleccionesDemo2(): Unit =
  println("=== Listas ===")
  val numeros = List(1, 2, 3, 4, 5)
  println(s"Lista: $numeros")
  println(s"Primer elemento: ${numeros.head}")
  println(s"Resto de la lista: ${numeros.tail}")
  println(s"Lista transformada (x2): ${numeros.map(_ * 2)}")

  println("\n=== Conjuntos (Set) ===")
  val conjunto = Set(1, 2, 2, 3, 4)
  println(s"Set (no repite): $conjunto")
  println(s"¿Contiene 3?: ${conjunto.contains(3)}")

  println("\n=== Mapas ===")
  val edades = Map("Teddy" -> 29, "Lusho" -> 30, "Yova" -> 25)
  println(s"Mapa: $edades")
  println(s"Edad de Lusho: ${edades("Lusho")}")

  println("\n=== Interactivo con List ===")
  var nombres = List[String]()
  var continuar = true

  while continuar do
    val nombre = readLine("Escribe un nombre (o ENTER para terminar): ")
    if nombre.isEmpty then continuar = false
    else nombres = nombres :+ nombre // agrega al final

  println(s"Nombres ingresados: $nombres")
  println(s"Total de nombres: ${nombres.size}")
  println(s"Nombres en mayúsculas: ${nombres.map(_.toUpperCase)}")

  println("\n=== Interactivo con Map (personas y edades) ===")
  var personas = Map[String, Int]()
  var continuarMap = true

  while continuarMap do
    val nombre = readLine("Nombre (ENTER para terminar): ")
    if nombre.isEmpty then continuarMap = false
    else
      val edadStr = readLine(s"Edad de $nombre: ")
      val edad = edadStr.toIntOption.getOrElse(0)
      personas = personas + (nombre -> edad)

  println(s"Personas registradas: $personas")
  if personas.nonEmpty then
    val promedio = personas.values.sum.toDouble / personas.size
    println(f"Edad promedio: $promedio%.2f")
    val mayores = personas.filter((_, e) => e >= 18).keys
    println(s"Mayores de edad: $mayores")

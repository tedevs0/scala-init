@main def coleccionesDemo(): Unit =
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

  println("\n=== Iterando ===")
  for (n <- numeros) {
    println(s"Número: $n")
  }

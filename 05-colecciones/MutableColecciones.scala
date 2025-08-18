package colecciones

import scala.collection.mutable
import scala.collection.mutable.ListBuffer

@main def mutableColecciones(): Unit =
  println("=== Ejemplo con List (inmutable) ===")
  val listaInmutable = List(1, 2, 3)
  println(s"Original: $listaInmutable")
  val nuevaLista = listaInmutable :+ 4
  println(s"Después de agregar 4 (crea nueva lista): $nuevaLista")
  println(s"Lista original no cambia: $listaInmutable")

  println("\n=== Ejemplo con ListBuffer (mutable) ===")
  val listaMutable = ListBuffer(1, 2, 3)
  println(s"Original: $listaMutable")
  listaMutable += 4 // se modifica directamente
  println(s"Después de agregar 4 (misma lista): $listaMutable")

  println("\n=== Ejemplo con Map (inmutable) ===")
  val mapaInmutable = Map("Ana" -> 25, "Luis" -> 30)
  println(s"Original: $mapaInmutable")
  val nuevoMapa = mapaInmutable + ("Sofía" -> 28)
  println(s"Nuevo mapa (crea copia): $nuevoMapa")
  println(s"Mapa original no cambia: $mapaInmutable")

  println("\n=== Ejemplo con mutable.Map ===")
  val mapaMutable = mutable.Map("Ana" -> 25, "Luis" -> 30)
  println(s"Original: $mapaMutable")
  mapaMutable("Sofía") = 28 // se modifica en el mismo objeto
  println(s"Después de agregar Sofía: $mapaMutable")

  println("\n=== Ejemplo con Set ===")
  val setInmutable = Set(1, 2, 3)
  val nuevoSet = setInmutable + 4
  println(s"Inmutable (original: $setInmutable, nuevo: $nuevoSet)")

  val setMutable = mutable.Set(1, 2, 3)
  setMutable += 4
  println(s"Mutable (modificado en el mismo objeto): $setMutable")

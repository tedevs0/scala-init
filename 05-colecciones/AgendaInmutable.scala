package colecciones

import scala.io.StdIn.readLine

@main def agendaInmutableApp(): Unit =
  println("=== Agenda de Contactos (Inmutable) ===")

  var agenda =
    Map[
      String,
      String
    ]() // nombre -> teléfono (inmutable, pero var para reasignar)

  var continuar = true
  while continuar do
    println(
      """
      |Elige una opción:
      |1. Agregar contacto
      |2. Buscar contacto
      |3. Eliminar contacto
      |4. Ver todos los contactos
      |0. Salir
      """.stripMargin
    )

    val opcion = readLine("Opción: ")

    opcion match
      case "1" =>
        val nombre = readLine("Nombre: ")
        val telefono = readLine("Teléfono: ")
        agenda = agenda + (nombre -> telefono) // retorna un nuevo mapa
        println(s"Contacto agregado: $nombre -> $telefono")

      case "2" =>
        val nombre = readLine("Nombre a buscar: ")
        agenda.get(nombre) match
          case Some(tel) => println(s"Teléfono de $nombre: $tel")
          case None      => println(s"No se encontró a $nombre")

      case "3" =>
        val nombre = readLine("Nombre a eliminar: ")
        if agenda.contains(nombre) then
          agenda = agenda - nombre // retorna un nuevo mapa
          println(s"Contacto $nombre eliminado.")
        else println(s"No existe el contacto $nombre.")

      case "4" =>
        println("Contactos en la agenda:")
        if agenda.isEmpty then println("Agenda vacía.")
        else agenda.foreach { case (n, t) => println(s"$n -> $t") }

      case "0" =>
        continuar = false
        println("Saliendo de la agenda...")

      case _ =>
        println("Opción no válida. Intenta de nuevo.")

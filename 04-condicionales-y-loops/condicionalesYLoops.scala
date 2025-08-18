package condicionalesYLoops

@main def condicionalesYLoops() =
  // IF / ELSE
  val edad = 20
  if edad >= 18 then println("Eres mayor de edad")
  else println("Eres menor de edad")

  // IF como expresión (devuelve un valor)
  val mensaje = if edad >= 18 then "Mayor" else "Menor"
  println(s"Resultado de if como expresión: $mensaje")

  // MATCH (similar a switch en otros lenguajes, pero más poderoso)
  val dia = "Lunes"
  dia match
    case "Lunes"              => println("Ánimo, empieza la semana 🚀")
    case "Viernes"            => println("¡Por fin viernes! 🎉")
    case "Sábado" | "Domingo" => println("Fin de semana 😎")
    case _                    => println("Un día cualquiera...")

  // WHILE
  var contador = 0
  while contador < 3 do
    println(s"While contador: $contador")
    contador += 1

  // FOR sencillo
  for i <- 1 to 5 do println(s"For con to: $i") // incluye 5

  for i <- 1 until 5 do println(s"For con until: $i") // excluye 5

  // FOR con colecciones
  val nombres = List("Ana", "Luis", "Sofía")
  for nombre <- nombres do println(s"Hola, $nombre")

  // FOR con condiciones (guard)
  for
    i <- 1 to 10
    if i % 2 == 0
  do println(s"Número par: $i")

  // FOR como expresión (genera una nueva colección)
  val cuadrados = for i <- 1 to 5 yield i * i
  println(s"Cuadrados del 1 al 5: $cuadrados")

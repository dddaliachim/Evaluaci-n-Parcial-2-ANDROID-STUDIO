package com.opset.variables93

/**
 * Project: Variables93
 * From: com.opset.variables93
 * Created by: usuario
 * On: 23/06/2026
 * All rights reserved: 2026
 */
//EVALUACIÓN PARCIAL 2
//Chim Uc Dalia Jimena
//sistema de registro de participantes de un torneo
fun main() {

    val categorias = arrayOf(
        "Leyenda",//1000 o mas puntos
        "Experto",// 500-999 puntos
        "Competidor",//200-499 puntos
        "Novato"// 200 0 menos puntos
    )

    val bonos = listOf(
        "20%",
        "10%",
        "0%",
        "Capacitacion"
    )

    val participantes = mutableListOf<String>()
    val totalPuntos = mutableListOf<Double>()
    val cantidadPuntos = mutableListOf<Int>()

    while (true) {

        presentarMenu()

        print("Seleccione una opcion: ")

        val opcion = readln().toIntOrNull() ?: 0

        when (opcion) {

            1 -> registrarParticipante(participantes, totalPuntos, cantidadPuntos)

            2 -> registrarPuntos(participantes, totalPuntos, cantidadPuntos)

            3 -> consultarParticipante(
                participantes,
                totalPuntos,
                cantidadPuntos
            )

            4 -> mostrarEstadisticasDelTorneo(
                //participantes,
                //totalPuntos,
                //cantidadPuntos
            )

            5 -> terminar()

            else -> println("Opcion invalida.")

        }

    }

}
fun presentarMenu() {

    println()
    println("===== Torneo de videojuegos =====")
    println("1. Registrar participante")
    println("2. Registrar puntos")
    println("3. Consultar participante")
    println("4. Mostrar estadisticas generales")
    println("5. Salir")
    println()

}
fun terminar() {
    print("seguro de salir? (S/N): ")
    val respuesta = readln().uppercase()
    if (respuesta == "S") {
        println("Programa finalizado.")
        return
    }
}
fun existeParticipante(
    nombre: String,
    participantes: MutableList<String>
): Boolean {
    for (participante in participantes) {
        if (participante.equals(nombre, true)) {
            return true
        }
    }
    return false
}
fun registrarParticipante(
    participantes: MutableList<String>,
    totalPuntos: MutableList<Double>,
    cantidadPuntos: MutableList<Int>
) {
    print("\nNombre del participante: ")
    val nombre = readln().lowercase()
    if (nombre.isBlank()) {
        println("Nombre invalido.")
        return
    }
    if (existeParticipante(nombre, participantes)) {
        println("El vendedor ya estaba registrado.")
        return
    }
    participantes.add(nombre)
    totalPuntos.add(0.0)
    cantidadPuntos.add(0)
    println("Participante registrado correctamente.")
}
fun registrarPuntos(
    participantes: MutableList<String>,
    totalPuntos: MutableList<Double>,
    cantidadPuntos: MutableList<Int>
) {
    if (participantes.isEmpty()) {
        println("Aun no hay participantes registrados.")
        return
    }
    println()
    for (i in participantes.indices) {
        println("${i + 1}. ${participantes[i]}")
    }
    print("Nombre del participante: ")

    val nombre = readln().lowercase()

    var indice = -1

    for (i in participantes.indices) {
        if (participantes[i].equals(nombre, true)) {
            indice = i
            break
        }
    }
    if (indice == -1) {
        println("El participante no existe.")
        return
    }
    while (true) {
        print("puntos del participante: ")
        val puntos = readln().toDoubleOrNull() ?: -1.0
        if (puntos <= 0) {
            println("puntos invalidos.")
            continue
        }
        totalPuntos[indice] += puntos
        cantidadPuntos[indice]++
        println("Puntos registrados correctamente.")
        break
    }
}
fun consultarParticipante(
    participantes: MutableList<String>,
    totalPuntos: MutableList<Double>,
    cantidadPuntos: MutableList<Int>
) {
    if (participantes.isEmpty()) {
        println("No existen vendedores.")
        return
    }
    print("Nombre del participante: ")
    val nombre = readln()
    var indice = -1
    for (i in participantes.indices) {
        if (participantes[i].equals(nombre, true)) {
            indice = i
            break
        }
    }
    if (indice == -1) {

        println("NO se encontro al oarticipante.")
        return
    }
    val total = totalPuntos[indice]
    val promedio = calcularPromedio(total, cantidadPuntos[indice])
    val categoria = mostrarCategoria(total)
    println()
    println("\nNombre: ${participantes[indice]}")
    println("Total de puntos acumulados: $total")
    println("Categoria: $categoria")
}
fun mostrarEstadisticasDelTorneo(){

}
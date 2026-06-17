package com.example.smartinventoryanalyzer

fun main() {
    println("SMART INVENTORY ANALYZER")
    println("=".repeat(60))
    println()

    val inventario = crearInventario()
    analizarInventario(inventario)

    println()
    println("Analisis completado.")
}

fun crearInventario(): List<Producto> {
    return listOf(
        Producto("Laptop Gamer", "Electronicos", 1500.0, 5),
        Producto("Mouse Inalambrico", "Electronicos", 25.0, 20),
        Producto("Teclado Mecanico", "Electronicos", 80.0, 0),
        Producto("Monitor 4K", "Electronicos", 400.0, 7),
        Producto("Silla Ergonomica", "Muebles", 250.0, 3),
        Producto("Escritorio Ajustable", "Muebles", 300.0, 2),
        Producto("Lampara LED", "Hogar", 15.0, 15),
        Producto("Cafetera", "Hogar", 50.0, 0),
        Producto("Libro Kotlin Avanzado", null, 35.0, 10),
        Producto("Camiseta Deportiva", "Ropa", 20.0, 8),
        Producto("Zapatos para Correr", "Ropa", 90.0, 4),
        Producto("Smartphone", "Electronicos", 700.0, 6),
        Producto("Funda para Smartphone", null, 12.0, 25),
        Producto("Audifonos Bluetooth", "Electronicos", 60.0, 0),
        Producto("Bateria Externa", "Electronicos", 30.0, 12)
    )
}

fun mostrarTodosLosProductos(productos: List<Producto>) {
    println("=".repeat(60))
    println("LISTADO COMPLETO DE PRODUCTOS")
    println("=".repeat(60))
    productos.forEachIndexed { indice, producto ->
        println("${indice + 1}. $producto")
    }
    println()
}

fun clasificarPorPrecio(productos: List<Producto>) {
    println("=".repeat(60))
    println("CLASIFICACION POR PRECIO")
    println("=".repeat(60))

    val economicos = productos.filter { it.precio < 50.0 }
    val medios = productos.filter { it.precio in 50.0..199.99 }
    val caros = productos.filter { it.precio >= 200.0 }

    println()
    println("Economicos (< $50): ${economicos.size} productos")
    economicos.forEach { println("  - ${it.nombre} ($${it.precio})") }

    println()
    println("Medios ($50 - $199.99): ${medios.size} productos")
    medios.forEach { println("  - ${it.nombre} ($${it.precio})") }

    println()
    println("Caros (>= $200): ${caros.size} productos")
    caros.forEach { println("  - ${it.nombre} ($${it.precio})") }
    println()
}

fun identificarAgotados(productos: List<Producto>) {
    println("=".repeat(60))
    println("PRODUCTOS AGOTADOS (Existencia = 0)")
    println("=".repeat(60))

    val agotados = productos.filter { it.existencia == 0 }
    if (agotados.isNotEmpty()) {
        agotados.forEach { println("  - ${it.nombre}") }
    } else {
        println("  No hay productos agotados.")
    }
    println()
}

fun identificarExistenciaBaja(productos: List<Producto>) {
    println("=".repeat(60))
    println("PRODUCTOS CON EXISTENCIA BAJA (1-4 unidades)")
    println("=".repeat(60))

    val existenciaBaja = productos.filter { it.existencia in 1..4 }
    if (existenciaBaja.isNotEmpty()) {
        existenciaBaja.forEach { println("  - ${it.nombre}: ${it.existencia} unidades") }
    } else {
        println("  No hay productos con existencia baja.")
    }
    println()
}

fun agruparPorCategoria(productos: List<Producto>) {
    println("=".repeat(60))
    println("PRODUCTOS AGRUPADOS POR CATEGORIA")
    println("=".repeat(60))

    val conCategoria = productos.filter { it.categoria != null }
    val agrupados = conCategoria.groupBy { it.categoria }

    for ((categoria, listaProductos) in agrupados) {
        println()
        println("Categoria: $categoria (${listaProductos.size} productos)")
        listaProductos.forEach { println("  - ${it.nombre} ($${it.precio}) - Existencia: ${it.existencia}") }
    }

    val sinCategoria = productos.filter { it.categoria == null }
    if (sinCategoria.isNotEmpty()) {
        println()
        println("Productos SIN CATEGORIA (${sinCategoria.size}):")
        sinCategoria.forEach { println("  - ${it.nombre} ($${it.precio})") }
    }
    println()
}

fun calcularEstadisticas(productos: List<Producto>) {
    println("=".repeat(60))
    println("ESTADISTICAS DEL INVENTARIO")
    println("=".repeat(60))

    val valorTotal = productos.sumOf { it.precio * it.existencia }
    println("Valor total del inventario: $${"%.2f".format(valorTotal)}")

    val precioPromedio = productos.map { it.precio }.average()
    println("Precio promedio de los productos: $${"%.2f".format(precioPromedio)}")

    val masCaro = productos.maxByOrNull { it.precio }
    if (masCaro != null) {
        println("Producto mas caro: ${masCaro.nombre} ($${masCaro.precio})")
    }

    val masBarato = productos.minByOrNull { it.precio }
    if (masBarato != null) {
        println("Producto mas barato: ${masBarato.nombre} ($${masBarato.precio})")
    }
    println()
}

fun encontrarMenorExistencia(productos: List<Producto>) {
    println("=".repeat(60))
    println("PRODUCTO CON MENOR EXISTENCIA")
    println("=".repeat(60))

    val menorExistencia = productos.minByOrNull { it.existencia }
    if (menorExistencia != null) {
        println("  ${menorExistencia.nombre} con ${menorExistencia.existencia} unidades.")
    }
    println()
}

fun requiereReposicionInmediata(productos: List<Producto>) {
    println("=".repeat(60))
    println("PRODUCTOS QUE REQUIEREN REPOSICION INMEDIATA")
    println("=".repeat(60))

    val necesitaReposicion = productos.filter { it.existencia == 0 }
    if (necesitaReposicion.isNotEmpty()) {
        println("  Los siguientes productos estan AGOTADOS:")
        necesitaReposicion.forEach { println("    - ${it.nombre}") }
        println("  Requieren reposicion inmediata.")
    } else {
        println("  Todos los productos tienen existencia disponible.")
    }
    println()
}

fun generarReporteFinal(productos: List<Producto>) {
    println("=".repeat(60))
    println("REPORTE FINAL DEL INVENTARIO")
    println("=".repeat(60))

    println()
    println("ESTADISTICAS POR CATEGORIA:")
    println("-".repeat(50))

    val categorias = productos.filter { it.categoria != null }.groupBy { it.categoria }

    for ((categoria, listaProductos) in categorias) {
        val cantidad = listaProductos.size
        val valorTotal = listaProductos.sumOf { it.precio * it.existencia }
        val precioPromedio = listaProductos.map { it.precio }.average()
        val existenciaTotal = listaProductos.sumOf { it.existencia }

        println()
        println("Categoria: $categoria")
        println("   Productos: $cantidad")
        println("   Existencia total: $existenciaTotal unidades")
        println("   Valor total: $${"%.2f".format(valorTotal)}")
        println("   Precio promedio: $${"%.2f".format(precioPromedio)}")
    }

    println()
    println("RESUMEN GENERAL:")
    println("-".repeat(50))
    val totalProductos = productos.size
    val conCategoria = productos.filter { it.categoria != null }.size
    val sinCategoria = productos.filter { it.categoria == null }.size
    val agotados = productos.filter { it.existencia == 0 }.size
    val existenciaBaja = productos.filter { it.existencia in 1..4 }.size

    println("Total de productos: $totalProductos")
    println("Productos con categoria: $conCategoria")
    println("Productos sin categoria: $sinCategoria")
    println("Productos agotados: $agotados")
    println("Productos con existencia baja: $existenciaBaja")

    val listaSinCategoria = productos.filter { it.categoria == null }
    if (listaSinCategoria.isNotEmpty()) {
        println()
        println("PRODUCTOS SIN CATEGORIA (requieren atencion):")
        listaSinCategoria.forEach { println("  - ${it.nombre}") }
    }
    println()
}

fun analizarInventario(productos: List<Producto>) {
    mostrarTodosLosProductos(productos)
    clasificarPorPrecio(productos)
    identificarAgotados(productos)
    identificarExistenciaBaja(productos)
    agruparPorCategoria(productos)
    calcularEstadisticas(productos)
    encontrarMenorExistencia(productos)
    requiereReposicionInmediata(productos)
    generarReporteFinal(productos)
}
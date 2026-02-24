fun main() {
    println("=== ПРОГРАММА УЧЕТА ПИРОЖНЫХ ===\n")
    //Создаем массив для хранения пирожных
    val pastries: Array<Pastry> = Array(3) { index ->
        println("\n--- Ввод данных для пирожного номер ${index + 1} ---")
        // Выбираем тип пирожного
        println("Выберите тип (1 - Торт, 2 - Капкейк):")
        print("Ваш выбор: ")
        val type = readLine()!!.toInt()
        if((type < 0) && (type > 2))
        {
            println("Введены неверные данные")
            return
        }
        // Ввод общих данных для всех пирожных
        print("Введите название: ")
        val name = readLine() ?: ""
        print("Введите тип теста: ")
        val dough = readLine() ?: ""
        print("Введите тип крема: ")
        val cream = readLine() ?: ""
        print("Введите вес (в граммах): ")
        val weight = readLine()?.toIntOrNull() ?: 100
        print("Введите калорийность: ")
        val calories = readLine()?.toIntOrNull() ?: 300
        print("Введите цену (руб): ")
        val price = readLine()?.toDoubleOrNull() ?: 100.0
        // В зависимости от типа создаем соответствующий объект
        if (type == 1) {
            // Ввод данных для торта
            print("Введите количество слоев: ")
            val layers = readLine()?.toIntOrNull() ?: 1
            print("Торт сладкий? (да/нет): ")
            val istaste = readLine() ?: "нет"
            val taste = istaste.lowercase() == "да"
            Tort(name, dough, cream, weight, calories, price, layers, taste)
        } else {
            // Ввод данных для капкейка
            print("Введите вид посыпки: ")
            val topping = readLine() ?: ""
            print("Мини-версия? (да/нет): ")
            val Mini = readLine() ?: "нет"
            val isMini = Mini.lowercase() == "да"
            Keksi(name, dough, cream, weight, calories, price, topping, isMini)
        }
    }
    println()
    println("РЕЗУЛЬТАТЫ:")
    println()
    // Выводим информацию о каждом пирожном
    for (i in pastries.indices) {
        println("\nПирожное номер ${i + 1}")
        println(pastries[i].getInfo())
        println("Категория: ${pastries[i].getCategory()}")
        // Вызываем специфические методы в зависимости от типа
        when (val pastry = pastries[i]) {
            is Tort -> {
                println("\nСпецифические методы для торта:")
                println("Цена за 100г: ${"%.2f".format(pastry.getPrice100g())} руб")
                println("Сколько стоит 1 кусочек торта, разрезанного на 8 частей: ${pastry.slice()}")
                println("Рекомендации по хранению: ${pastry.Recomendation()} руб")
            }
            is Keksi -> {
                println("\nСпецифические методы для кекса:")
                println("Подходит для детей: ${if (pastry.isKid()) "Да" else "Нет"}")
                println("Оценка сладости (по шкале от 1 до 5): ${pastry.sweetLevel()}")
                println("Можно ли взять с собой в колледж: ${pastry.isColl()}")
            }
        }
    }
}
//Базовый класс
open class Pastry(
    val name: String,
    val dough: String,
    val cream: String,
    val weight: Int,
    val calories: Int,
    val price: Double,
) {
    //Получение информации о пироженом
    open fun getInfo(): String {
        return """
            Пироженное '$name':
            Тесто: $dough
            Крем: $cream
            Вес: $weight г
            Калорийность: $calories ккал
            Цена: $price руб.
        """
    }

    //определение категории по калорийности
    fun getCategory(): String {
        return when {
            calories < 200 -> "Диетическое"
            calories in 200..400 -> "Средняя калорийность"
            else -> "Высококалорийное"
        }
    }
}
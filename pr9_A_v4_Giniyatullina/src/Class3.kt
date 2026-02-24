class Keksi(
    name: String,
    dough: String,
    cream: String,
    weight: Int,
    calories: Int,
    price: Double,
    //посыпка сверху
    val topping: String,
    //мини-версия или нет
    val isMini: Boolean
) : Pastry(name, dough, cream, weight, calories, price) {
    //Переопределяем функцию getInfo
    override fun getInfo(): String {
        return super.getInfo() + "  Посыпка: $topping\n" +
                "  Мини: ${if(isMini) "Да" else "Нет"}"
    }

    //подходит для детей?
    fun isKid(): Boolean {
        return !isMini && calories < 300
    }

    //Оценка сладости (по шкале от 1 до 5)
    fun sweetLevel(): Int {
        return when {
            calories > 350 -> 5
            calories > 300 -> 4
            calories > 250 -> 3
            calories > 200 -> 2
            else -> 1
        }
    }

    //Можно взять с собой в колледж?
    fun isColl(): Boolean {
        return isMini && weight < 70
    }
}
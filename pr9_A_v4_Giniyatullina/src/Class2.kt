//Класс наследник - торты
class Tort(
    name: String,
    dough: String,
    cream: String,
    weight: Int,
    calories: Int,
    price: Double,
    //кол-во слоев пироженного
    val layers: Int,
    //Сладкое ли пироженое
    val taste: Boolean
) : Pastry(name, dough, cream, weight, calories, price) {
    //Обновляем информацию о пироженном
    override fun getInfo(): String {
        return super.getInfo() + "Слоев: $layers\n" + " Сладкое ли пироженное: ${if(taste) "Да" else "Нет"}"
    }

    //Цена за 100г торта
    fun getPrice100g(): Double {
        return price / weight * 100
    }

    //Сколько стоит 1 кусочек торта, разрезанного на 8 частей
    fun slice(): Double {
        return price / 8
    }

    //Рекомендации по хранению
    fun Recomendation(): String {
        return if (cream.contains("Сливочный") || cream.contains("Заварной"))
            "Хранить в холодильнике не более 24 часов"
        else
            "Можно хранить при комнатной температуре 12 часов"
    }
}
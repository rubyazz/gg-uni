package com.example.gg.data.mock

import com.example.gg.domain.model.InventoryItem
import com.example.gg.domain.model.MenuCategory
import com.example.gg.domain.model.MenuItem
import com.example.gg.domain.model.Owner
import com.example.gg.domain.model.RestaurantTable
import com.example.gg.domain.model.ScheduleEntry
import com.example.gg.domain.model.TableStatus
import com.example.gg.domain.model.Waiter

object MockData {

    val owner = Owner(
        id = "owner_1",
        name = "Александр Петров",
        restaurantName = "Золотой Дракон"
    )

    val waiters = listOf(
        Waiter(id = "W001", name = "Данияр", password = "1234", penalty = 5000.0),
        Waiter(id = "W002", name = "Алина", password = "1234", penalty = 0.0),
        Waiter(id = "W003", name = "Арман", password = "1234", penalty = 3000.0)
    )

    val tables = listOf(
        RestaurantTable(1, "Стол 1", 2, TableStatus.OPEN),
        RestaurantTable(2, "Стол 2", 2, TableStatus.OPEN),
        RestaurantTable(3, "Стол 3", 4, TableStatus.OPEN),
        RestaurantTable(4, "Стол 4", 4, TableStatus.OPEN),
        RestaurantTable(5, "Стол 5", 6, TableStatus.OPEN),
        RestaurantTable(6, "Стол 6", 6, TableStatus.OPEN),
        RestaurantTable(7, "Стол 7", 8, TableStatus.OPEN),
        RestaurantTable(8, "Стол 8", 8, TableStatus.OPEN),
        RestaurantTable(9, "VIP 1", 4, TableStatus.OPEN),
        RestaurantTable(10, "VIP 2", 6, TableStatus.OPEN),
        RestaurantTable(11, "Терасса 1", 4, TableStatus.OPEN),
        RestaurantTable(12, "Терасса 2", 4, TableStatus.OPEN)
    )

    val menuItems = listOf(
        MenuItem(1, "Бешбармак", MenuCategory.FOOD, 3500.0, "Традиционное казахское блюдо с кониной и тестом"),
        MenuItem(2, "Плов", MenuCategory.FOOD, 3000.0, "Узбекский плов с бараниной"),
        MenuItem(3, "Манты", MenuCategory.FOOD, 2800.0, "Паровые манты с мясом и луком"),
        MenuItem(4, "Лагман", MenuCategory.FOOD, 2500.0, "Лапша с овощами и мясом"),
        MenuItem(5, "Шашлык (баранина)", MenuCategory.FOOD, 4000.0, "Шашлык из баранины с луком"),
        MenuItem(6, "Шашлык (говядина)", MenuCategory.FOOD, 4500.0, "Шашлык из мраморной говядины"),
        MenuItem(7, "Баурсаки", MenuCategory.FOOD, 1500.0, "Традиционные жареные лепёшки"),
        MenuItem(8, "Казы", MenuCategory.FOOD, 3200.0, "Конская колбаса домашнего приготовления"),
        MenuItem(9, "Солянка", MenuCategory.FOOD, 2200.0, "Мясная солянка с лимоном"),
        MenuItem(10, "Цезарь с курицей", MenuCategory.FOOD, 2800.0, "Салат Цезарь с куриной грудкой"),

        MenuItem(11, "Чай (чёрный)", MenuCategory.DRINKS, 800.0, "Чёрный чай с лимоном"),
        MenuItem(12, "Чай (зелёный)", MenuCategory.DRINKS, 800.0, "Зелёный чай"),
        MenuItem(13, "Кумыс", MenuCategory.DRINKS, 1500.0, "Кисломолочный напиток из кобыльего молока"),
        MenuItem(14, "Шубат", MenuCategory.DRINKS, 1200.0, "Кисломолочный напиток из верблюжьего молока"),
        MenuItem(15, "Кока-Кола", MenuCategory.DRINKS, 600.0, "Coca-Cola 0.5л"),
        MenuItem(16, "Айран", MenuCategory.DRINKS, 500.0, "Кисломолочный напиток"),
        MenuItem(17, "Мохито", MenuCategory.DRINKS, 2500.0, "Мохито безалкогольный"),
        MenuItem(18, "Лимонад домашний", MenuCategory.DRINKS, 1200.0, "Домашний лимонад с мятой"),

        MenuItem(19, "Чак-чак", MenuCategory.DESSERTS, 2000.0, "Татарский десерт из теста с мёдом"),
        MenuItem(20, "Бал-каймак", MenuCategory.DESSERTS, 1800.0, "Мёд с каймаком"),
        MenuItem(21, "Тирамису", MenuCategory.DESSERTS, 3000.0, "Итальянский десерт тирамису"),
        MenuItem(22, "Панна-котта", MenuCategory.DESSERTS, 2500.0, "Ванильная панна-котта с ягодами"),
        MenuItem(23, "Мороженое", MenuCategory.DESSERTS, 1500.0, "Три шарика мороженого"),
        MenuItem(24, "Штрудель", MenuCategory.DESSERTS, 2800.0, "Яблочный штрудель с мороженым")
    )

    val inventory = listOf(
        InventoryItem(1, "Говядина", "Мясо", 45, "кг"),
        InventoryItem(2, "Баранина", "Мясо", 30, "кг"),
        InventoryItem(3, "Конина", "Мясо", 20, "кг"),
        InventoryItem(4, "Курица", "Мясо", 50, "кг"),
        InventoryItem(5, "Рис", "Крупы", 100, "кг"),
        InventoryItem(6, "Мука", "Крупы", 80, "кг"),
        InventoryItem(7, "Масло растительное", "Масло", 40, "л"),
        InventoryItem(8, "Лук", "Овощи", 60, "кг"),
        InventoryItem(9, "Морковь", "Овощи", 50, "кг"),
        InventoryItem(10, "Картофель", "Овощи", 70, "кг"),
        InventoryItem(11, "Помидоры", "Овощи", 30, "кг"),
        InventoryItem(12, "Чай чёрный", "Напитки", 15, "кг"),
        InventoryItem(13, "Чай зелёный", "Напитки", 10, "кг"),
        InventoryItem(14, "Сахар", "Прочее", 50, "кг"),
        InventoryItem(15, "Мёд", "Прочее", 8, "кг"),
        InventoryItem(16, "Coca-Cola", "Напитки", 120, "бут"),
        InventoryItem(17, "Специи (ассорти)", "Прочее", 5, "кг"),
        InventoryItem(18, "Лимоны", "Овощи", 10, "кг"),
        InventoryItem(19, "Мороженое", "Десерты", 200, "порц"),
        InventoryItem(20, "Сливки", "Молочные", 25, "л")
    )

    val schedule = listOf(
        ScheduleEntry(1, "27.04.2026", "09:00", "17:00", "Утренняя смена"),
        ScheduleEntry(2, "28.04.2026", "09:00", "17:00", "Утренняя смена"),
        ScheduleEntry(3, "29.04.2026", "Выходной", "", "Выходной"),
        ScheduleEntry(4, "30.04.2026", "17:00", "01:00", "Вечерняя смена"),
        ScheduleEntry(5, "01.05.2026", "09:00", "17:00", "Утренняя смена"),
        ScheduleEntry(6, "02.05.2026", "17:00", "01:00", "Вечерняя смена"),
        ScheduleEntry(7, "03.05.2026", "Выходной", "", "Выходной"),
        ScheduleEntry(8, "04.05.2026", "09:00", "17:00", "Утренняя смена"),
        ScheduleEntry(9, "05.05.2026", "09:00", "17:00", "Утренняя смена"),
        ScheduleEntry(10, "06.05.2026", "17:00", "01:00", "Вечерняя смена"),
        ScheduleEntry(11, "07.05.2026", "09:00", "17:00", "Утренняя смена"),
        ScheduleEntry(12, "08.05.2026", "Выходной", "", "Выходной"),
        ScheduleEntry(13, "09.05.2026", "12:00", "22:00", "Праздничная смена"),
        ScheduleEntry(14, "10.05.2026", "09:00", "17:00", "Утренняя смена")
    )

    fun findWaiter(id: String, password: String): Waiter? {
        return waiters.find { it.id == id && it.password == password }
    }
}

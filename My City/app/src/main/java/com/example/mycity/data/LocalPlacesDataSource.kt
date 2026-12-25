package com.example.mycity.data

import com.example.mycity.R
import com.example.mycity.model.PlaceCategory
import com.example.mycity.model.PlaceItem

object LocalPlacesDataSource {
    val allPlaces: List<PlaceItem> = listOf(
        // Рестораны
        PlaceItem(
            1, "Порт 42", "ул. Притомская Набережная, 7", "12:00 – 23:00",
            "Панорамный ресторан на берегу Томи с европейской кухней, морепродуктами и летней верандой.",
            R.drawable._42port, PlaceCategory.RESTAURANTS
        ),
        PlaceItem(
            2, "Чайхана", "пр. Советский, 44", "11:00 – 00:00",
            "Ресторан восточной кухни с пловом, шашлыком, свежей выпечкой и уютным интерьером.",
            R.drawable.chaihana, PlaceCategory.RESTAURANTS
        ),
        PlaceItem(
            3, "Black Pearl", "ул. Весенняя, 15", "12:00 – 00:00",
            "Стильный ресторан с авторскими блюдами, коктейльной картой и атмосферной обстановкой.",
            R.drawable.black_pearl, PlaceCategory.RESTAURANTS
        ),

        // Парки
        PlaceItem(
            4, "Парк Ангелов", "пр. Ленина, 35", "Круглосуточно",
            "Современный мемориальный парк с музыкальной башней, искусственным водопадом и зелёными аллеями.",
            R.drawable.angel_park, PlaceCategory.PARKS
        ),
        PlaceItem(
            5, "Комсомольский парк", "пр. Ленина", "Круглосуточно",
            "Благоустроенный парк с широкими аллеями, детскими площадками и уютными зонами отдыха.",
            R.drawable.komso_park, PlaceCategory.PARKS
        ),
        PlaceItem(
            6, "Парк Победы им. Г.К. Жукова", "ул. Мичурина, 13", "Круглосуточно",
            "Мемориальный парк в центре города с прогулочными дорожками, выставкой техники и выходом к реке.",
            R.drawable.win_park, PlaceCategory.PARKS
        ),

        // Кофейни
        PlaceItem(
            7, "Magic Coffee", "пр. Советский, 32", "08:00 – 22:00",
            "Уютная кофейня с классическим зерновым кофе, сезонными авторскими напитками и десертами.",
            R.drawable.magic_coffee, PlaceCategory.COFFEE
        ),
        PlaceItem(
            8, "One Good Place", "ул. Ноградская, 5", "08:30 – 21:00",
            "Атмосферная кофейня в центре с альтернативным завариванием, завтраками и свежей выпечкой.",
            R.drawable.one_good_place, PlaceCategory.COFFEE
        ),
        PlaceItem(
            9, "Скворечник", "ул. Весенняя, 18", "09:00 – 22:00",
            "Тёплое и уютное заведение с фирменным кофе, десертами и спокойной обстановкой для встреч.",
            R.drawable.skvorechnic, PlaceCategory.COFFEE
        ),

        // Кинотеатры
        PlaceItem(
            10, "Гринвич Синема", "пр. Молодёжный, 2", "10:00 – 23:30",
            "Уютный кинотеатр в ТЦ «Гринвич» с современными залами и актуальными новинками проката.",
            R.drawable.grinvich_cinema, PlaceCategory.CINEMAS
        ),
        PlaceItem(
            11, "Космос", "ул. Дзержинского, 2", "10:00 – 23:00",
            "Исторический кинотеатр в центре Кемерово с обновлённым звуком и регулярными премьерами.",
            R.drawable.kosmos, PlaceCategory.CINEMAS
        ),
        PlaceItem(
            12, "Юбилейный", "пр. Ленина, 59А", "10:00 – 00:00",
            "Многозальный кинотеатр в центре города с мягкими креслами и зоной отдыха.",
            R.drawable.ubilei, PlaceCategory.CINEMAS
        ),

        // ТЦ
        PlaceItem(
            13, "ТЦ Гринвич", "пр. Молодёжный, 2", "10:00 – 21:00",
            "Удобный торговый центр в районе ФПК с магазинами, кафе, кинотеатром и повседневными сервисами.",
            R.drawable.grinvich, PlaceCategory.MALLS
        ),
        PlaceItem(
            14, "ТРЦ Лапландия", "пр. Октябрьский, 34", "10:00 – 22:00",
            "Крупный торгово-развлекательный центр с магазинами одежды, большим фуд-кортом и кинотеатром.",
            R.drawable.lap, PlaceCategory.MALLS
        ),
        PlaceItem(
            15, "ТЦ Летосити", "пр. Московский, 19", "10:00 – 22:00",
            "Современный торговый центр с просторными галереями, кафе и панорамным остеклением.",
            R.drawable.leto, PlaceCategory.MALLS
        )
    )

    fun placesFor(category: PlaceCategory): List<PlaceItem> =
        allPlaces.filter { it.category == category }
}


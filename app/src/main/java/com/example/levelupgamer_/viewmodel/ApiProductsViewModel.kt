package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.levelupgamer_.LevelUpApplication
import com.example.levelupgamer_.model.ApiProduct
import com.example.levelupgamer_.model.Rating
import com.example.levelupgamer_.repository.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ApiProductsViewModel(
    private val productoRepository: ProductoRepository
) : ViewModel() {

    private val _products = MutableStateFlow<List<ApiProduct>>(emptyList())
    val products: StateFlow<List<ApiProduct>> = _products

    init {
        viewModelScope.launch {
            // Se reemplaza la llamada a la API por una lista local de productos gamer
            _products.value = getGamerProducts()
        }
    }

    // Nueva función para obtener la lista de productos gamer
    private fun getGamerProducts(): List<ApiProduct> {
        return listOf(
            ApiProduct(
                id = 1,
                title = "Notebook Gamer \"TUF GAMING\"",
                price = 2499990.0,
                description = "Domina el campo de batalla con el tuf gaming. Equipado con la última tarjeta gráfica, un procesador de última generación y 32 GB de RAM, no habrá juego que se te resista. Su pantalla de 17 pulgadas con 240Hz de tasa de refresco te dará la ventaja competitiva que necesitas.",
                category = "Notebooks",
                image = "https://www.gamersegames.com.br/wp-content/uploads/2023/05/ASUS-TUF-Gaming-F15-1.jpg", // Placeholder
                rating = Rating(rate = 4.8, count = 250)
            ),
            ApiProduct(
                id = 2,
                title = "Teclado Mecánico \"PRO X\"",
                price = 119990.0,
                description = "Siente cada pulsación con el teclado PRO X. Switches mecánicos personalizables, iluminación RGB por tecla y un diseño de aluminio aeroespacial. La velocidad y precisión que tus dedos merecen.",
                category = "Teclados",
                image = "https://tse3.mm.bing.net/th/id/OIP.GZelhAJtPeqDnri9hhMEwwHaE3?rs=1&pid=ImgDetMain&o=7&rm=3", // Placeholder
                rating = Rating(rate = 4.9, count = 1200)
            ),
            ApiProduct(
                id = 3,
                title = "Mouse Gamer Inalámbrico \"RAZER ESSENCIAL\"",
                price = 49990.0,
                description = "Ligero, rápido y preciso. El mouse RAZER ESSENCIAL cuenta con un sensor óptico de 26,000 DPI, tecnología inalámbrica de latencia cero y un peso de solo 60 gramos. Horas de juego sin fatiga y con una precisión mortal.",
                category = "Mouse Gamer",
                image = "https://www.ilounge.com/wp-content/uploads/2019/03/Razer-DeathAdder-Elite-Gaming-Mouse.png", // Placeholder
                rating = Rating(rate = 4.7, count = 980)
            ),
            ApiProduct(
                id = 4,
                title = "Monitor Curvo \"OCELOT\" 27\"",
                price = 549990.0,
                description = "Sumérgete por completo en tus mundos favoritos. Este monitor ultra-wide curvo de 34 pulgadas con resolución QHD y 240Hz te ofrece un campo de visión inmersivo y una fluidez de imagen espectacular.",
                category = "Monitores",
                image = "https://ocelot.com.mx/wp-content/uploads/2023/06/OMC-27-Fondo-Negro3.jpg", // Placeholder
                rating = Rating(rate = 4.6, count = 450)
            ),
            ApiProduct(
                id = 5,
                title = "Audífonos Gamer \"OCELOT\"",
                price = 99990.0,
                description = "Escucha hasta el más mínimo detalle. Con sonido envolvente 7.1, drivers de 50mm y un micrófono con cancelación de ruido, te permitirán comunicarte con tu equipo con total claridad y sentirte dentro del juego.",
                category = "Audio",
                image = "https://ocelot.com.mx/wp-content/uploads/2023/03/sw_fondo_negro_ogeh01_1.png", // Placeholder
                rating = Rating(rate = 4.5, count = 1500)
            ),
            ApiProduct(
                id = 6,
                title = "Silla Gamer \"OCELOT\"",
                price = 249990.0,
                description = "El trono que todo gamer necesita. Diseño ergonómico, cojines lumbares y cervicales, y materiales de primera calidad para que puedas pasar horas jugando con la máxima comodidad. Tu espalda te lo agradecerá.",
                category = "Mobiliario",
                image = "https://ocelot.com.mx/wp-content/uploads/2023/03/sw_fondo_negro_osrgb_1.png", // Placeholder
                rating = Rating(rate = 4.7, count = 800)
            ),
            ApiProduct(
                id = 7,
                title = "Samsung 990 PRO \"PCIe 4.0\" 2TB",
                price = 179990.0,
                description = "Olvídate de las pantallas de carga. Con velocidades de lectura de hasta 7,000 MB/s, el SSD Velocity cargará tus juegos y sistema operativo en un parpadeo. 2TB de espacio para toda tu biblioteca.",
                category = "Almacenamiento",
                image = "https://www.njuskalo.hr/image-w920x690/ssd-disk/samsung-990-pro-2tb-pcie-4.0-nvme-m-2-ssd-slika-204279029.jpg", // Placeholder
                rating = Rating(rate = 4.9, count = 2100)
            ),
            ApiProduct(
                id = 8,
                title = "Juego: \"GTA VI\" (PREVENTA)",
                price = 159990.0,
                description = "GTA 6 es el juego más esperado de la historia, y aquí repasamos TODO lo que se sabe, desde su fecha de lanzamiento a las novedades jugables, el mapa o actividades.",
                category = "Juegos",
                image = "https://watcher.guru/news/wp-content/uploads/2023/05/gta-6-1.jpg", // Placeholder
                rating = Rating(rate = 5.0, count = 5000)
            ),
            ApiProduct(
                id = 9,
                title = "Consola \"PlayStation 5\"",
                price = 469990.0,
                description = "La PlayStation 5 (PS5) es la quinta consola de videojuegos de sobremesa desarrollada por Sony Interactive Entertainment. Esta consola se destaca por su potente hardware, que incluye un procesador AMD Ryzen y una unidad de estado sólido (SSD) que permite tiempos de carga extremadamente rápidos.",
                category = "Consolas",
                image = "https://wallpapers.com/images/hd/ps5-black-edition-6rddvh7aw3tta7ff.jpg", // Placeholder
                rating = Rating(rate = 4.8, count = 1300)
            ),
            ApiProduct(
                id = 10,
                title = "Tarjeta de Regalo \"LevelUp Store\"",
                price = 50000.0,
                description = "¿No sabes qué regalar? ¡Deja que ellos elijan! Con esta tarjeta de regalo, podrán comprar lo que quieran en nuestra tienda. El regalo perfecto para cualquier gamer.",
                category = "Tarjetas de Regalo",
                image = "https://img.freepik.com/vector-premium/hermoso-regalo-cinta-sobre-fondo-negro_1035899-18339.jpg", // Placeholder
                rating = Rating(rate = 5.0, count = 9999)
            )
        )
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as LevelUpApplication)
                val productoRepository = application.container.productoRepository
                ApiProductsViewModel(productoRepository = productoRepository)
            }
        }
    }
}

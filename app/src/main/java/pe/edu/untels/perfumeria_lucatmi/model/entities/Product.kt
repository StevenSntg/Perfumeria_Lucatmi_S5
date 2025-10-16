package pe.edu.untels.perfumeria_lucatmi.model.entities

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val type: String,
    val description: String
)

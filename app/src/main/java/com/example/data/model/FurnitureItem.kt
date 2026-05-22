package com.example.data.model

data class FurnitureItem(
    val id: String,
    val name: String,
    val category: FurnitureCategory,
    val priceGHS: Double,
    val rating: Double,
    val reviewsCount: Int,
    val description: String,
    val dimensions: String,
    val material: String,
    val features: List<String>,
    val woodOptions: List<String> = listOf("Teak Wood", "Mahogany", "Solid Oak"),
    val colorOptions: List<String> = emptyList()
)

enum class FurnitureCategory(val displayName: String) {
    HOME_COMFORT("Home & Comfort"),
    OFFICE_SOLUTIONS("Office Solutions"),
    SCHOOL_WHOLESALE("School Wholesale")
}

object CatalogProvider {
    val items = listOf(
        // Home & Comfort
        FurnitureItem(
            id = "hc_mahogany_bed",
            name = "Royal Mahogany King Bed",
            category = FurnitureCategory.HOME_COMFORT,
            priceGHS = 4850.00,
            rating = 4.9,
            reviewsCount = 48,
            description = "Handcrafted at our Accra workshop from mature mahogany timber. Features a massive grand headboard, reinforced timber supports, and a deep matte luxury finish.",
            dimensions = "200cm (W) x 210cm (L) x 120cm (H)",
            material = "Preselected Mahogany Hardwood",
            features = listOf("Includes standard under-bed storage space", "Reinforced posture slats", "No-squeak bracket joinery")
        ),
        FurnitureItem(
            id = "hc_dining_set",
            name = "6-Seater Solid Oak Dining Set",
            category = FurnitureCategory.HOME_COMFORT,
            priceGHS = 6200.00,
            rating = 4.8,
            reviewsCount = 32,
            description = "Elegantly finished large solid timber table complete with six upholstered matching high-back chairs. Ideal for luxurious family dining.",
            dimensions = "160cm (W) x 90cm (D) x 75cm (H)",
            material = "Sustainably Sourced White Oak & Warm Linen Fabric",
            features = listOf("Heat-resistant finish", "Padded high-density foam seats", "Thick stable block legs")
        ),
        FurnitureItem(
            id = "hc_sectional_sofa",
            name = "Accra Premium L-Shape Sectional",
            category = FurnitureCategory.HOME_COMFORT,
            priceGHS = 7500.00,
            rating = 4.7,
            reviewsCount = 19,
            description = "The absolute ultimate in modern living room loungers. Cozy, spacious frame with high-quality washable covers made for relaxing afternoons.",
            dimensions = "280cm (W) x 180cm (D) x 85cm (H)",
            material = "Premium Canvas, Eucalyptus Timber, & Pocket Spring Base",
            features = listOf("Modular configuration (Left or Right-facing)", "Spill-resistant treatment", "Includes 4 companion pillows"),
            woodOptions = listOf("Hidden Hardwood"),
            colorOptions = listOf("Charcoal Gray", "Sand Beige", "Ocean Blue")
        ),
        FurnitureItem(
            id = "hc_tv_stand",
            name = "Adjustable Teak Floating TV Stand",
            category = FurnitureCategory.HOME_COMFORT,
            priceGHS = 1450.00,
            rating = 4.6,
            reviewsCount = 55,
            description = "A versatile movable TV stand and entertainment console crafted with beautiful teak wood grains, featuring wire organization slots.",
            dimensions = "150cm (W) x 40cm (D) x 45cm (H)",
            material = "Premium A-Grade Teak Wood",
            features = listOf("Adjustable shelves", "Concealed rear cable management", "Soft-close sliding drawer tracks")
        ),

        // Office Solutions
        FurnitureItem(
            id = "os_adjustable_desk",
            name = "Ascent Ergonomic Height-Adjustable Desk",
            category = FurnitureCategory.OFFICE_SOLUTIONS,
            priceGHS = 2950.00,
            rating = 4.9,
            reviewsCount = 34,
            description = "Stay productive and active with a clean solid wood top standing desk, complete with a dual preset electric motor frame.",
            dimensions = "140cm (W) x 70cm (D) x 65-125cm (Height range)",
            material = "Polished Teak Top with Industrial Steel Frame",
            features = listOf("4 Programmable memory presets", "Anti-collision safety sensors", "Quiet heavy-duty dual motor (under 45dB)")
        ),
        FurnitureItem(
            id = "os_aeroflow_chair",
            name = "AeroFlow Ergonomic Mesh Task Chair",
            category = FurnitureCategory.OFFICE_SOLUTIONS,
            priceGHS = 1650.00,
            rating = 4.8,
            reviewsCount = 61,
            description = "Maximize professional workspace productivity. Specially counter-balanced mesh backing aligns with the natural spine for all-day coolness.",
            dimensions = "65cm (W) x 65cm (D) x 115-125cm (H)",
            material = "Breathable Polymer Filament Mesh & Aluminium Star-Base",
            features = listOf("Dynamic adaptive lumbar support", "3D adjustable armrests", "Lockable deep tilt mechanism (90 to 135 degrees)")
        ),
        FurnitureItem(
            id = "os_teak_bookshelf",
            name = "Executive Timber Bookcase",
            category = FurnitureCategory.OFFICE_SOLUTIONS,
            priceGHS = 2200.00,
            rating = 4.7,
            reviewsCount = 12,
            description = "An executive focal bookcase with thick timber shelves capable of holding heavy binders, books, and trophies.",
            dimensions = "100cm (W) x 32cm (D) x 180cm (H)",
            material = "Premium African Teak Hardwood",
            features = listOf("Spacious fixed deep shelves", "Polished grain finish", "Wall-tether anti-tip brackets included")
        ),

        // School Wholesale
        FurnitureItem(
            id = "sw_primary_double",
            name = "Durable Primary School Double Desk",
            category = FurnitureCategory.SCHOOL_WHOLESALE,
            priceGHS = 450.00,
            rating = 4.7,
            reviewsCount = 112,
            description = "Wholesale classroom study desk engineered to withstand rugged everyday use by primary kids. Seat-bench-to-deck metal integrated construction.",
            dimensions = "110cm (W) x 80cm (D) x 68cm (Seat-top height)",
            material = "Steel Tubing Frame with Laminated Anti-Scratch Ply-Desk",
            features = listOf("Includes dual internal storage cubbies", "Rubberized anti-slide leg caps", "Fully rounded corners for child safety"),
            woodOptions = listOf("Standard Maple Ply", "Durable Teak Veneer")
        ),
        FurnitureItem(
            id = "sw_tertiary_pedestal",
            name = "Tertiary Study Pedestal Desk",
            category = FurnitureCategory.SCHOOL_WHOLESALE,
            priceGHS = 680.00,
            rating = 4.6,
            reviewsCount = 88,
            description = "Individual university and senior high desks with heavy steel pedestal support, integrated desk hooks, and sturdy tablet slot guides.",
            dimensions = "70cm (W) x 50cm (D) x 76cm (H)",
            material = "High-Density Composite Board & Semi-Gloss Powder Coated Steel",
            features = listOf("Modular multi-desk layout compatibility", "Pen-groove organizer drawer", "Tension reinforced steel crossbars")
        )
    )
}

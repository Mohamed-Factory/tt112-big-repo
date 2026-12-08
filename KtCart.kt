class KtCart {
    private val items = mutableListOf<String>()

    fun ktAddItem(item: String) {
        items.add(item)
    }

    fun ktRemoveItem(item: String): Boolean {
        return items.remove(item)
    }
}

package common

fun <T> List<T>.combinations(n: Int): List<List<T>> {
    if (n == 0) return listOf(emptyList())
    if (n > size) return emptyList()
    if (n == size) return listOf(this)

    val head = first()
    val tail = drop(1)

    // 1. Combinations that *include* the head element:
    //    Take (k-1) combinations from the rest of the list (tail) and prepend the head.
    val combinationsIncludingHead = tail.combinations(n - 1).map { listOf(head) + it }

    // 2. Combinations that *exclude* the head element:
    //    Take k combinations from the rest of the list (tail).
    val combinationsExcludingHead = tail.combinations(n)

    // Combine the two sets of combinations.
    return combinationsIncludingHead + combinationsExcludingHead

}
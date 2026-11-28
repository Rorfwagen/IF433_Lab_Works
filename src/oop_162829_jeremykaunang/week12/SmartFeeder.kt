package oop_162829_jeremykaunang.week12

fun dispenseKibble(requestedGram: Int, availableGram: Int, isJammed: Boolean): Int {
    require(requestedGram > 0) { "Porsi kibble harus lebih dari 0 gr" }

    return availableGram // placeholder, completed in checkpoint 13

    if (isJammed) {
        throw DispenserJamException()
    }
}
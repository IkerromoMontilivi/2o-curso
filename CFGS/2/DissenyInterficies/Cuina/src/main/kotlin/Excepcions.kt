package org.example


open class ErrorCuina(msg: String) : Exception(msg)

class IngredientCrematException(val nom: String, nomCuiner: String) : ErrorCuina("$nomCuiner ha cremat: $nom")

class PlatCaigutException(val nom: String, nomCuiner: String) : ErrorCuina("A $$nomCuiner se li ha caigut a terra el plat $nom")
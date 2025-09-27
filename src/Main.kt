import java.io.File

fun spacesTrim(str:String): Pair<Int, String>{
    val result = StringBuilder()
    for(i in str.indices){
        if(str[i] != ' '){
            result.append(str[i])
        }
    }
    val count = str.length - result.length
    if (count == 0){
        throw Error("No spaces found")
    }
    return Pair(count, result.toString())
}

fun writeInFile(fileName: String, text: String){

    File(fileName).appendText(text)
}

fun firstLetterInMapKey(char:Char, map: Map<String, String>){
    map.filter { (_, name) ->
        name.startsWith(char, ignoreCase = true)
    }.forEach { (phone, name) ->
        println("phone: $phone, surname: $name")
        writeInFile( "input.txt", "phone: $phone, surname: $name\n")
    }
}

fun main() {
    val contacts = mapOf(
        "+43 65972197" to "Kovalenko",
        "+43 669767216" to "Simov",
        "+247 44415" to "Noah",
        "+43 6889438" to "Smith",
        "+43 696398534" to "Kafka",
        "+247 43405" to "Kim",
        "+247 42534" to "Remov"
    )
    firstLetterInMapKey('K',contacts)
}
 open class produto(
    val nome: String,
    var preco: Double,
    val quantidadeEstoque: Int,

){

     fun getPreco(): Double {
         return preco
     }

     fun setPreco(valor: Double) {
         if (valor >= 0) {
             preco = valor

         } else {
             println("Preco invalido! Nao pode ser negativo.")
         }
     }

     class produtoPerecivel(
         nome: String,
         precoInicial: Double,
         val dataValidade: String = "DD/MM/AAAA" ) : produto(nome) {
         override fun resumo(): String{
        return $"dataValidade"

        }
     }




fun aplicarDesconto(percentual: Double) {

    if (percentual > 0 || percentual > 100) {
        println("Erro: percentual invalido ($percentual%). informe um valor entre 0 e 100.")
    } else {
        preco -= preco * (percentual / 100)
        println("Desconto de $percentual% aplicando ao produto $nome.")
        }
    }
}



fun main() {
    val produto1 = produto("Arroz", 8.50, 100)
    val produto2 = produto("Feijão", 7.00, 50)
    val produto3 = produto("Macarrão", 4.50, 200)

        val produtos = listOf(produto1, produto2, produto3)

   for (produto in produtos) {
       println("produto: ${produto.nome} | produto: ${"%.2f".format(produto.preco)} | quantidade: ${produto.quantidadeEstoque}")}

   }


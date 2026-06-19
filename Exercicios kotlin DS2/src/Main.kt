open class produto (val nome: String, private var preco: Double, val quantidadeEstoque: Int) {

    open fun resumo(): String {
        return "$nome, $preco"
    }


        fun getPreco(): Double {
        return preco
    }
    fun setPreco(valor: Double) {
        if (valor >= 0) {
            preco = valor
        }
        else {
            println("Erro: o preço não pode ser negativo.")
        }
}
        fun aplicarDesconto(percentual: Double) {
            if (percentual < 0.0 || percentual > 100.0) {
                println("Porcentagem inválida")

            }
            else {
                val novoPreco = preco - (preco * percentual / 100)
                setPreco(novoPreco)
                println("Desconto de $percentual% aplicado em $nome")

                }

            }
        }
class ProdutoPerecivel ( val nome:String, var preco: Double, val dataValidade: String = "DD/MM/AAAA") : produto(nome,preco) {
    override fun resumo(): String {
        return "$dataValidade"
    }

}

        fun main() {

            val produto1 = produto ("Arroz",8.50, 100)
            val produto2 = produto ("Feijão",7.00, 50)
            val produto3 = produto ("Macarrão",4.50, 200)

//            produto1.aplicarDesconto(10.0)

            val produtos = listOf(produto1, produto2, produto3)

            for (produto in produtos) {
                println(
                    "Produto: ${produto.nome} | preço: R$ ${"%.2f".format(produto.getPreco())} | quantidade: ${produto.quantidadeEstoque}"
                )
            }

        }
package t2_3;

import static spark.Spark.*;

public class Main {
    // Instanciamos o DAO fora do main para ser acessível nas rotas
    private static DAO dao = new DAO();

    public static void main(String[] args){
        // Conecta ao banco de dados PostgreSQL antes de iniciar o servidor
        dao.conectar();

        // Porta do servidor (ajustada para a que funcionou para você)
        port(6802);

        // Onde o Spark procura o HTML (dentro de resources/public)
        staticFiles.location("/public");

        // Rota que recebe o formulário via POST
        post("/produto/insert", (request, response) -> {
            String descricao = request.queryParams("descricao");
            String precoStr = request.queryParams("preco");

            // Converte o preço para float para salvar no banco
            float preco = Float.parseFloat(precoStr);

            // Cria o objeto produto (ajuste os parâmetros conforme seu construtor do Exercício 2)
            // Exemplo: Produto produto = new Produto(id, descricao, preco);
            Produto produto = new Produto(descricao, preco);

            // Insere no banco de dados usando o seu método do DAO
            boolean inserido = dao.inserirProduto(produto);

            System.out.println("Recebido no Spark: " + descricao + " | R$ " + precoStr);

            response.type("text/html");
            if (inserido) {
                return "<h1>Sucesso!</h1><p>Produto <b>" + descricao + "</b> inserido no banco com sucesso.</p><a href='/index.html'>Voltar</a>";
            } else {
                return "<h1>Erro!</h1><p>Não foi possível salvar o produto.</p><a href='/index.html'>Voltar</a>";
            }
        });

        // Corrigi o link no console para bater com a porta 6790 que você está usando
        System.out.println("Servidor pronto! Abra: http://localhost:6790/index.html");
        System.out.print("2212112");
    }
}
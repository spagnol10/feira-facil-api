package com.aktie.feira.domain.enums;

import com.aktie.feira.utils.EnumUtil;

/**
 * @author WSpagnol
 */
public enum EnumErrorCode implements IEnum {

    // Internal errors
    CAMPO_OBRIGATORIO("001", "O campo {0} é obrigatório!", 400),
    TELEFONE_EM_USO("002", "Telefone já em uso!", 400),
    USUARIO_NAO_ENCONTRADO_FILTROS("003", "Nenhum usuário encontrado para ({0}) informado!", 404),
    CAMPO_INVALIDO("004", "{0} informado inválido!", 404),
    OBJETO_NAO_ENCONTRADO("005", "{0} não encontrado(a)!", 404),
    ERRO_NEGOCIO("006", "{0}", 422),
    OBJETO_OBRIGATORIO("007", "Necessário informar {0}.", 400),
    ERRO_LOGIN("008", "Não foi possível realizar o login. Verifique os dados informados.", 400),
    OBJETO_NAO_ENCONTRADO_FILTROS("009", "Nenhum(a) {0} encontrado(a) atráves do ({1}) informado!", 404),
    DUPLICIDADE_REGISTRO("010", "{0} já em uso!", 400),
    CREDENCIAIS_INVALIDAS("011", "Credenciais inválidas para o processo solicitado.", 400),
    PERFIL_INVALIDO("012", "Não é possível criar um usuário com o perfil selecionado.", 400),
    USUARIO_CADASTRADO_SEM_SENHA("013", "Usuário já cadastrado, realize o fluxo 'esqueci minha senha' para definir sua senha.", 400),
    LISTAGEM_NAO_ENCONTRADA("014", "Não foram encontrados registros de {0} para os filtros informados.", 400),
    PRODUTO_SEM_MOVIMENTO("015", "Movimento não encontrado. Deve existir ao menos um movimento de entrada para o produto.", 400),
    EMPRESA_INVALIDA_OPERACAO("016", "Empresa inválida para operação.", 422),
    VALOR_SUPERIOR_ZERO("017", "Valor do campo {0} deve ser maior que zero.", 422),
    ITENS_SEM_ESTOQUE("018", "Existem itens no pedido que não possuem estoque!.", 422),
    PRODUTO_SEM_ESTOQUE("019", "Produto {0} não possui estoque!", 422),
    ERRO_INTERNO("020", "Erro interno feira-fácil, contate o suporte!", 422),
    VALOR_PEDIDO_INVALIDO("021", "Pedido inválido! Valor total do pedido deve ser superior à R$ 00,00.", 422),
    TEMPLATE_NAO_ENCONTRADO("022", "Template não encontrado!", 404),
    ERRO_AO_LER_TEMPLATE("023", "Erro ao ler o template {0}!", 422),
    CODIGO_VALIDACAO_EXPIRADO("024", "Código de validação expirado!", 400),
    CODIGO_VALIDACAO_INVALIDO("025", "Código de validação inválido!", 400),
    TELEFONE_INVALIDO_CODIGO_NAO_ENVIADO("026", "Código não enviado! Revise o telefone informado.", 400),

    // External errors
    ERRO_COMUNICACAO("050", "A requisição enviada a {0} retornou com erro!", 502);

    private final String key;

    private final String erro;

    private final int httpStatus;

    private EnumErrorCode(String key, String error, int httpStatus) {
        this.key = key;
        this.erro = error;
        this.httpStatus = httpStatus;
    }

    @Override
    public String getKey() {
        return key;
    }

    public String getErro() {
        return erro;
    }

    public int getHttpStatus() {
        return httpStatus;
    }

    @Override
    public boolean containsInEnum(String key) {
        return parseByKey(key) != null;
    }

    public static EnumErrorCode parseByKey(String key) {
        return (EnumErrorCode) EnumUtil.parseByKey(EnumErrorCode.class, key);
    }

}
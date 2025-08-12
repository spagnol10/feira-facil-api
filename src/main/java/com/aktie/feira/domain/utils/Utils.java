package com.aktie.feira.domain.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class Utils {

    private static String secret = System.getenv("FEIRA_SECRET");

    @SuppressWarnings("unchecked")
    public static <T> T nvl(Object arg0, T arg1) {
        if (arg0 instanceof String) {
            String a = (String) arg0;
            if (a.trim().isEmpty()) {
                return arg1;
            }
        }
        return (T) ((arg0 == null) ? arg1 : arg0);
    }

    public static UUID getUUIDfromStr(String str) {
        try {
            return UUID.fromString(str);
        } catch (Exception e) {
            throw new AktieException(EnumErrorCode.CAMPO_INVALIDO, "UUID");
        }
    }

    public static Map<String, Object> getQueryParams(List<QueryFieldInfoVO> queryFieldInfoVO) {
        var params = ListUtil.stream(queryFieldInfoVO)
                .filter(item -> item.getFieldValue() != null)
                .collect(Collectors.toMap(
                        item -> StringUtil.replaceDot(item.getFieldName()),
                        QueryFieldInfoVO::getFieldValue));

        return params;
    }

    public static String createHql(List<QueryFieldInfoVO> queryFieldInfoVO) {
        var query = new StringBuilder();

        queryFieldInfoVO.stream().forEach(qf -> {
            var formatedFieldName = resolveSqlQuerySign(qf);

            if (StringUtil.isNullOrEmpty(query.toString())) {
                query.append(qf.getFieldName().concat(formatedFieldName));
            } else {
                query.append(" AND ".concat(qf.getFieldName().concat(formatedFieldName)));
            }
        });

        return query.toString();
    }

    private static String resolveSqlQuerySign(QueryFieldInfoVO qf) {
        boolean isList = qf.getFieldValue() instanceof List;
        String compareSign = isList ? " IN :" : " = :";

        return qf.getFieldValue() != null
                ? compareSign.concat(StringUtil.replaceDot(qf.getFieldName()))
                : " is NULL";
    }

    public static void setIfNotNullOrEmpty(Supplier<String> supplier, Consumer<String> consumer) {
        String value = supplier.get();

        if (StringUtil.isNotNullOrEmpty(value)) {
            consumer.accept(value);
        }
    }

    public static <T> void setIfNotNull(Supplier<T> supplier, Consumer<T> consumer) {
        T value = supplier.get();

        if (value != null) {
            consumer.accept(value);
        }
    }

    public static String addBasicTokenType(String token) {
        return "Basic ".concat(token);
    }

    public static String encryptData(String srt) {
        return EncryptUtil.textEncrypt(secret, srt);
    }

    public static String decryptData(String srt) {
        return EncryptUtil.textDecrypt(secret, srt);
    }

    public static List<QueryFieldInfoVO> toQueryField(Object... params) {

        List<QueryFieldInfoVO> qfList = new ArrayList<>();
        var fieldName = "";
        var isFieldName = true;

        for (Object object : params) {

            if (isFieldName) {
                fieldName = object.toString();

                isFieldName = false;

                continue;
            }

            qfList.add(new QueryFieldInfoVO(fieldName, object));

            isFieldName = true;
        }

        return qfList;
    }

    public static String loadHtmlTemplate(String path) {
        try (InputStream inputStream =
                     Thread.currentThread().getContextClassLoader().getResourceAsStream(path)) {
            if (inputStream == null) {
                throw new AktieException(EnumErrorCode.TEMPLATE_NAO_ENCONTRADO, path);
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new AktieException(EnumErrorCode.ERRO_AO_LER_TEMPLATE, path, e);
        }
    }
}

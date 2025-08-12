package com.aktie.feira.domain.utils;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.util.Locale;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class NumericUtil {

    public static BigDecimal toBigDecimal(Object val, Integer decimais) {
        if (val == null) {
            return null;
        }
        var symbols1 = new DecimalFormatSymbols(new Locale("en", "US"));
        var symbols2 = new DecimalFormatSymbols(new Locale("pt", "BR"));
        var format1 = new DecimalFormat();

        format1.setDecimalFormatSymbols(symbols1);
        format1.setParseBigDecimal(true);

        String numero = null;
        if (val instanceof String) {
            try {
                int indexPonto = ((String) val).indexOf(".");
                int indexVirgula = ((String) val).indexOf(",");
                if (indexPonto != -1 && indexPonto < indexVirgula) {
                    format1.setDecimalFormatSymbols(symbols2);
                } else if (indexPonto == -1 && indexVirgula != -1) {
                    format1.setDecimalFormatSymbols(symbols2);
                }
                format1.setParseBigDecimal(true);
                val = format1.parse((String) val);
            } catch (ParseException e) {
                e.printStackTrace();
                format1.setDecimalFormatSymbols(symbols2);
                try {
                    val = format1.parse((String) val);
                } catch (ParseException e1) {
                }
            }
        }
        if (val instanceof BigDecimal) {
            return (BigDecimal) val;
        }
        format1.setDecimalFormatSymbols(symbols1);
        format1.setGroupingUsed(false);
        format1.setMaximumFractionDigits(decimais);
        if (val instanceof Number) {
            numero = format1.format(val);
        }
        return new BigDecimal(numero);
    }

    public static Integer decimalToIntegerValue(BigDecimal value) {
        return Integer.valueOf(StringUtil.onlyNumbers(value.toString()));
    }

    /**
     * Método para parsar retornos de valores inteiros pagarme para BigDecimal
     * Ex: valor R$ 4,00 vai ser recebido como Integer 400 -> BigDecimal 4
     */
    public static BigDecimal intToBigDecimal(Integer val) {

        try {
            var fullNumber = val.toString();

            var parsedValue = BigDecimal.valueOf(Integer.parseInt(fullNumber));

            if (fullNumber.length() + 1 == val.toString().length()) {
                parsedValue = parsedValue.movePointLeft(1);
            }

            if (fullNumber.length() == val.toString().length() || fullNumber.length() >= 3) {
                parsedValue = parsedValue.movePointLeft(2);
            }

            return parsedValue;
        } catch (Exception e) {
            throw new AktieException(EnumErrorCode.ERRO_INTERNO);
        }
    }

    public static BigDecimal toBigDecimal(Object val) {
        return toBigDecimal(val, 2);
    }

    public synchronized static boolean isGreaterThanZero(Number number) {
        return isGreater(number, 0);
    }

    public synchronized static boolean isLessThanZero(Number number) {
        return isLess(number, 0);
    }

    public synchronized static boolean isGreater(Number number, Number compareTo) {
        return number != null && compareTo != null && number.doubleValue() > compareTo.doubleValue();
    }

    public synchronized static boolean isLessOrEquals(Number number, Number compareTo) {
        return number != null && number.doubleValue() <= compareTo.doubleValue();
    }

    public synchronized static boolean isLessOrEqualsZero(Number number) {
        return isLessOrEquals(number, 0);
    }

    public static Number nvl(Number number, Number replacement) {
        if (number == null) {
            return replacement;
        }
        return number;
    }

    public static Number parseInt(final String parse) {
        try {
            return Integer.parseInt(parse);
        } catch (Exception e) {
        }
        return 0;
    }

    public static boolean isNullOrZero(final Number value) {
        return value == null || value.equals(0.0);
    }


    public synchronized static boolean isLess(Number number, Number compareTo) {
        return number != null && number.doubleValue() < compareTo.doubleValue();
    }

}

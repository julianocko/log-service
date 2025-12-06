package com.mentesatuantes.domain.vo;

import com.mentesatuantes.domain.exception.LogIllegalArgumentException;
import com.mentesatuantes.domain.message.ErrorMessage;

public class NameVO {

    public static String uppercaseName(String name) {
        if (name == null) {
            throw new LogIllegalArgumentException(NameVO.class.getName(), ErrorMessage.VO_UPPER_NAME_NULL.getCode(),
                    ErrorMessage.VO_UPPER_NAME_NULL.getMessage(), ErrorMessage.VO_UPPER_NAME_NULL.getDetailMessage());
        }
        return name.toUpperCase();
    }
}

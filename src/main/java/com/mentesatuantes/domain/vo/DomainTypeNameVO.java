package com.mentesatuantes.domain.vo;

import com.mentesatuantes.domain.exception.LogIllegalArgumentException;
import com.mentesatuantes.domain.message.ErrorMessage;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Value Object representing the name of a Domain Type.
 *
 * @author Juliano Cezar Carnieletto
 */
@Slf4j
@Getter
@RequiredArgsConstructor
public class DomainTypeNameVO extends NameVO {

    private final String name;

    public static DomainTypeNameVO of(String name) throws LogIllegalArgumentException {
        if (name == null) {
            throw new LogIllegalArgumentException(NameVO.class.getName(),
                    ErrorMessage.DOMAIN_TYPE_VO_NAME_NULL.getCode(),
                    ErrorMessage.DOMAIN_TYPE_VO_NAME_NULL.getMessage(),
                    ErrorMessage.DOMAIN_TYPE_VO_NAME_NULL.getDetailMessage());
        }
        return new DomainTypeNameVO(uppercaseName(name));
    }
}

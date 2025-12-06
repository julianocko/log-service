package com.mentesatuantes.domain.vo;

import com.mentesatuantes.domain.exception.LogIllegalArgumentException;
import com.mentesatuantes.domain.message.ErrorMessage;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Value Object representing the name of a service owner.
 *
 * @author Juliano Cezar Carnieletto
 */
@Slf4j
@Getter
@RequiredArgsConstructor
public class ServiceOwnerNameVO extends NameVO {

    private final String name;

    public static ServiceOwnerNameVO of(String name) throws LogIllegalArgumentException {
        if (name == null) {
            throw new LogIllegalArgumentException(NameVO.class.getName(),
                    ErrorMessage.SERVICE_OWNER_VO_NAME_NULL.getCode(),
                    ErrorMessage.SERVICE_OWNER_VO_NAME_NULL.getMessage(),
                    ErrorMessage.SERVICE_OWNER_VO_NAME_NULL.getDetailMessage());
        }
        return new ServiceOwnerNameVO(uppercaseName(name));
    }
}

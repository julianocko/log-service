package com.mentesatuantes.domain.repository;

import com.mentesatuantes.domain.entity.Log;
import com.mentesatuantes.domain.exception.LogException;

/**
 * Repository interface for inserting log entries.
 *
 * @author Juliano Cezar Carnieletto
 */
public interface InsertLog {
    void insert(Log log) throws LogException;
}

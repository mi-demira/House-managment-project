package org.example.util;


import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.validation.Validation;
import jakarta.validation.ValidatorFactory;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;

import java.util.HashMap;
import java.util.Map;

public final class HibernateUtil {

    //създава валидатор при стартиране - казва да не търси jakarta.el(имах проблем с това)
    private static final ValidatorFactory VALIDATOR_FACTORY = Validation.byDefaultProvider()
            .configure()
            .messageInterpolator(new ParameterMessageInterpolator())
            .buildValidatorFactory();

    //валидация и и връзка към мybd тръгват синхронно
    private static final EntityManagerFactory ENTITY_MANAGER_FACTORY = buildEntityManagerFactory();

    //забранява да се прави обект
    private HibernateUtil() {}


    private static EntityManagerFactory buildEntityManagerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put("jakarta.persistence.validation.factory", VALIDATOR_FACTORY);
        return Persistence.createEntityManagerFactory("HouseManagementPU", props);
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        return ENTITY_MANAGER_FACTORY;
    }

    public static ValidatorFactory getValidatorFactory() {
        return VALIDATOR_FACTORY;
    }

    //спира връзката и валидатора
    public static void shutdown() {
        if (ENTITY_MANAGER_FACTORY.isOpen()) {
            ENTITY_MANAGER_FACTORY.close();
        }
        VALIDATOR_FACTORY.close();
    }
}
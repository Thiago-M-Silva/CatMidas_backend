package com.example.catalogo;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModularityTests {

    @Test
    void verifiesModularStructure() {
        ApplicationModules modules = ApplicationModules.of(CatalogoApplication.class);
        modules.forEach(System.out::println);
        modules.verify();
    }
}

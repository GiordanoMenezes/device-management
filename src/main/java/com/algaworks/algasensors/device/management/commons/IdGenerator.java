package com.algaworks.algasensors.device.management.commons;


import io.hypersistence.tsid.TSID;

public class IdGenerator {

    private static final TSID.Factory tsidFactory = TSID.Factory.builder().build();

    private IdGenerator() {
    }

    // Defina as variáveis de ambiente TSID_NODE e TSID_NODE_COUNT de forma a usá-las na geração do TSID.
    public static TSID generateTSID() {
        return tsidFactory.generate();
    }
}

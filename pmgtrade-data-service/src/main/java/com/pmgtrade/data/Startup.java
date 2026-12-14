package com.pmgtrade.data;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class Startup implements ApplicationRunner{

    private final DataSyncService dataSyncService;

    public Startup(DataSyncService dataSyncService) {
        this.dataSyncService = dataSyncService;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("PMGTrade Data Service is starting up...");
        dataSyncService.syncData();
    }
}
package com.kifer.hexagonal.config;

import com.kifer.hexagonal.adapters.out.FindAddressByZipCodeAdapter;
import com.kifer.hexagonal.adapters.out.InsertCustomerAdapter;
import com.kifer.hexagonal.application.core.usecase.InsertCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InsertCustomerConfig {

    @Bean
    public InsertCustomerUseCase insertCustomerUseCase(FindAddressByZipCodeAdapter findAddressByZipCodeAdapter,
                                                       InsertCustomerAdapter insertCustomerAdapter){
        return new InsertCustomerUseCase(findAddressByZipCodeAdapter,insertCustomerAdapter);
    }
}

package com.Practice.App.Dao.Routing;

import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableTransactionManagement
public class DataSourceConfig {

    @Bean
    public DataSource dataSource(ShardProperties shardProperties) {

        Map<Object, Object> targetDataSources = new HashMap<>();

        // Create DataSources dynamically
        for (Map.Entry<DbType, DataSourceProperties> entry :
                shardProperties.getDatasources().entrySet()) {

            DbType dbType = entry.getKey();
            DataSourceProperties props = entry.getValue();

            DataSource dataSource = DataSourceBuilder.create()
                    .url(props.getUrl())
                    .username(props.getUsername())
                    .password(props.getPassword())
                    .driverClassName(props.getDriverClassName())
                    .build();

            targetDataSources.put(dbType, dataSource);
        }

        RoutingDataSource routingDataSource = new RoutingDataSource();
        routingDataSource.setTargetDataSources(targetDataSources);

        // Optional: set first one as default
        routingDataSource.setDefaultTargetDataSource(
                targetDataSources.values().iterator().next()
        );

        routingDataSource.afterPropertiesSet();

        return routingDataSource;
    }
}


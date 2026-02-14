package com.Practice.App.Dao.Routing;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
@ConfigurationProperties(prefix = "sharding")
public class ShardProperties {

    private Map<String, DbType> mappings;

    private Map<DbType, DataSourceProperties> datasources;

    public Map<String, DbType> getMappings() {
        return mappings;
    }

    public void setMappings(Map<String, DbType> mappings) {
        this.mappings = mappings;
    }

    public Map<DbType, DataSourceProperties> getDatasources() {
        return datasources;
    }

    public void setDatasources(Map<DbType, DataSourceProperties> datasources) {
        this.datasources = datasources;
    }
}


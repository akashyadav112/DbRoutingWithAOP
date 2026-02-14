package com.Practice.App.Dao.Routing;

public class DataSourceContextHolder {

    private static final ThreadLocal<DbType> CONTEXT = new ThreadLocal<>();

    public static void set(DbType key) {
        CONTEXT.set(key);
    }

    public static DbType get() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }
}

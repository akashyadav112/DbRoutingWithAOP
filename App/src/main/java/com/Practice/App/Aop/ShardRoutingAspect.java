package com.Practice.App.Aop;

import com.Practice.App.Dao.Routing.DataSourceContextHolder;
import com.Practice.App.Dao.Routing.DbType;
import com.Practice.App.Dao.Routing.ShardProperties;
import com.Practice.App.Exception.StateCodeNotFoundException;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class ShardRoutingAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(ShardRoutingAspect.class);

    private final ShardProperties shardProperties;

    @Around("@annotation(routeByStateCd)")
    public Object route(ProceedingJoinPoint joinPoint,
                        RouteByStateCd routeByStateCd) throws Throwable {
        try {
            String stateCd = getStateCdFromMethodArguments(joinPoint, routeByStateCd);
            if(null == stateCd){
                throw new StateCodeNotFoundException("state does not exist, kindly try with correct state code .");
            }
            DbType dbType = shardProperties.getMappings().get(stateCd);
            if (dbType == null) {
                throw new StateCodeNotFoundException("No shard mapping found");
            }
            LOGGER.debug("Shard selected is {}", dbType.toString());
            DataSourceContextHolder.set(dbType);

            return joinPoint.proceed();
        } finally {
            DataSourceContextHolder.clear();
        }
    }

    private String getStateCdFromMethodArguments(ProceedingJoinPoint joinPoint,
                                                 RouteByStateCd routeByStateCd){
        Object[] args = joinPoint.getArgs();
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String[] parameterNames = signature.getParameterNames();
        String stateCd = null;
        for (int i = 0; i < parameterNames.length; i++) {
            if (parameterNames[i].equals(routeByStateCd.param())) {
                stateCd = (String) args[i];
                break;
            }
        }
        return stateCd;
    }
}

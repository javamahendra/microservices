package com.app.filters;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.GatewayFilterFactory;
import org.springframework.stereotype.Component;

@Component
public class CustomHeaderFilter implements GatewayFilterFactory<CustomHeaderFilter.Config> {

    public static class Config {
        private String headerName;
        private String headerValue;

        public Config(String headerName, String headerValue) {
            this.headerName = headerName;
            this.headerValue = headerValue;
        }
        public void setHeaderValue(String headerValue) {
            this.headerValue = headerValue;
        }

        public void setHeaderName(String headerName) {
            this.headerName = headerName;
        }



        public String getHeaderName() {
            return headerName;
        }

        public String getHeaderValue() {
            return headerValue;
        }
// getters and setters

    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            exchange.getRequest()
                    .mutate()
                    .header(config.getHeaderName(), config.getHeaderValue())
                    .build();
            return chain.filter(exchange);
        };
    }

    @Override
    public Class<Config> getConfigClass() {
        return Config.class;
    }

    @Override
    public String name() {
        return "CustomHeaderFilter";
    }
}


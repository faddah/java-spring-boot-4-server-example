package org.faddah.faddahdemo;

import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class AppConfig {

    static class AppBeanRegister implements BeanRegistrar {

        @Override
        public void register(BeanRegistry registry, Environment env) {
            String smsSender = env.getProperty("sms.sender");
            switch (smsSender) {
                case "Twillio":
                    registry.registerBean(TwillioSmsSender.class);
                    break;
                case "WhatsApp":
                    registry.registerBean(WhatsAppSmsSender.class);
                    break;
                case null:
                default:
                    break;
            };
        }
    }
}

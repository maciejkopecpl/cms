package pl.maciejkopec.cms.configuration;

import graphql.schema.idl.NaturalEnumValuesProvider;
import graphql.schema.idl.RuntimeWiring;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pl.maciejkopec.cms.domain.ModuleType;

@Configuration
public class JacksonConfiguration {

  @Bean
  public RuntimeWiring.Builder runtimeWiring() {
    final NaturalEnumValuesProvider<ModuleType> moduleValues =
        new NaturalEnumValuesProvider<>(ModuleType.class);

    return RuntimeWiring.newRuntimeWiring()
        .type("ModuleType", typeWiring -> typeWiring.enumValues(moduleValues));
  }
}

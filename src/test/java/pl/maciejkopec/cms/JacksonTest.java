package pl.maciejkopec.cms;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.maciejkopec.cms.data.MailTestData;
import pl.maciejkopec.cms.domain.ModuleType;
import pl.maciejkopec.cms.dto.Mail;
import pl.maciejkopec.cms.dto.Module;
import tools.jackson.databind.json.JsonMapper;

@ExtendWith(MockitoExtension.class)
public class JacksonTest {

  private JsonMapper objectMapper;

  @BeforeEach
  void setUp() {
    objectMapper = JsonMapper.builder().build();
  }

  @Test
  void shouldSupportRecord() {
    final var mail = MailTestData.valid();
    final var result = objectMapper.writeValueAsString(mail);

    assertThat(result).isEqualToIgnoringWhitespace(
        """
              {
                  "from": "from@mail.com",
                  "name": "Name",
                  "message": "Message",
                  "token": "token"
              }
            """
    );

    assertThat(objectMapper.readValue(result, Mail.class)).isEqualTo(mail);
  }

  @Test
  public void testSerialization() {
    final Module module = Module.builder()
            .id("test")
            .type(ModuleType.CONTACT_FORM)
            .data("{\"latitude\": 37.774929, \"longitude\": -122.419418}")
            .build();
    final String serialized = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(module);

    final String expectedJson = """
            {
              "id" : "test",
              "type" : "CONTACT_FORM",
              "title" : null,
              "data" : "{\\"latitude\\": 37.774929, \\"longitude\\": -122.419418}",
              "order" : 0
            }
            """;

    assertThat(objectMapper.readTree(serialized)).isEqualTo(objectMapper.readTree(expectedJson));

    final Module moduleDto = objectMapper.readValue(expectedJson, Module.class);

    assertThat(moduleDto).isEqualTo(module);
  }

}

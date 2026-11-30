package pl.maciejkopec.cms.dto.graphql;

import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;
import pl.maciejkopec.cms.dto.Module;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class UpdateModulePayload {
  String id;
  Module module;
  Status status;
}

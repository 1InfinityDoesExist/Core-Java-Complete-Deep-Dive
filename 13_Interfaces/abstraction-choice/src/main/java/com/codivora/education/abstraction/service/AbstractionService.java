package com.codivora.education.abstraction.service;

import com.codivora.education.abstraction.domain.DeliveryOutcome;
import com.codivora.education.abstraction.domain.EmailChannel;
import com.codivora.education.abstraction.dto.AbstractionView;
import com.codivora.education.abstraction.dto.CapabilityRow;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AbstractionService {
  public AbstractionView demonstrate(String message) {
    EmailChannel channel = new EmailChannel();
    DeliveryOutcome outcome = channel.send(message);
    return new AbstractionView(
        outcome,
        channel.backoffSchedule(outcome.attempts()),
        channel.trace("send"),
        comparison(),
        "reach for an abstract class when subclasses share state or a template method;"
            + " reach for an interface to publish a capability many unrelated types can adopt");
  }

  private List<CapabilityRow> comparison() {
    return List.of(
        new CapabilityRow("instance fields and mutable state", true, false),
        new CapabilityRow("constructor with initialization", true, false),
        new CapabilityRow("protected members", true, false),
        new CapabilityRow("default (inherited) method bodies", true, true),
        new CapabilityRow("static helper methods", true, true),
        new CapabilityRow("private helper methods", true, true),
        new CapabilityRow("a type can inherit many of these", false, true));
  }
}

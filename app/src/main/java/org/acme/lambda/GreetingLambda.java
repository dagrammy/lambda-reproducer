package org.acme.lambda;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import org.acme.lib.AbstractRequestHandler;

@ApplicationScoped
@Named("GreetingLambda")
public class GreetingLambda extends AbstractRequestHandler<Person, String> {

  public String getName(Person input) {
    return "Hello " + input.getName();
  }

}

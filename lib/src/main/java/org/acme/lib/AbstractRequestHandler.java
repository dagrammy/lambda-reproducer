package org.acme.lib;


import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

public abstract class AbstractRequestHandler<T, R> implements RequestHandler<T, R> {

  @Override
  public R handleRequest(T input, Context context) {
    return getName(input);
  }

  public abstract R getName(T input);

}

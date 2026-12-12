package com.codivora.education.dispatch.domain;

import java.util.ArrayList;
import java.util.List;

public final class DispatchSample {
  public int viaInterface(List<String> values) {
    return values.size();
  }

  public int viaClass(ArrayList<String> values) {
    return values.size();
  }

  public int mixed(ArrayList<String> values) {
    List<String> asInterface = values;
    return values.size() + asInterface.size();
  }
}

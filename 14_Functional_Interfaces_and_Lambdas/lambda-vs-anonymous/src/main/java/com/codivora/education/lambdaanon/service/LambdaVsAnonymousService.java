package com.codivora.education.lambdaanon.service;

import com.codivora.education.lambdaanon.dto.InstanceView;
import com.codivora.education.lambdaanon.dto.LambdaAnonymousView;
import java.util.List;
import java.util.function.Supplier;
import org.springframework.stereotype.Service;

@Service
public class LambdaVsAnonymousService {
  public LambdaAnonymousView compare() {
    boolean capturingReused = capturing("ping") == capturing("ping");
    return new LambdaAnonymousView(
        lambda().get(),
        List.of(
            describe("non-capturing lambda", lambda(), lambda() == lambda()),
            describe("anonymous class", anonymous(), anonymous() == anonymous()),
            describe("capturing lambda", capturing("ping"), capturingReused)),
        "a lambda is linked by invokedynamic through LambdaMetafactory: no separate class file is"
            + " emitted and a non-capturing lambda is reused as a singleton; an anonymous class"
            + " compiles to its own $1 class file and allocates a fresh instance every time");
  }

  private InstanceView describe(String kind, Supplier<String> instance, boolean reused) {
    Class<?> type = instance.getClass();
    return new InstanceView(
        kind,
        type.getName(),
        type.isHidden(),
        type.isSynthetic(),
        type.isAnonymousClass(),
        hasClassFileOnDisk(type),
        reused);
  }

  private boolean hasClassFileOnDisk(Class<?> type) {
    ClassLoader loader = type.getClassLoader();
    if (loader == null) {
      return false;
    }
    return loader.getResource(type.getName().replace('.', '/') + ".class") != null;
  }

  private Supplier<String> lambda() {
    return () -> "ping";
  }

  private Supplier<String> anonymous() {
    return new Supplier<>() {
      @Override
      public String get() {
        return "ping";
      }
    };
  }

  private Supplier<String> capturing(String value) {
    return () -> value;
  }
}

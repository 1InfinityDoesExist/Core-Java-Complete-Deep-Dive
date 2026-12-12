package com.codivora.education.nestmates.service;

import com.codivora.education.nestmates.domain.NestFamily;
import com.codivora.education.nestmates.dto.InnerStaticView;
import com.codivora.education.nestmates.dto.NestView;
import com.codivora.education.nestmates.dto.PrivateAccessView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class NestmateService {
  public NestView nest() {
    List<String> members =
        Arrays.stream(NestFamily.class.getNestMembers()).map(Class::getName).sorted().toList();
    return new NestView(
        NestFamily.class.getNestHost().getName(),
        members,
        NestFamily.Inner.class.isNestmateOf(NestFamily.class),
        NestFamily.StaticNested.class.isNestmateOf(NestFamily.class),
        "the top-level class is the nest host, and every nested class records it through the "
            + "NestHost and NestMembers class-file attributes introduced by JEP 181");
  }

  public PrivateAccessView privateAccess() {
    NestFamily family = new NestFamily("nest-secret");
    String innerRead = family.newInner().readOuterSecret();
    List<String> bridges =
        Arrays.stream(NestFamily.class.getDeclaredMethods())
            .map(Method::getName)
            .filter(name -> name.startsWith("access$"))
            .sorted()
            .toList();
    return new PrivateAccessView(
        innerRead,
        bridges,
        bridges.isEmpty(),
        "the inner class reads the outer private field directly; since JEP 181 (Java 11) "
            + "nestmates access each other's private members without synthetic access$ bridges");
  }

  public InnerStaticView innerStatics() {
    List<String> staticFields =
        Arrays.stream(NestFamily.Inner.class.getDeclaredFields())
            .filter(field -> Modifier.isStatic(field.getModifiers()))
            .map(Field::getName)
            .sorted()
            .toList();
    boolean nonStaticInner =
        NestFamily.Inner.class.isMemberClass()
            && !Modifier.isStatic(NestFamily.Inner.class.getModifiers());
    return new InnerStaticView(
        NestFamily.Inner.class.getName(),
        nonStaticInner,
        staticFields,
        NestFamily.Inner.LABEL,
        "a non-static inner class may declare static members since Java 16 (JEP 395); before "
            + "that it could hold only static final compile-time constants");
  }
}

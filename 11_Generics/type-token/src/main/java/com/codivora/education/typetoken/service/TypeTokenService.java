package com.codivora.education.typetoken.service;

import com.codivora.education.typetoken.domain.TypeReference;
import com.codivora.education.typetoken.dto.SimpleTokenView;
import com.codivora.education.typetoken.dto.TypeTokenView;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TypeTokenService {
  public SimpleTokenView simpleToken() {
    List<Object> mixed = List.of("keep", 1, "text", 2.0, "again");
    List<String> matched = collectOfType(mixed, String.class);
    return new SimpleTokenView(
        String.class.getTypeName(),
        matched,
        mixed.size() - matched.size(),
        "a Class<T> token carries the type at runtime, so isInstance and cast recover it; "
            + "this simple form cannot express List<String>, which is why a super-type token "
            + "is needed for parameterized types");
  }

  private static <T> List<T> collectOfType(List<?> values, Class<T> token) {
    return values.stream().filter(token::isInstance).map(token::cast).toList();
  }

  public TypeTokenView inspect() {
    TypeReference<List<String>> reference = new TypeReference<>() {};
    Type recovered = reference.getType();
    ParameterizedType parameterized = (ParameterizedType) recovered;
    List<String> arguments =
        Arrays.stream(parameterized.getActualTypeArguments()).map(Type::getTypeName).toList();
    return new TypeTokenView(
        String.class.getTypeName(),
        recovered.getTypeName(),
        parameterized.getRawType().getTypeName(),
        arguments,
        reference.getClass().isAnonymousClass(),
        "anonymous superclass Signature metadata preserves List<String>");
  }
}

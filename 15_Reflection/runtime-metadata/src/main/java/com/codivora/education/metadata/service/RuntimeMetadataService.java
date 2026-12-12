package com.codivora.education.metadata.service;

import com.codivora.education.metadata.domain.CatalogEntry;
import com.codivora.education.metadata.domain.ClassTag;
import com.codivora.education.metadata.domain.RuntimeTag;
import com.codivora.education.metadata.dto.AccessCheck;
import com.codivora.education.metadata.dto.GenericTypeView;
import com.codivora.education.metadata.dto.MetadataView;
import com.codivora.education.metadata.dto.RetentionView;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RuntimeMetadataService {
  public MetadataView describe() {
    return new MetadataView(generics(), retention(), access(), note());
  }

  private List<GenericTypeView> generics() {
    try {
      Type indexType = CatalogEntry.class.getDeclaredField("index").getGenericType();
      Type rolesType = CatalogEntry.class.getMethod("roles").getGenericReturnType();
      return List.of(view("field index", indexType), view("method roles() return", rolesType));
    } catch (NoSuchFieldException | NoSuchMethodException exception) {
      throw new IllegalStateException(exception);
    }
  }

  private GenericTypeView view(String member, Type type) {
    if (type instanceof ParameterizedType parameterized) {
      List<String> arguments =
          Arrays.stream(parameterized.getActualTypeArguments()).map(Type::getTypeName).toList();
      return new GenericTypeView(member, parameterized.getRawType().getTypeName(), arguments);
    }
    return new GenericTypeView(member, type.getTypeName(), List.of());
  }

  private RetentionView retention() {
    RuntimeTag runtimeTag = CatalogEntry.class.getAnnotation(RuntimeTag.class);
    ClassTag classTag = CatalogEntry.class.getAnnotation(ClassTag.class);
    return new RetentionView(
        runtimeTag != null,
        runtimeTag == null ? null : runtimeTag.value(),
        classTag != null,
        "RUNTIME annotations are readable through reflection; CLASS annotations live in the class"
            + " file but are dropped by the class loader, and SOURCE annotations never reach"
            + " bytecode at all");
  }

  private List<AccessCheck> access() {
    return List.of(ownField(), jdkInternalField());
  }

  private AccessCheck ownField() {
    try {
      CatalogEntry entry = new CatalogEntry();
      Field secret = CatalogEntry.class.getDeclaredField("secret");
      boolean before = secret.canAccess(entry);
      boolean granted = secret.trySetAccessible();
      boolean after = secret.canAccess(entry);
      return new AccessCheck("CatalogEntry#secret", before, granted, after);
    } catch (NoSuchFieldException exception) {
      throw new IllegalStateException(exception);
    }
  }

  private AccessCheck jdkInternalField() {
    try {
      Field value = Integer.class.getDeclaredField("value");
      boolean before = value.canAccess(7);
      boolean granted = value.trySetAccessible();
      boolean after = value.canAccess(7);
      return new AccessCheck("java.lang.Integer#value", before, granted, after);
    } catch (NoSuchFieldException exception) {
      throw new IllegalStateException(exception);
    }
  }

  private String note() {
    return "erasure removes generics from instances but signatures survive, so getGenericType"
        + " rebuilds them; trySetAccessible returns false instead of throwing when the module"
        + " system guards a package such as java.lang inside java.base";
  }
}

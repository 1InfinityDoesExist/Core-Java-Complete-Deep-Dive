package com.codivora.education.dispatch.service;

import com.codivora.education.dispatch.domain.DispatchSample;
import com.codivora.education.dispatch.dto.DispatchView;
import com.codivora.education.dispatch.dto.MethodDispatch;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.springframework.asm.ClassReader;
import org.springframework.asm.ClassVisitor;
import org.springframework.asm.MethodVisitor;
import org.springframework.asm.Opcodes;
import org.springframework.stereotype.Service;

@Service
public class DispatchService {
  public DispatchView inspect() {
    List<MethodDispatch> bytecode = readInstructionCounts();
    List<String> values = List.of("a", "b", "c");
    DispatchSample sample = new DispatchSample();
    return new DispatchView(
        bytecode,
        sample.viaInterface(values),
        sample.viaClass(new ArrayList<>(values)),
        "the static type of the reference chooses the opcode: an interface-typed call compiles to"
            + " invokeinterface (resolved by searching the itable) while a class-typed call"
            + " compiles to invokevirtual (a fixed vtable index); both reach the same method");
  }

  private List<MethodDispatch> readInstructionCounts() {
    List<MethodDispatch> result = new ArrayList<>();
    ClassVisitor visitor =
        new ClassVisitor(Opcodes.ASM9) {
          @Override
          public MethodVisitor visitMethod(
              int access, String name, String descriptor, String signature, String[] exceptions) {
            if ("<init>".equals(name)) {
              return null;
            }
            int[] tally = new int[2];
            return new MethodVisitor(Opcodes.ASM9) {
              @Override
              public void visitMethodInsn(
                  int opcode, String owner, String method, String desc, boolean isInterface) {
                if (opcode == Opcodes.INVOKEINTERFACE) {
                  tally[0]++;
                } else if (opcode == Opcodes.INVOKEVIRTUAL) {
                  tally[1]++;
                }
              }

              @Override
              public void visitEnd() {
                result.add(new MethodDispatch(name, tally[0], tally[1]));
              }
            };
          }
        };
    new ClassReader(readClassBytes()).accept(visitor, ClassReader.SKIP_FRAMES);
    result.sort(Comparator.comparing(MethodDispatch::method));
    return result;
  }

  private byte[] readClassBytes() {
    String resource = DispatchSample.class.getName().replace('.', '/') + ".class";
    try (InputStream in = DispatchSample.class.getClassLoader().getResourceAsStream(resource)) {
      if (in == null) {
        throw new IllegalStateException("class bytes not found on the classpath: " + resource);
      }
      return in.readAllBytes();
    } catch (IOException exception) {
      throw new UncheckedIOException(exception);
    }
  }
}

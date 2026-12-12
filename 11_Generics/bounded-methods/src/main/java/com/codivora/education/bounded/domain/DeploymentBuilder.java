package com.codivora.education.bounded.domain;

public final class DeploymentBuilder extends FluentBuilder<DeploymentBuilder> {
  @Override
  protected DeploymentBuilder self() {
    return this;
  }

  public DeploymentBuilder image(String image) {
    return step("image=" + image);
  }

  public DeploymentBuilder replicas(int replicas) {
    return step("replicas=" + replicas);
  }
}

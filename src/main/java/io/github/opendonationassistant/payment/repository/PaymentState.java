package io.github.opendonationassistant.payment.repository;

import java.util.Objects;

public sealed interface PaymentState {
  PaymentData data();

  PaymentStatus status();

  boolean isTerminal();

  static PaymentState from(PaymentData data) {
    Objects.requireNonNull(data, "data");
    return switch (PaymentStatus.from(data.status())) {
      case INITED -> new Inited(data);
      case COMPLETED -> new Completed(data);
      case FAILED -> new Failed(data);
    };
  }

  record Inited(PaymentData data) implements PaymentState {
    public Inited {
      Objects.requireNonNull(data, "data");
    }

    @Override
    public PaymentStatus status() {
      return PaymentStatus.INITED;
    }

    @Override
    public boolean isTerminal() {
      return false;
    }
  }

  record Completed(PaymentData data) implements PaymentState {
    public Completed {
      Objects.requireNonNull(data, "data");
    }

    @Override
    public PaymentStatus status() {
      return PaymentStatus.COMPLETED;
    }

    @Override
    public boolean isTerminal() {
      return true;
    }
  }

  record Failed(PaymentData data) implements PaymentState {
    public Failed {
      Objects.requireNonNull(data, "data");
    }

    @Override
    public PaymentStatus status() {
      return PaymentStatus.FAILED;
    }

    @Override
    public boolean isTerminal() {
      return true;
    }
  }
}

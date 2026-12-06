// SdkTracerProvider·SdkLoggerProvider를 한 OpenTelemetry SDK에 묶어 trace·log export가 동작하도록 한다.
package com.hanatour.anymeal;

import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.context.propagation.ContextPropagators;
import io.opentelemetry.instrumentation.logback.appender.v1_0.OpenTelemetryAppender;
import io.opentelemetry.sdk.OpenTelemetrySdk;
import io.opentelemetry.sdk.logs.SdkLoggerProvider;
import io.opentelemetry.sdk.metrics.SdkMeterProvider;
import io.opentelemetry.sdk.trace.SdkTracerProvider;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
class AnyMealOpenTelemetryConfiguration {

  @Bean
  @Primary
  OpenTelemetry openTelemetry(
      SdkTracerProvider tracerProvider,
      ObjectProvider<SdkLoggerProvider> loggerProvider,
      ObjectProvider<SdkMeterProvider> meterProvider,
      ObjectProvider<ContextPropagators> propagators) {
    var builder = OpenTelemetrySdk.builder().setTracerProvider(tracerProvider);
    loggerProvider.ifAvailable(builder::setLoggerProvider);
    meterProvider.ifAvailable(builder::setMeterProvider);
    propagators.ifAvailable(builder::setPropagators);
    OpenTelemetrySdk sdk = builder.build();
    OpenTelemetryAppender.install(sdk);
    return sdk;
  }
}
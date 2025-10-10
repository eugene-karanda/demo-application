package com.sp.demo;

import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpClientOptions;
import io.vertx.junit5.VertxExtension;
import io.vertx.rxjava3.core.Vertx;
import io.vertx.rxjava3.core.http.HttpClientRequest;
import io.vertx.rxjava3.core.http.HttpClientResponse;
import org.assertj.core.api.WithAssertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(VertxExtension.class)
class MainVerticleTest implements WithAssertions {

  @Test
  void shouldReturnHelloWorld(Vertx vertx) {
    // given
    vertx.deployVerticle(new MainVerticle())
      .blockingSubscribe();

    // when
    var clientOptions = new HttpClientOptions()
      .setDefaultPort(8080);

    var observer = vertx.createHttpClient(clientOptions)
      .rxRequest()
      .flatMap(HttpClientRequest::rxSend)
      .flatMap(HttpClientResponse::rxBody)
      .test();

    observer.awaitCount(1);
    assertThat(observer.values())
      .containsExactly(Buffer.buffer("Hello World!"));
  }
}

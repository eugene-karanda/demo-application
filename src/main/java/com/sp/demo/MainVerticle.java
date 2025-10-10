package com.sp.demo;

import io.reactivex.rxjava3.core.Completable;
import io.vertx.rxjava3.core.AbstractVerticle;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SuppressWarnings("unused")
public class MainVerticle extends AbstractVerticle {

  @Override
  public Completable rxStart() {
    var httpServer = vertx.createHttpServer();

    httpServer.requestHandler(request ->
      request.response()
        .rxEnd("Hello World!")
        .subscribe());

    return httpServer.rxListen(8080)
      .doOnSuccess(_ -> log.info("Listening on port {}", httpServer.actualPort()))
      .ignoreElement();
  }
}

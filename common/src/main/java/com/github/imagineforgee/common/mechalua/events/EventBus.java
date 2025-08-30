package com.github.imagineforgee.common.mechalua.events;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public class EventBus {

    private final ConcurrentHashMap<Class<?>, Sinks.Many<?>> sinks = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    private <T> Sinks.Many<T> getSink(Class<T> type) {
        return (Sinks.Many<T>) sinks.computeIfAbsent(type, __ ->
                Sinks.many().multicast().onBackpressureBuffer()
        );
    }

    public <T> void publish(T event) {
        getSink((Class<T>) event.getClass()).tryEmitNext(event);
    }

    public <T> void subscribe(Class<T> type, Consumer<T> handler) {
        Sinks.Many<T> sink = getSink(type);
        sink.asFlux().subscribe(handler);
    }

    public <T> Flux<T> stream(Class<T> type) {
        return getSink(type).asFlux();
    }
}

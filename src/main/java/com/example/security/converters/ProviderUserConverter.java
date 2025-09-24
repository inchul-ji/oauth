package com.example.security.converters;

public interface ProviderUserConverter<T, R> {
    R convert(T t);
}

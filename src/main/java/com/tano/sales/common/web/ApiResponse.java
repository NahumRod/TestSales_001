package com.tano.sales.common.web;

public record ApiResponse<T>(T data, Meta meta) {

  public static <T> ApiResponse<T> single(T data) {
    return new ApiResponse<>(data, new Meta(0, 1, 1));
  }

  public static <E> ApiResponse<java.util.List<E>> list(java.util.List<E> data) {
    return new ApiResponse<>(data, new Meta(0, data.size(), data.size()));
  }

  public record Meta(int page, int size, int total) {}
}

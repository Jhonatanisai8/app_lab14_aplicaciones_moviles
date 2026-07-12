package com.example.cuentacuy.api;

import com.example.cuentacuy.model.Cuy;

import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface CuyAPI {

    @GET("cuyes.json")
    Call<Map<String, Cuy>> find();

    @POST("cuyes.json")
    Call<Cuy> addCuy(@Body Cuy cuy);
}

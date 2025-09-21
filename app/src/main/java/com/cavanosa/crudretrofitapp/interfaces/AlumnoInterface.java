package com.cavanosa.crudretrofitapp.interfaces;

import com.cavanosa.crudretrofitapp.dto.AlumnoDto;
import com.cavanosa.crudretrofitapp.dto.ProductDto;
import com.cavanosa.crudretrofitapp.model.Alumno;
import com.cavanosa.crudretrofitapp.model.Product;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface AlumnoInterface {


    @GET("alumnos")
    Call<List<Alumno>> getAll();

    @GET("alumnos/{id}")
    Call<Alumno> getOne(@Path("id") int id);

    @POST("alumnos")
    Call<Alumno> create(@Body AlumnoDto dto);

    @PUT("alumnos/{id}")
    Call<Alumno> edit(@Path("id") int id, @Body AlumnoDto dto);

    @DELETE("alumnos/{id}")
    Call<Product> delete(@Path("id") int id);



}

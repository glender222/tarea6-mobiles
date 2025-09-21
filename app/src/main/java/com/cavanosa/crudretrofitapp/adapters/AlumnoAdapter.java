package com.cavanosa.crudretrofitapp.adapters;

import android.widget.BaseAdapter;

import com.cavanosa.crudretrofitapp.model.Alumno;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.cavanosa.crudretrofitapp.R;

import java.util.List;


public class AlumnoAdapter extends BaseAdapter {


    private List<Alumno> alumnos;
    private Context context;

    public AlumnoAdapter(List<Alumno> alumnos, Context context) {
        this.alumnos = alumnos;
        this.context = context;
    }

    @Override
    public int getCount() { return alumnos.size(); }

    @Override
    public Object getItem(int i) { return alumnos.get(i); }

    @Override
    public long getItemId(int i) { return i; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_alumno, parent, false);
        }

        Alumno alumno = alumnos.get(position);

        TextView nombreTxt = convertView.findViewById(R.id.nombreTxt);
        TextView edadTxt = convertView.findViewById(R.id.edadTxt);

        nombreTxt.setText(alumno.getNombre() + " " + alumno.getApellido());
        edadTxt.setText("Edad: " + alumno.getEdad());

        return convertView;
    }


}

package com.compo.devops_newproject;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class order_calcolater extends AppCompatActivity {
    static  final  double DELIVARY_PRICE=5.0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_order_calcolater);


    }

     static  double total(double soubtotal){
        if (soubtotal==0){
            return 0;
        }

    return  DELIVARY_PRICE;
    }
}
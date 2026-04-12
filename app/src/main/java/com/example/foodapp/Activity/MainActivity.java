package com.example.foodapp.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;

import com.example.foodapp.Adapter.CategoryAdapter;
import com.example.foodapp.Adapter.FastDeliveryAdapter;
import com.example.foodapp.Domain.CategoryDomin;
import com.example.foodapp.Domain.FastDeliveryDomin;
import com.example.foodapp.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RecyclerView.Adapter adapter,adapter2;
    private RecyclerView recyclerViewCategory,recyclerViewfastList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        
        recyclerViewCategory();
        recyclerViewfastList();
    }

    private void recyclerViewfastList() {
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false);
        recyclerViewfastList=findViewById(R.id.view1);
        recyclerViewfastList.setLayoutManager(linearLayoutManager);

        ArrayList<FastDeliveryDomin> fastDeliveryDomins=new ArrayList<>();
        fastDeliveryDomins.add(new FastDeliveryDomin("Чизбургер","fast_1",9.0,20));
        fastDeliveryDomins.add(new FastDeliveryDomin("Пицца пеппероин","fast_2",8.1,16));
        fastDeliveryDomins.add(new FastDeliveryDomin("Овощная пицца","fast_3",9.5,16));

        adapter2 = new FastDeliveryAdapter(fastDeliveryDomins);
        recyclerViewfastList.setAdapter(adapter2);

    }

    private void recyclerViewCategory() {
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false);
        recyclerViewCategory=findViewById(R.id.view2);
        recyclerViewCategory.setLayoutManager(linearLayoutManager);

        ArrayList<CategoryDomin> categoryList=new ArrayList<>();
        categoryList.add(new CategoryDomin("Пицца","cat_1"));
        categoryList.add(new CategoryDomin("Гамбургер","cat_2"));
        categoryList.add(new CategoryDomin("Chicken","cat_3"));
        categoryList.add(new CategoryDomin("Хотдог","cat_4"));

        adapter=new CategoryAdapter(categoryList);
        recyclerViewCategory.setAdapter(adapter);
    }
}
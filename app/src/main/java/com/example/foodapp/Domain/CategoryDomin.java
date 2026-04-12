package com.example.foodapp.Domain;

import android.icu.text.CaseMap;

public class CategoryDomin {

    String title;
    String pic;


    public CategoryDomin(String title,String pic){
        this.title = title;
        this.pic = pic;

    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public String getPic() {
        return pic;
    }

    public void setPic(String title) {
        this.title = title;
    }


}

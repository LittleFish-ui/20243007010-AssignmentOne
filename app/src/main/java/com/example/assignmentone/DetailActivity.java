package com.example.assignmentone;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen that shows the details of one category.
 * The category is identified by the index that MainActivity puts in the Intent.
 */
public class DetailActivity extends AppCompatActivity {

    /** Name of the Intent extra that carries the category index. */
    public static final String EXTRA_INDEX = "index";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
    }
}

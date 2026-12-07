package com.example.assignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Home screen of the CampusLife app.
 * Part G: every category button opens DetailActivity with the index of the tapped category.
 */
public class MainActivity extends AppCompatActivity {

    /** Index of each category, matching the order of the arrays in res/values/arrays.xml. */
    private static final int INDEX_FACILITIES = 0;
    private static final int INDEX_EVENTS = 1;
    private static final int INDEX_CLUBS = 2;
    private static final int INDEX_SUPPORT = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /** Called when the Facilities button is tapped. */
    public void onFacilitiesClick(View view) {
        openDetail(INDEX_FACILITIES);
    }

    /** Called when the Events button is tapped. */
    public void onEventsClick(View view) {
        openDetail(INDEX_EVENTS);
    }

    /** Called when the Clubs button is tapped. */
    public void onClubsClick(View view) {
        openDetail(INDEX_CLUBS);
    }

    /** Called when the Support button is tapped. */
    public void onSupportClick(View view) {
        openDetail(INDEX_SUPPORT);
    }

    /**
     * Starts DetailActivity, passing the index of the selected category so that the
     * detail screen knows which data to show.
     *
     * @param index position of the category in the string arrays (0 - 3)
     */
    private void openDetail(int index) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_INDEX, index);
        startActivity(intent);
    }
}

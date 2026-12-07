package com.example.assignmentone;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen that shows the details of one category.
 *
 * <p>The category is identified by the index that {@link MainActivity} puts in the Intent.
 * The index is used directly to look up the matching entry of the three string arrays in
 * res/values/arrays.xml, so no if/switch statement is needed.</p>
 */
public class DetailActivity extends AppCompatActivity {

    /** Name of the Intent extra that carries the category index. */
    public static final String EXTRA_INDEX = "index";

    /** Resource type of the category images. */
    private static final String DRAWABLE_TYPE = "drawable";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.detail_activity);

        // Index of the category that was tapped on the home screen (0 = Facilities ... 3 = Support).
        int index = getIntent().getIntExtra(EXTRA_INDEX, 0);

        Resources resources = getResources();
        String[] titles = resources.getStringArray(R.array.string_array_titles);
        String[] contents = resources.getStringArray(R.array.string_array_content);
        String[] imageNames = resources.getStringArray(R.array.string_array_images);

        TextView titleView = findViewById(R.id.textDetailTitle);
        TextView contentView = findViewById(R.id.textDetailContent);
        ImageView iconView = findViewById(R.id.imageDetailIcon);

        // Straight array access: the index alone decides what is displayed.
        titleView.setText(titles[index]);
        contentView.setText(contents[index]);

        int imageResId = resources.getIdentifier(imageNames[index].trim(), DRAWABLE_TYPE, getPackageName());
        iconView.setImageResource(imageResId);
    }
}


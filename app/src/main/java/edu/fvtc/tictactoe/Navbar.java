package edu.fvtc.tictactoe;


import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.ImageButton;

public class Navbar  {

    public static void initSettingsButton(Activity activity)
    {
        ImageButton ibSettings = activity.findViewById(R.id.imageButtonSettings);
        setupListener(ibSettings, activity, SetUser.class);
    }

    public static void initMapButton(Activity activity)
    {
        ImageButton ibMap = activity.findViewById(R.id.imageButtonMap);
        setupListener(ibMap, activity, SetUser.class);
    }

    public static void initListButton(Activity activity)
    {
        ImageButton ibList = activity.findViewById(R.id.imageButtonList);
        setupListener(ibList, activity, GameListActivity.class);
    }


    private static void setupListener(ImageButton imageButton,
                                      Activity fromActivity,
                                      Class<?> destinationActivityClass) {

        // Disable the appropriate button maybe
        imageButton.setEnabled(fromActivity.getClass() != destinationActivityClass);

        // Set up the click listener
        imageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(fromActivity, destinationActivityClass);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                fromActivity.startActivity(intent);
            }
        });


    }
}
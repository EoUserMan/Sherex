package com.sherex.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View emptyScreen = new View(this);
        emptyScreen.setBackgroundColor(0xFFFFFFFF);
        setContentView(emptyScreen);
    }
}

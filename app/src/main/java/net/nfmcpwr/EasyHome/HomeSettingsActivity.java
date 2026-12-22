package net.nfmcpwr.EasyHome;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.Nullable;

import net.nfmcpwr.EasyHome.Controls.ColorPicker;

public class HomeSettingsActivity extends ComponentActivity
{
    private EditText button1Text;
    private EditText button1TelNumber;
    private ColorPicker button1Color;
    private ColorPicker button1TextColor;
    private EditText button2Text;
    private EditText button2TelNumber;
    private ColorPicker button2Color;
    private ColorPicker button2TextColor;
    
    
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        
        setContentView(R.layout.activity_homesettings);
        
        ImageButton prevButton = findViewById(R.id.prev_button);
        prevButton.setOnClickListener(view ->
        {
            ConfigStore.Config.Button1Text = this.button1Text.getText().toString();
            ConfigStore.Config.Button1TelNumber = this.button1TelNumber.getText().toString();
            ConfigStore.Config.Button1Color = this.button1Color.getColorString();
            ConfigStore.Config.Button1TextColor = this.button1TextColor.getColorString();
            
            ConfigStore.Config.Button2Text = this.button2Text.getText().toString();
            ConfigStore.Config.Button2TelNumber = this.button2TelNumber.getText().toString();
            ConfigStore.Config.Button2Color = this.button2Color.getColorString();
            ConfigStore.Config.Button2TextColor = this.button2TextColor.getColorString();
            
            Config.Save(this, ConfigStore.Config);
            
            finish();
        });
        
        getOnBackPressedDispatcher().addCallback(new OnBackPressedCallback(true)
        {
            @Override
            public void handleOnBackPressed()
            {
                prevButton.callOnClick();
            }
        });
        
        ConfigStore.CheckAndLoad(this);
        
        this.button1Text = findViewById(R.id.button1Text);
        this.button1Text.setText(ConfigStore.Config.Button1Text);
        
        this.button1TelNumber = findViewById(R.id.button1TelNumber);
        this.button1TelNumber.setText(ConfigStore.Config.Button1TelNumber);
        
        this.button1Color = findViewById(R.id.button1Color);
        this.button1Color.setColor(ConfigStore.Config.Button1Color);
        
        this.button1TextColor = findViewById(R.id.button1TextColor);
        this.button1TextColor.setColor(ConfigStore.Config.Button1TextColor);
        
        this.button2Text = findViewById(R.id.button2Text);
        this.button2Text.setText(ConfigStore.Config.Button2Text);
        
        this.button2TelNumber = findViewById(R.id.button2TelNumber);
        this.button2TelNumber.setText(ConfigStore.Config.Button2TelNumber);
        
        this.button2Color = findViewById(R.id.button2Color);
        this.button2Color.setColor(ConfigStore.Config.Button2Color);
        
        this.button2TextColor = findViewById(R.id.button2TextColor);
        this.button2TextColor.setColor(ConfigStore.Config.Button2TextColor);
    }
}

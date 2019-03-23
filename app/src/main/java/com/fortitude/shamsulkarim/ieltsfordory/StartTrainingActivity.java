package com.fortitude.shamsulkarim.ieltsfordory;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.CardView;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.akexorcist.roundcornerprogressbar.RoundCornerProgressBar;
import com.anjlab.android.iab.v3.BillingProcessor;
import com.anjlab.android.iab.v3.TransactionDetails;
import com.fortitude.shamsulkarim.ieltsfordory.WordAdapters.NewSettingActivity;
import com.fortitude.shamsulkarim.ieltsfordory.viewpager.CardFragmentPagerAdapter;
import com.fortitude.shamsulkarim.ieltsfordory.viewpager.ShadowTransformer;

import mehdi.sakout.fancybuttons.FancyButton;

public class StartTrainingActivity extends AppCompatActivity implements View.OnClickListener, BillingProcessor.IBillingHandler{

    private TextView learnedText,leftText;
    private RoundCornerProgressBar progressBar;


    private int learnedWordCount,totalWordCount;
    private Toolbar toolbar;

    int i = 0;
    CardView pro, removeAds;
    int totalMistakeCount;
    BillingProcessor bp;
    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setRequestedOrientation (ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_start_training);





        sp = this.getSharedPreferences("com.example.shamsulkarim.vocabulary", Context.MODE_PRIVATE);
        String level = sp.getString("level","");
        learnedWordCount = sp.getInt(level,0);

        if(!sp.contains("totalWrongCount"+level)){

            sp.edit().putInt("totalWrongCount"+level,0).apply();

        }else {
            totalMistakeCount = sp.getInt("totalWrongCount"+level,0);

        }



        initialization();
        levelPicker(level);
        //increaseNum();







    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.start_training_menus, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.profile_menu_settings) {
            startActivity(new Intent(this, NewSettingActivity.class));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }



    public void onStartTraining(View view){
        Intent intent = new Intent(this, NewTrain.class);
        this.startActivity(intent);
        this.finish();
    }

    private void initialization(){


        learnedText = findViewById(R.id.start_training_learned_word_text);
        leftText = findViewById(R.id.start_training_left_word_text);
        progressBar = findViewById(R.id.start_training_progress);
        toolbar = findViewById(R.id.start_training_toolbar);




        try{
            setSupportActionBar(toolbar);
        }catch (NullPointerException i){

        }

        pro = findViewById(R.id.go_pro_card);
        removeAds = findViewById(R.id.fund_card);
        pro.setPreventCornerOverlap(false);
        removeAds.setPreventCornerOverlap(false);

        bp = new BillingProcessor(this, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAlOSgGRFe8nOo3UfthotojrY4Vb9nBXYjqNHHR8ZabmMdpMVQWjG5SpuaLCQ1e+AjX+2Zsw6t9AHt9IGxIJuTmqlTd2sr7gCvtKwn6nIHvkGzOvYUsaVXteUoGEJP9lPMvja3vo0CxKXLwtCHxE1rCeKa1Wr1E/H0gMXH6eS91O0VRjzGBW/e+zgYm0ek/0g1bt9e7Vz6P3BfOj6DFhfzYAoaMhT2iw8kOr8yups6aAkkAprvyoUz78Au6u141y9LGYgEZK0mEXB83vOWetlrigJmGyfyrKXfGMZMIxcFdW49ZdjYBIlomw++9MEmMb1KChcTQldKl2BZ4ATRw5BCswIDAQAB", this);

        pro.setOnClickListener(this);
        removeAds.setOnClickListener(this);



    }

    private void levelPicker(String level){

        if(level.equalsIgnoreCase("beginner") ){
            totalWordCount = getResources().getStringArray(R.array.beginner_words).length;







            toolbar.setTitle("Beginner");
            learnedText.setText(learnedWordCount+" words learned");
            leftText.setText(totalWordCount-learnedWordCount+" words left");
            progressBar.setMax(totalWordCount);
            progressBar.setProgress(learnedWordCount);



        }
        else if(level.equalsIgnoreCase("intermediate")){

            totalWordCount = getResources().getStringArray(R.array.intermediate_words).length;





            toolbar.setTitle("Intermediate");
            learnedText.setText(learnedWordCount+" words learned");
            leftText.setText(totalWordCount-learnedWordCount+" words left");
            progressBar.setMax(totalWordCount);
            progressBar.setProgress(learnedWordCount);


        }
       else if(level.equalsIgnoreCase("advance")){


            toolbar.setTitle("Advance");
            totalWordCount = getResources().getStringArray(R.array.advanced_words).length;
            learnedText.setText(learnedWordCount+" words learned");
            leftText.setText(totalWordCount-learnedWordCount+" words left");
            progressBar.setMax(totalWordCount);
            progressBar.setProgress(learnedWordCount);




        }
    }


    @Override
    public void onClick(View v) {


        if( v == pro){

            Uri appUrl = Uri.parse("https://play.google.com/store/apps/details?id=com.fortitude.shamsulkarim.ieltspro");
            Intent rateApp = new Intent(Intent.ACTION_VIEW, appUrl);
            this.startActivity(rateApp);
        }


        if( v == removeAds){
            bp.purchase(this,"com.fortitude.shamsulkarim.ieltsfordory.adremove");

        }

    }

    @Override
    public void onProductPurchased(@NonNull String productId, @Nullable TransactionDetails details) {
        Toast.makeText(this,"Purchased",Toast.LENGTH_SHORT).show();
        sp.edit().putInt("cb", 1).apply();
    }

    @Override
    public void onPurchaseHistoryRestored() {

    }

    @Override
    public void onBillingError(int errorCode, @Nullable Throwable error) {

    }

    @Override
    public void onBillingInitialized() {

    }
}

package com.fortitude.shamsulkarim.ieltsfordory.ui.initial;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;

import com.fortitude.shamsulkarim.ieltsfordory.R;
import com.fortitude.shamsulkarim.ieltsfordory.database.AdvancedWordDatabase;
import com.fortitude.shamsulkarim.ieltsfordory.database.BeginnerWordDatabase;
import com.fortitude.shamsulkarim.ieltsfordory.database.IntermediatewordDatabase;
import com.fortitude.shamsulkarim.ieltsfordory.ui.MainActivity;

public class SplashScreen extends AppCompatActivity {

//    SQL Database Initialization
    //--------------------------------------------
    private BeginnerWordDatabase beginnerDatabase;
    private IntermediatewordDatabase intermediateDatabase;
    private AdvancedWordDatabase advanceDatabase;
//    private PublisherInterstitialAd mPublisherInterstitialAd;

    private SharedPreferences sp;
    private int cb;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_splash_screen);

        sp = this.getSharedPreferences("com.example.shamsulkarim.vocabulary", Context.MODE_PRIVATE);
        sp.edit().putString("advanceFavNum","").apply();
        sp.edit().putString("advanceLearnedNum","0").apply();
        sp.edit().putString("beginnerFavNum","").apply();
        sp.edit().putString("beginnerLearnedNum","0").apply();
        sp.edit().putString("intermediateFavNum", "").apply();
        sp.edit().putString("intermediateLearnedNum","0").apply();

        if(!sp.contains("skip")){


            sp.edit().putBoolean("skip",false).apply();
        }


        cb = sp.getInt("cb", 0);


        if(!sp.contains("favoriteCountProfile")){

            sp.edit().putInt("favoriteCountProfile",0).apply();


        }else {


        }


        initializingSQLDatabase();
        addBeginnerWordToSQLite();
        addIntermediateWordToSQLite();
        addAdvanceWordToSQLite();

        launchMainActivity();

        if(!sp.contains("wordsPerSession")){

            sp.edit().putInt("wordsPerSession",5).apply();

        }else {



        }
        if(!sp.contains("repeatationPerSession")){

            sp.edit().putInt("repeatationPerSession",5).apply();

        }else {



        }

//        Toast.makeText(this,"Repeatation: "+repeatationPerSession+" words: "+ wordsPerSession, Toast.LENGTH_SHORT).show();
//

    }




    private void launchMainActivity(){

        Handler handler =new Handler();

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {



//                if(sp.getBoolean("skip",false)){

                if(!sp.contains("language")){


                    startActivity(new Intent(getApplicationContext(), ChooseLanguageActivity.class));

                }
                else {
                    startActivity(new Intent(getApplicationContext(), MainActivity.class));
                }


//                }else {
//                    startActivity(new Intent(getApplicationContext(), SignInActivity.class));
//
//
//                }

                finish();
            }
        }, 600L);

    }



    private void initializingSQLDatabase(){

        beginnerDatabase = new BeginnerWordDatabase(this);
        advanceDatabase = new AdvancedWordDatabase(this);
        intermediateDatabase = new IntermediatewordDatabase(this);
    }

// SQL Database Initialization
//---------------------------------------------------
    private void addBeginnerWordToSQLite(){

        SharedPreferences sp = this.getSharedPreferences("com.example.shamsulkarim.vastvocabulary", Context.MODE_PRIVATE);


        if(!sp.contains("beginnerWordCount")){
            final int beginnerWordLength = getResources().getStringArray(R.array.beginner_words).length;
            sp.edit().putInt("beginnerWordCount",beginnerWordLength).apply();

            android.database.sqlite.SQLiteDatabase db = beginnerDatabase.getWritableDatabase();
            db.beginTransaction();
            try {
                for(int i = 0; i < beginnerWordLength; i++){
                    beginnerDatabase.insertData(""+i,"false","false");
                }
                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }

        }
        int PREVIOUSBEGINNERCOUNT = sp.getInt("beginnerWordCount",0);
        int CURRENTBEGINNERCOUNT = getResources().getStringArray(R.array.beginner_words).length;



        if(CURRENTBEGINNERCOUNT > PREVIOUSBEGINNERCOUNT){


            android.database.sqlite.SQLiteDatabase db = beginnerDatabase.getWritableDatabase();
            db.beginTransaction();
            try {
                for(int i = PREVIOUSBEGINNERCOUNT; i < CURRENTBEGINNERCOUNT; i++){
                    beginnerDatabase.insertData(""+i,"false","false");
                }
                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }
            sp.edit().putInt("beginnerWordCount",CURRENTBEGINNERCOUNT).apply();




        }else {



        }







    }

    private void addIntermediateWordToSQLite(){

        SharedPreferences sp = this.getSharedPreferences("com.example.shamsulkarim.vastvocabulary", Context.MODE_PRIVATE);

        if(!sp.contains("intermediateWordCount")){
            final int intermediateWordLength = getResources().getStringArray(R.array.intermediate_words).length;
            sp.edit().putInt("intermediateWordCount",intermediateWordLength).apply();

            android.database.sqlite.SQLiteDatabase db = intermediateDatabase.getWritableDatabase();
            db.beginTransaction();
            try {
                for(int i = 0; i < intermediateWordLength; i++){
                    intermediateDatabase.insertData(""+i,"false","false");
                }
                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }

        }
        int PREVIOUSBEGINNERCOUNT = sp.getInt("intermediateWordCount",0);
        int CURRENTBEGINNERCOUNT = getResources().getStringArray(R.array.intermediate_words).length;

        if(CURRENTBEGINNERCOUNT > PREVIOUSBEGINNERCOUNT){

            android.database.sqlite.SQLiteDatabase db = intermediateDatabase.getWritableDatabase();
            db.beginTransaction();
            try {
                for(int i = PREVIOUSBEGINNERCOUNT; i < CURRENTBEGINNERCOUNT; i++){
                    intermediateDatabase.insertData(""+i,"false","false");
                }
                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }
            sp.edit().putInt("intermediateWordCount",CURRENTBEGINNERCOUNT).apply();




        }else {




        }

    }

    private void addAdvanceWordToSQLite(){

        SharedPreferences sp = this.getSharedPreferences("com.example.shamsulkarim.vastvocabulary", Context.MODE_PRIVATE);


        if(!sp.contains("advanceWordCount")){
            final int advanceWordLength = getResources().getStringArray(R.array.advanced_words).length;
            sp.edit().putInt("advanceWordCount",advanceWordLength).apply();

            android.database.sqlite.SQLiteDatabase db = advanceDatabase.getWritableDatabase();
            db.beginTransaction();
            try {
                for(int i = 0; i < advanceWordLength; i++){
                    advanceDatabase.insertData(""+i,"false","false");
                }
                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }

        }
        int PREVIOUSBEGINNERCOUNT = sp.getInt("advanceWordCount",0);
        int CURRENTBEGINNERCOUNT = getResources().getStringArray(R.array.advanced_words).length;


        if(CURRENTBEGINNERCOUNT > PREVIOUSBEGINNERCOUNT){


            android.database.sqlite.SQLiteDatabase db = advanceDatabase.getWritableDatabase();
            db.beginTransaction();
            try {
                for(int i = PREVIOUSBEGINNERCOUNT; i < CURRENTBEGINNERCOUNT; i++){
                    advanceDatabase.insertData(""+i,"false","false");
                }
                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }
            sp.edit().putInt("advanceWordCount",CURRENTBEGINNERCOUNT).apply();
        }

    }







}

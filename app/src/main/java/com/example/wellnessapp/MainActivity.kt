package com.example.wellnessapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {

    private var mInterstitialAd: InterstitialAd? = null





    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        find the button by the use of their id
        val HealthButton=findViewById<Button>(R.id.health_recipes)
        val NutritionButton=findViewById<Button>(R.id.nutrition_advice)
        val MedicationButton=findViewById<Button>(R.id.medication)
        val HydrationButton=findViewById<Button>(R.id.hydration_alert)
        val ExerciseButton=findViewById<Button>(R.id.start_exercise)
        val MotivationButton=findViewById<Button>(R.id.daily_motivation)
        val GoalsButton=findViewById<Button>(R.id.weekly_goals)
        val ProgressButton=findViewById<Button>(R.id.check_progress)
//        val Exercise=findViewById<CheckBox>(R.id.checkBox)
        val learnMoreButton=findViewById<Button>(R.id.learn_more)
//        stoclick listener to the buttons AS YOU
        HealthButton.setOnClickListener {
            val intent= Intent(applicationContext, HealthActivity::class.java)
            startActivity(intent)

            showInterstitialAd()
        }
//        ====================================
        NutritionButton.setOnClickListener {
            val intent= Intent(applicationContext, NutritionActivity::class.java)
            startActivity(intent)
        }
//        ===========================================
        MedicationButton.setOnClickListener {
            val intent= Intent(applicationContext, MedicationActivity::class.java)
            startActivity(intent)


        }
//        ========================================
        HydrationButton.setOnClickListener {
            val intent= Intent(applicationContext, HydrationAlertActivity::class.java)
            startActivity(intent)

            showInterstitialAd()


        }
//        ===================================
        ExerciseButton.setOnClickListener {
            val intent= Intent(applicationContext, ExerciseActivity::class.java)
            startActivity(intent)

        }
//        =====================================

        MotivationButton.setOnClickListener {
            val intent= Intent(applicationContext, MotivationActivity::class.java)
            startActivity(intent)
        }
//        =====================================
        GoalsButton.setOnClickListener {
            val intent= Intent(applicationContext, GoalsActivity::class.java)
            startActivity(intent)

        }
//        ============================================
        ProgressButton.setOnClickListener {
            val intent= Intent(applicationContext, ProgressActivity::class.java)
            startActivity(intent)
        }
        //==========================================
        //below is an implicit intent
        learnMoreButton.setOnClickListener {
            val intent= Intent(Intent.ACTION_VIEW,Uri.parse("https://www.healthline.com/health/how-to-maintain-a-healthy-lifestyle"))
            startActivity(intent)
        }
        MobileAds.initialize(this)


        val adView = findViewById<AdView>(R.id.adView)

        val adRequest = AdRequest.Builder().build()

        adView.loadAd(adRequest)


        loadInterstitialAd()





    }
    fun loadInterstitialAd() {
        val adRequest = AdRequest.Builder().build()
        //Requests interstitial ads
        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712", // Test ID
            adRequest,
            object : InterstitialAdLoadCallback() {

                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitialAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    mInterstitialAd = null
                }
            }
        )
    }
    //Function checks if ad already running not to run another one and overlap - which is wrong
    fun showInterstitialAd() {
        if (mInterstitialAd != null) {
            mInterstitialAd?.show(this)
        }
    }




}

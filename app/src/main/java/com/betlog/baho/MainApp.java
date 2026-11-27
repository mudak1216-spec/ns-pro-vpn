package com.betlog.baho;

import android.app.Application;
import android.support.v7.app.AppCompatDelegate;
import com.betlog.baho.preference.SettingsPreference;
import com.betlog.ultrasshservice.util.SkProtect;
import com.betlog.ultrasshservice.logger.SkStatus;
import android.content.Context;
import android.content.pm.PackageInfo;
import com.betlog.baho.util.Utils;
import android.os.Build;
import android.content.pm.PackageManager;
import com.betlog.ultrasshservice.MainCore;
import com.betlog.ultrasshservice.config.Settings;
import android.util.Log;
import android.content.res.Configuration;
import com.betlog.baho.preference.LocaleHelper;
import android.content.SharedPreferences;

/**
* App
*/
public class MainApp extends Application
{
	private static final String TAG = MainApp.class.getSimpleName();
	public static final String PREFS_GERAL = "SocksHttpGERAL";
	private static SharedPreferences sp;
	private static MainApp mApp;
	
	@Override
	public void onCreate()
	{
		super.onCreate();
		
		mApp = this;
		sp = new Settings(this).getPrefsPrivate();
		// captura dados para análise
		/*new FlurryAgent.Builder()
			.withCaptureUncaughtExceptions(true)
            .withIncludeBackgroundSessionsInMetrics(true)
            .withLogLevel(Log.VERBOSE)
            .withPerformanceMetrics(FlurryPerformance.ALL)
			.build(this, APP_FLURRY_KEY);*/
			
		// inicia
		MainCore.init(this);
		
		// protege o app
		SkProtect.init(this);
		
		// Initialize the Mobile Ads SDK.
		
		// modo noturno
		setModoNoturno(this);
	}
	
	@Override
	protected void attachBaseContext(Context base) {
		super.attachBaseContext(base);
		//LocaleHelper.setLocale(this);
	}

	@Override
	public void onConfigurationChanged(Configuration newConfig) {
		super.onConfigurationChanged(newConfig);
		//LocaleHelper.setLocale(this);
	}
	
	private void setModoNoturno(Context context) {
		boolean is = new Settings(context)
			.getModoNoturno().equals("on");

		int night_mode = is ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO;
		AppCompatDelegate.setDefaultNightMode(night_mode);
	}
	
	public static MainApp getApp() {
		return mApp;
	}
	public static SharedPreferences getSharedPrefs() {
        return sp;
    }
}

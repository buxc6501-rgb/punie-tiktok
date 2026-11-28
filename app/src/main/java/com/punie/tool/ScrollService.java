package com.punie.tool;
import android.accessibilityservice.*;import android.view.accessibility.AccessibilityEvent;import android.graphics.Path;import android.os.*;import android.util.DisplayMetrics;
public class ScrollService extends AccessibilityService {
 static ScrollService instance; private String foreground=""; private final Handler h=new Handler(Looper.getMainLooper()); private boolean running; long deadline; boolean isRunning(){return running;} long remaining(){return running?Math.max(0,(deadline-SystemClock.elapsedRealtime()+999)/1000):0;}
 protected void onServiceConnected(){instance=this;}
 public void onAccessibilityEvent(AccessibilityEvent e){if(e.getEventType()==AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED && e.getPackageName()!=null && !e.getPackageName().toString().equals(getPackageName())) foreground=e.getPackageName().toString();}
 public void onInterrupt(){stop();} public void onDestroy(){stop();instance=null;super.onDestroy();}
 void stop(){running=false;h.removeCallbacksAndMessages(null);} void start(){stop();running=true;deadline=SystemClock.elapsedRealtime()+delay();h.postDelayed(tick,delay());}
 long delay(){return 1000L*getSharedPreferences("data",0).getInt("seconds",60);}
 final Runnable tick=new Runnable(){public void run(){if(!running)return; if((foreground.equals("com.zhiliaoapp.musically")||foreground.equals("com.ss.android.ugc.trill")) && ((PowerManager)getSystemService(POWER_SERVICE)).isInteractive()){DisplayMetrics m=getResources().getDisplayMetrics();Path p=new Path();p.moveTo(m.widthPixels*.55f,m.heightPixels*.76f);p.lineTo(m.widthPixels*.55f,m.heightPixels*.28f);dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(p,0,350)).build(),new GestureResultCallback(){public void onCompleted(GestureDescription g){if(running){android.content.SharedPreferences pref=getSharedPreferences("data",0);pref.edit().putInt("count4",pref.getInt("count4",0)+1).apply();}}},null);} if(running){deadline=SystemClock.elapsedRealtime()+delay();h.postDelayed(this,delay());}}};
}

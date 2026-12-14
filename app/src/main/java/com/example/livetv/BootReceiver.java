package com.example.livetv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** 开机后自动打开播放画面 */
public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        KeepAliveService.start(context);   // 常驻背景，电视从待机唤醒时也会自动打开
        KeepAliveService.launch(context);
    }
}

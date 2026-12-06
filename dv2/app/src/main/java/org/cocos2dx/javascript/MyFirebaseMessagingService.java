package org.cocos2dx.javascript;

import C.AbstractC0045i;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import android.os.Build;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.Q;
import p002c.i;

/* JADX INFO: loaded from: classes.dex */
public class MyFirebaseMessagingService extends FirebaseMessagingService {
    private static final String TAG = "MyFirebaseMsgService";

    private void handleNow() {
        Log.d(TAG, "Short lived task is done.");
    }

    private void scheduleJob() {
    }

    private void sendNotification(String str, String str2) {
        Intent intent = new Intent(this, (Class<?>) AppActivity.class);
        intent.addFlags(67108864);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 67108864);
        String string = getString(x0.c.f4109c);
        i.e eVarI = new i.e(this, string).u(x0.b.f4106a).k(str2).j(str).f(true).v(RingtoneManager.getDefaultUri(2)).i(activity);
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26) {
            notificationManager.createNotificationChannel(AbstractC0045i.a(string, "Channel human readable title", 3));
        }
        notificationManager.notify(0, eVarI.b());
    }

    private void sendRegistrationToServer(String str) {
        PlatformAndroidApi.firebaseMsgToken = str;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(Q q2) {
        Log.d(TAG, "From: " + q2.g());
        if (q2.d().size() > 0) {
            Log.d(TAG, "Message data payload: " + q2.d());
            handleNow();
        }
        if (q2.h() != null) {
            sendNotification(q2.h().a(), q2.h().c());
            Log.d(TAG, "Message Notification Body: " + q2.h().a());
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        Log.d(TAG, "Refreshed token: " + str);
        sendRegistrationToServer(str);
    }
}

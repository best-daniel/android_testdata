package com.pickle.client.platform.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.SystemClock;
import defpackage.fn4;
import defpackage.q2b;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class TaskProgressDismissReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        String stringExtra = intent.getStringExtra("display_id");
        if (stringExtra != null) {
            if (stringExtra.length() <= 0) {
                stringExtra = null;
            }
            if (stringExtra != null && SystemClock.elapsedRealtime() < intent.getLongExtra("expires_at", Long.MAX_VALUE)) {
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("task_progress_notifications", 0);
                sharedPreferences.getClass();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                Set<String> stringSet = sharedPreferences.getStringSet("dismissed", null);
                if (stringSet == null) {
                    stringSet = fn4.a;
                }
                editorEdit.putStringSet("dismissed", q2b.h(stringSet, stringExtra)).apply();
            }
        }
    }
}

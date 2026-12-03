package com.pickle.client.platform.audio;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.IBinder;
import android.util.Log;
import com.pickle.client.R;
import defpackage.gmf;
import defpackage.h20;
import defpackage.kv2;
import defpackage.oe9;
import defpackage.ox1;
import defpackage.z71;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class CallForegroundService extends Service {
    public static ox1 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        stopForeground(1);
        super.onDestroy();
    }

    /* JADX INFO: Removed unreachable split cross block B:77:0x01a0 */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ox1 ox1Var;
        z71 z71Var;
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != 990250590) {
                if (iHashCode == 1664597299 && action.equals("com.pickle.client.platform.audio.CALL_UPDATE")) {
                    String stringExtra = intent.getStringExtra("character_name");
                    if (stringExtra == null) {
                        z71Var = null;
                    } else {
                        Long lValueOf = intent.hasExtra("connected_at") ? Long.valueOf(intent.getLongExtra("connected_at", 0L)) : null;
                        String stringExtra2 = intent.getStringExtra("status_label");
                        String str = stringExtra2 == null ? "" : stringExtra2;
                        boolean booleanExtra = intent.getBooleanExtra("muted", false);
                        String stringExtra3 = intent.getStringExtra("muted_label");
                        String str2 = stringExtra3 == null ? "" : stringExtra3;
                        String stringExtra4 = intent.getStringExtra("hang_up_label");
                        z71Var = new z71(stringExtra, lValueOf, str, booleanExtra, str2, stringExtra4 == null ? "" : stringExtra4);
                    }
                    if (z71Var != null) {
                        h20.b.getClass();
                        gmf.e(this, h20.c);
                        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
                        if (launchIntentForPackage != null) {
                            launchIntentForPackage.addFlags(805306368);
                        } else {
                            launchIntentForPackage = null;
                        }
                        PendingIntent activity = launchIntentForPackage != null ? PendingIntent.getActivity(this, 0, launchIntentForPackage, 201326592) : null;
                        PendingIntent service = PendingIntent.getService(this, 1, new Intent(this, (Class<?>) CallForegroundService.class).setAction("com.pickle.client.platform.audio.CALL_HANG_UP"), 201326592);
                        Icon iconCreateWithResource = Icon.createWithResource(this, R.drawable.ic_call_notification);
                        iconCreateWithResource.getClass();
                        Notification.Builder smallIcon = new Notification.Builder(this, "calls").setSmallIcon(iconCreateWithResource);
                        String str3 = (String) z71Var.c;
                        String str4 = (String) z71Var.e;
                        boolean z = z71Var.b;
                        Notification.Builder builderAddAction = smallIcon.setContentTitle(str3).setOngoing(true).setOnlyAlertOnce(true).setCategory("call").setVisibility(1).addAction(new Notification.Action.Builder(iconCreateWithResource, (String) z71Var.f, service).build());
                        builderAddAction.getClass();
                        if (activity != null) {
                            builderAddAction.setContentIntent(activity);
                        }
                        Long l = (Long) z71Var.g;
                        if (l != null) {
                            builderAddAction.setWhen(l.longValue()).setShowWhen(true).setUsesChronometer(true);
                            if (z) {
                                builderAddAction.setContentText(str4);
                            }
                        } else {
                            String strM = (String) z71Var.d;
                            if (z) {
                                strM = oe9.m(strM, " · ", str4);
                            }
                            builderAddAction.setContentText(strM).getClass();
                        }
                        Notification notificationBuild = builderAddAction.build();
                        notificationBuild.getClass();
                        Exception e = null;
                        for (Integer num : kv2.n(132, 128, null)) {
                            try {
                                if (num == null) {
                                    startForeground(4001, notificationBuild);
                                } else {
                                    startForeground(4001, notificationBuild, num.intValue());
                                }
                            } catch (Exception e2) {
                                e = e2;
                            }
                        }
                        Log.w("CallForegroundService", "foreground start refused (" + (e != null ? e.getClass().getSimpleName() : null) + "): stopping without a call notification");
                        stopSelf();
                    }
                }
            } else if (action.equals("com.pickle.client.platform.audio.CALL_HANG_UP") && (ox1Var = a) != null) {
                ox1Var.invoke();
            }
        }
        return 2;
    }
}

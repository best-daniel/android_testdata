package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class df9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ df9(Object obj, boolean z, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cqc cqcVar;
        switch (this.a) {
            case 0:
                Context context = (Context) this.c;
                boolean z = this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                try {
                    if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                        SharedPreferences.Editor editorEdit = ro0.e(context).edit();
                        editorEdit.putBoolean("proxy_notification_initialized", true);
                        editorEdit.apply();
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                        if (z) {
                            notificationManager.setNotificationDelegate("com.google.android.gms");
                        } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                            notificationManager.setNotificationDelegate(null);
                        }
                    } else {
                        Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context.getPackageName());
                    }
                    return;
                } finally {
                    taskCompletionSource.trySetResult(null);
                }
            default:
                dqc dqcVar = (dqc) this.c;
                boolean z2 = this.b;
                cqc cqcVar2 = (cqc) this.d;
                try {
                    synchronized (dqcVar.e) {
                        try {
                            if (!dqcVar.g || !z2) {
                                while (true) {
                                    synchronized (dqcVar.e) {
                                        cqcVar = (cqc) dqcVar.f.poll();
                                        break;
                                    }
                                    if (cqcVar == null) {
                                        cqcVar2.run();
                                    } else {
                                        cqcVar.run();
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Exception e) {
                    dqcVar.b(e);
                    return;
                }
        }
    }
}

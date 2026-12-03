package com.google.firebase.messaging;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import defpackage.brf;
import defpackage.c2a;
import defpackage.c98;
import defpackage.d26;
import defpackage.ev3;
import defpackage.gdf;
import defpackage.glf;
import defpackage.grb;
import defpackage.he0;
import defpackage.li;
import defpackage.lx4;
import defpackage.m30;
import defpackage.n05;
import defpackage.n08;
import defpackage.o74;
import defpackage.q00;
import defpackage.q05;
import defpackage.q40;
import defpackage.r05;
import defpackage.re0;
import defpackage.sm6;
import defpackage.t05;
import defpackage.tqf;
import defpackage.v05;
import defpackage.v23;
import defpackage.v7;
import defpackage.vub;
import defpackage.x7a;
import defpackage.x95;
import defpackage.xe9;
import defpackage.zh1;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {
    public static d26 l;
    public static xe9 m = new v23(5);
    public static ScheduledThreadPoolExecutor n;
    public final n05 a;
    public final Context b;
    public final x7a c;
    public final v7 d;
    public final n08 e;
    public final m30 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final zh1 i;
    public final r05 j;
    public boolean k;

    public FirebaseMessaging(final n05 n05Var, xe9 xe9Var, xe9 xe9Var2, final r05 r05Var, xe9 xe9Var3, grb grbVar) {
        n05Var.a();
        Context context = n05Var.a;
        final zh1 zh1Var = new zh1();
        final int i = 0;
        zh1Var.b = 0;
        zh1Var.c = context;
        n05Var.a();
        c2a c2aVar = new c2a(n05Var.a);
        x7a x7aVar = new x7a();
        x7aVar.a = n05Var;
        x7aVar.b = zh1Var;
        x7aVar.c = c2aVar;
        x7aVar.d = xe9Var;
        x7aVar.e = xe9Var2;
        x7aVar.f = r05Var;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new c98("Firebase-Messaging-Task"));
        final int i2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new c98("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new c98("Firebase-Messaging-File-Io"));
        this.k = false;
        m = xe9Var3;
        this.a = n05Var;
        this.f = new m30(this, grbVar);
        n05Var.a();
        final Context context2 = n05Var.a;
        this.b = context2;
        lx4 lx4Var = new lx4();
        this.i = zh1Var;
        this.c = x7aVar;
        this.j = r05Var;
        v7 v7Var = new v7(context2, n05Var, r05Var, x7aVar, zh1Var);
        this.d = v7Var;
        this.e = new n08(executorServiceNewSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        n05Var.a();
        Context context3 = n05Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(lx4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (v7Var.H()) {
            t05 t05Var = new t05(this);
            q05 q05Var = (q05) r05Var;
            synchronized (q05Var) {
                q05Var.j.add(t05Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: u05
            public final /* synthetic */ FirebaseMessaging b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task taskForException;
                int i3;
                int i4 = i;
                FirebaseMessaging firebaseMessaging = this.b;
                switch (i4) {
                    case 0:
                        if (firebaseMessaging.f.t() && firebaseMessaging.h(firebaseMessaging.d())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.k) {
                                    firebaseMessaging.g(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        final Context context4 = firebaseMessaging.b;
                        he0.d(context4);
                        x7a x7aVar2 = firebaseMessaging.c;
                        final boolean zF = firebaseMessaging.f();
                        SharedPreferences sharedPreferencesE = ro0.e(context4);
                        if (!sharedPreferencesE.contains("proxy_retention") || sharedPreferencesE.getBoolean("proxy_retention", false) != zF) {
                            c2a c2aVar2 = (c2a) x7aVar2.c;
                            if (c2aVar2.c.y() >= 241100000) {
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("proxy_retention", zF);
                                tqf tqfVarE = tqf.e(c2aVar2.b);
                                synchronized (tqfVarE) {
                                    i3 = tqfVarE.b;
                                    tqfVarE.b = i3 + 1;
                                }
                                taskForException = tqfVarE.j(new glf(i3, 4, bundle, 0));
                            } else {
                                taskForException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                            }
                            taskForException.addOnSuccessListener(new g81(0), new OnSuccessListener() { // from class: ef9
                                @Override // com.google.android.gms.tasks.OnSuccessListener
                                public final void onSuccess(Object obj) {
                                    SharedPreferences.Editor editorEdit = ro0.e(context4).edit();
                                    editorEdit.putBoolean("proxy_retention", zF);
                                    editorEdit.apply();
                                }
                            });
                        }
                        if (firebaseMessaging.f()) {
                            firebaseMessaging.e();
                            return;
                        }
                        return;
                }
            }
        });
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new c98("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new Callable() { // from class: bac
            @Override // java.util.concurrent.Callable
            public final Object call() {
                aac aacVar;
                Context context4 = context2;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = scheduledThreadPoolExecutor2;
                zh1 zh1Var2 = zh1Var;
                n05 n05Var2 = n05Var;
                FirebaseMessaging firebaseMessaging = this;
                r05 r05Var2 = r05Var;
                synchronized (aac.class) {
                    try {
                        WeakReference weakReference = aac.b;
                        aacVar = weakReference != null ? (aac) weakReference.get() : null;
                        if (aacVar == null) {
                            SharedPreferences sharedPreferences = context4.getSharedPreferences("com.google.android.gms.appid", 0);
                            aac aacVar2 = new aac();
                            synchronized (aacVar2) {
                                aacVar2.a = yaa.l(sharedPreferences, scheduledThreadPoolExecutor3);
                            }
                            aac.b = new WeakReference(aacVar2);
                            aacVar = aacVar2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new cac(zh1Var2, aacVar, new yaa(n05Var2, firebaseMessaging, r05Var2), context4, scheduledThreadPoolExecutor3);
            }
        }).addOnSuccessListener(scheduledThreadPoolExecutor, new v05(this, i));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: u05
            public final /* synthetic */ FirebaseMessaging b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task taskForException;
                int i3;
                int i4 = i2;
                FirebaseMessaging firebaseMessaging = this.b;
                switch (i4) {
                    case 0:
                        if (firebaseMessaging.f.t() && firebaseMessaging.h(firebaseMessaging.d())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.k) {
                                    firebaseMessaging.g(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        final Context context4 = firebaseMessaging.b;
                        he0.d(context4);
                        x7a x7aVar2 = firebaseMessaging.c;
                        final boolean zF = firebaseMessaging.f();
                        SharedPreferences sharedPreferencesE = ro0.e(context4);
                        if (!sharedPreferencesE.contains("proxy_retention") || sharedPreferencesE.getBoolean("proxy_retention", false) != zF) {
                            c2a c2aVar2 = (c2a) x7aVar2.c;
                            if (c2aVar2.c.y() >= 241100000) {
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("proxy_retention", zF);
                                tqf tqfVarE = tqf.e(c2aVar2.b);
                                synchronized (tqfVarE) {
                                    i3 = tqfVarE.b;
                                    tqfVarE.b = i3 + 1;
                                }
                                taskForException = tqfVarE.j(new glf(i3, 4, bundle, 0));
                            } else {
                                taskForException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                            }
                            taskForException.addOnSuccessListener(new g81(0), new OnSuccessListener() { // from class: ef9
                                @Override // com.google.android.gms.tasks.OnSuccessListener
                                public final void onSuccess(Object obj) {
                                    SharedPreferences.Editor editorEdit = ro0.e(context4).edit();
                                    editorEdit.putBoolean("proxy_retention", zF);
                                    editorEdit.apply();
                                }
                            });
                        }
                        if (firebaseMessaging.f()) {
                            firebaseMessaging.e();
                            return;
                        }
                        return;
                }
            }
        });
    }

    public static void b(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = n;
                if (scheduledThreadPoolExecutor == null) {
                    scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new c98("TAG"));
                    n = scheduledThreadPoolExecutor;
                }
                scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized d26 c(Context context) {
        d26 d26Var;
        d26Var = l;
        if (d26Var == null) {
            d26Var = new d26(context);
            l = d26Var;
        }
        return d26Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(n05 n05Var) {
        FirebaseMessaging firebaseMessaging;
        n05Var.a();
        firebaseMessaging = (FirebaseMessaging) n05Var.d.a(FirebaseMessaging.class);
        brf.i(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public final String a() {
        Task taskContinueWithTask;
        re0 re0VarD = d();
        if (!h(re0VarD)) {
            return (String) re0VarD.b;
        }
        String strD = zh1.d(this.a);
        n08 n08Var = this.e;
        synchronized (n08Var) {
            taskContinueWithTask = (Task) ((q40) n08Var.c).get(strD);
            if (taskContinueWithTask == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + strD);
                }
                v7 v7Var = this.d;
                taskContinueWithTask = v7Var.N().continueWithTask(Executors.newSingleThreadExecutor(new c98("Firebase-Messaging-Task")), new x95(v7Var, 1)).onSuccessTask(this.h, new ev3(4, this, strD, re0VarD)).continueWithTask((Executor) n08Var.b, new q00(15, n08Var, strD));
                ((q40) n08Var.c).put(strD, taskContinueWithTask);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + strD);
            }
        }
        try {
            return (String) Tasks.await(taskContinueWithTask);
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException("FCM Registration failed!", e);
        }
    }

    public final re0 d() {
        re0 re0VarH;
        d26 d26VarC = c(this.b);
        n05 n05Var = this.a;
        n05Var.a();
        String strC = "[DEFAULT]".equals(n05Var.b) ? "" : n05Var.c();
        String strD = zh1.d(this.a);
        synchronized (d26VarC) {
            re0VarH = re0.h(((SharedPreferences) d26VarC.b).getString(strC + "|T|" + strD + "|*", null));
        }
        return re0VarH;
    }

    public final void e() {
        Task taskForException;
        int i;
        c2a c2aVar = (c2a) this.c.c;
        int i2 = 1;
        if (c2aVar.c.y() >= 241100000) {
            tqf tqfVarE = tqf.e(c2aVar.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (tqfVarE) {
                i = tqfVarE.b;
                tqfVarE.b = i + 1;
            }
            taskForException = tqfVarE.j(new glf(i, 5, bundle, 1)).continueWith(o74.d, sm6.b);
        } else {
            taskForException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        taskForException.addOnSuccessListener(this.g, new v05(this, i2));
    }

    public final boolean f() {
        Context context = this.b;
        he0.d(context);
        if (Binder.getCallingUid() != context.getApplicationInfo().uid) {
            Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
            return false;
        }
        if ("com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "GMS core is set for proxying");
            }
            n05 n05Var = this.a;
            n05Var.a();
            if (n05Var.d.a(li.class) != null) {
                return true;
            }
            if (gdf.h() && m != null) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void g(long j) {
        b(new vub(this, Math.min(Math.max(30L, 2 * j), 28800L)), j);
        this.k = true;
    }

    public final boolean h(re0 re0Var) {
        String str;
        if (re0Var != null) {
            String str2 = (String) re0Var.b;
            String strC = this.i.c();
            if (System.currentTimeMillis() <= re0Var.a + 604800000 && strC.equals((String) re0Var.c)) {
                if (!this.d.H()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((q05) this.j).c());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}

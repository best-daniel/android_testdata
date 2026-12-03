package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ch5 implements Handler.Callback {
    public static final Status D1 = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status E1 = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object F1 = new Object();
    public static ch5 G1;
    public final t40 A1;
    public final q08 B1;
    public volatile boolean C1;
    public final AtomicInteger X;
    public final AtomicInteger Y;
    public final ConcurrentHashMap Z;
    public long a;
    public boolean b;
    public TelemetryData c;
    public zx4 d;
    public final Context e;
    public final yg5 f;
    public final wtc g;
    public c7d y1;
    public final t40 z1;

    public ch5(Context context, Looper looper) {
        yg5 yg5Var = yg5.e;
        this.a = 10000L;
        this.b = false;
        this.X = new AtomicInteger(1);
        this.Y = new AtomicInteger(0);
        this.Z = new ConcurrentHashMap(5, 0.75f, 1);
        this.y1 = null;
        this.z1 = new t40(0);
        this.A1 = new t40(0);
        this.C1 = true;
        this.e = context;
        q08 q08Var = new q08(looper, this, 1);
        Looper.getMainLooper();
        this.B1 = q08Var;
        this.f = yg5Var;
        this.g = new wtc();
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = hnf.d;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
            hnf.d = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            this.C1 = false;
        }
        q08Var.sendMessage(q08Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (F1) {
            try {
                ch5 ch5Var = G1;
                if (ch5Var != null) {
                    ch5Var.Y.incrementAndGet();
                    q08 q08Var = ch5Var.B1;
                    q08Var.sendMessageAtFrontOfQueue(q08Var.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Status d(rv rvVar, ConnectionResult connectionResult) {
        String str = (String) rvVar.b.c;
        String strValueOf = String.valueOf(connectionResult);
        return new Status(17, qq6.j(new StringBuilder(str.length() + 63 + strValueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", strValueOf), connectionResult.c, connectionResult);
    }

    public static ch5 e(Context context) {
        ch5 ch5Var;
        HandlerThread handlerThread;
        synchronized (F1) {
            ch5Var = G1;
            if (ch5Var == null) {
                synchronized (akf.g) {
                    try {
                        handlerThread = akf.i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            akf.i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = akf.i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = yg5.d;
                ch5 ch5Var2 = new ch5(applicationContext, looper);
                G1 = ch5Var2;
                ch5Var = ch5Var2;
            }
        }
        return ch5Var;
    }

    public final g7d b(xg5 xg5Var) {
        rv rvVar = xg5Var.f;
        ConcurrentHashMap concurrentHashMap = this.Z;
        g7d g7dVar = (g7d) concurrentHashMap.get(rvVar);
        if (g7dVar == null) {
            g7dVar = new g7d(this, xg5Var);
            concurrentHashMap.put(rvVar, g7dVar);
        }
        if (g7dVar.b.o()) {
            this.A1.add(rvVar);
        }
        g7dVar.q();
        return g7dVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final void c(TaskCompletionSource taskCompletionSource, int i, xg5 xg5Var) {
        j7d j7dVar;
        ch5 ch5Var;
        if (i != 0) {
            rv rvVar = xg5Var.f;
            if (g()) {
                RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) vz9.w().b;
                boolean z = true;
                if (rootTelemetryConfiguration != null) {
                    if (rootTelemetryConfiguration.b) {
                        boolean z2 = rootTelemetryConfiguration.c;
                        g7d g7dVar = (g7d) this.Z.get(rvVar);
                        if (g7dVar != null) {
                            a aVar = g7dVar.b;
                            if (aVar instanceof a) {
                                if (aVar.v == null || aVar.m()) {
                                    z = z2;
                                } else {
                                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationA = j7d.a(g7dVar, aVar, i);
                                    if (connectionTelemetryConfigurationA != null) {
                                        g7dVar.n++;
                                        z = connectionTelemetryConfigurationA.c;
                                    }
                                }
                            }
                        } else {
                            z = z2;
                        }
                    }
                    j7dVar = null;
                    ch5Var = this;
                }
                ch5Var = this;
                j7dVar = new j7d(ch5Var, i, rvVar, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
            } else {
                j7dVar = null;
                ch5Var = this;
            }
            if (j7dVar != null) {
                Task task = taskCompletionSource.getTask();
                q08 q08Var = ch5Var.B1;
                Objects.requireNonNull(q08Var);
                task.addOnCompleteListener(new f80(q08Var, 4), j7dVar);
            }
        }
    }

    public final void f(c7d c7dVar) {
        synchronized (F1) {
            try {
                if (this.y1 != c7dVar) {
                    this.y1 = c7dVar;
                    this.z1.clear();
                }
                this.z1.addAll(c7dVar.e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g() {
        int i;
        if (this.b) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) vz9.w().b;
        if (rootTelemetryConfiguration != null && !rootTelemetryConfiguration.b) {
            return false;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.g.b;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(203400000, -1);
        }
        return i == -1 || i == 0;
    }

    public final boolean h(ConnectionResult connectionResult, int i) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        yg5 yg5Var = this.f;
        Context context = this.e;
        yg5Var.getClass();
        synchronized (da6.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = da6.a;
            if (context2 == null || (bool = da6.b) == null || context2 != applicationContext) {
                da6.b = null;
                boolean zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                da6.b = Boolean.valueOf(zIsInstantApp);
                da6.a = applicationContext;
                zBooleanValue = zIsInstantApp;
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (!zBooleanValue) {
            int i2 = connectionResult.b;
            if (i2 == 0 || (activity = connectionResult.c) == null) {
                Intent intentA = yg5Var.a(i2, context, null);
                activity = intentA != null ? PendingIntent.getActivity(context, 0, intentA, 201326592) : null;
            }
            if (activity != null) {
                int i3 = connectionResult.b;
                int i4 = GoogleApiActivity.b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                yg5Var.g(context, i3, PendingIntent.getActivity(context, 0, intent, j8d.a | 134217728));
                yg5Var.h(context, connectionResult, false);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x033e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0344  */
    /* JADX WARN: Code duplicated, block: B:171:0x0376  */
    /* JADX WARN: Code duplicated, block: B:173:0x0380  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v7 g7d, still in use, count: 2, list:
          (r5v7 g7d) from 0x0336: IGET (r5v7 g7d) A[WRAPPED] (LINE:823) g7d.i int
          (r5v7 g7d) from 0x033c: PHI (r5 I:??) = (r5v4 g7d), (r5v7 g7d) binds: [B:165:0x033b, B:221:0x033c] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r19) {
        /*
            Method dump skipped, instruction units count: 1124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch5.handleMessage(android.os.Message):boolean");
    }

    public final void i(ConnectionResult connectionResult, int i) {
        if (h(connectionResult, i)) {
            return;
        }
        q08 q08Var = this.B1;
        q08Var.sendMessage(q08Var.obtainMessage(5, i, 0, connectionResult));
    }
}

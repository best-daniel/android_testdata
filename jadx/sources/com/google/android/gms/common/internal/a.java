package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import defpackage.agf;
import defpackage.ah5;
import defpackage.akf;
import defpackage.bh5;
import defpackage.brf;
import defpackage.fnd;
import defpackage.ile;
import defpackage.lre;
import defpackage.moe;
import defpackage.nd;
import defpackage.o8d;
import defpackage.oq3;
import defpackage.r0d;
import defpackage.u5d;
import defpackage.v9d;
import defpackage.w4c;
import defpackage.w9d;
import defpackage.wue;
import defpackage.x23;
import defpackage.y06;
import defpackage.yg5;
import defpackage.yn7;
import defpackage.yp0;
import defpackage.zg5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Feature[] y = new Feature[0];
    public volatile String a;
    public nd b;
    public final Context c;
    public final akf d;
    public final fnd e;
    public final Object f;
    public final Object g;
    public w9d h;
    public yp0 i;
    public IInterface j;
    public final ArrayList k;
    public moe l;
    public int m;
    public final r0d n;
    public final w4c o;
    public final int p;
    public final String q;
    public volatile String r;
    public volatile yn7 s;
    public ConnectionResult t;
    public boolean u;
    public volatile zzj v;
    public final AtomicInteger w;
    public final Set x;

    public a(Context context, Looper looper, int i, x23 x23Var, ah5 ah5Var, bh5 bh5Var) {
        akf akfVar;
        synchronized (akf.g) {
            try {
                akfVar = akf.h;
                if (akfVar == null) {
                    akfVar = new akf(context.getApplicationContext(), context.getMainLooper());
                    akf.h = akfVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object obj = yg5.d;
        brf.h(ah5Var);
        brf.h(bh5Var);
        r0d r0dVar = new r0d(ah5Var, 2);
        w4c w4cVar = new w4c(bh5Var, 8);
        String str = (String) x23Var.e;
        this.a = null;
        this.f = new Object();
        this.g = new Object();
        this.k = new ArrayList();
        this.m = 1;
        this.t = null;
        this.u = false;
        this.v = null;
        this.w = new AtomicInteger(0);
        brf.i(context, "Context must not be null");
        this.c = context;
        brf.i(looper, "Looper must not be null");
        this.d = akfVar;
        this.e = new fnd(this, looper);
        this.p = i;
        this.n = r0dVar;
        this.o = w4cVar;
        this.q = str;
        Set set = (Set) x23Var.b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                oq3.j("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.x = set;
    }

    public abstract IInterface a(IBinder iBinder);

    public final void b() {
        this.w.incrementAndGet();
        ArrayList arrayList = this.k;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    v9d v9dVar = (v9d) arrayList.get(i);
                    synchronized (v9dVar) {
                        v9dVar.a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.g) {
            this.h = null;
        }
        r(1, null);
    }

    public final void c(String str) {
        this.a = str;
        b();
    }

    public Feature[] d() {
        return y;
    }

    public Bundle e() {
        return new Bundle();
    }

    public abstract int f();

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(y06 y06Var, Set set) {
        AttributionSource attributionSource;
        Bundle bundleE = e();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.s == null || (attributionSource = (AttributionSource) this.s.b) == null || attributionSource.getAttributionTag() == null) ? this.r : attributionSource.getAttributionTag();
        String str = attributionTag;
        int i = this.p;
        int i2 = zg5.a;
        Scope[] scopeArr = GetServiceRequest.C1;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.D1;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i, i2, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.d = this.c.getPackageName();
        getServiceRequest.g = bundleE;
        if (set != null) {
            getServiceRequest.f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (o()) {
            getServiceRequest.X = new Account("<<default account>>", "com.google");
            if (y06Var != 0) {
                getServiceRequest.e = ((u5d) y06Var).b;
            }
        }
        getServiceRequest.Y = y;
        getServiceRequest.Z = d();
        if (p()) {
            getServiceRequest.A1 = true;
        }
        try {
            try {
                synchronized (this.g) {
                    try {
                        w9d w9dVar = this.h;
                        if (w9dVar != null) {
                            w9dVar.b(new ile(this, this.w.get()), getServiceRequest);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException e) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                int i3 = this.w.get();
                lre lreVar = new lre(this, 8, null, null);
                fnd fndVar = this.e;
                fndVar.sendMessage(fndVar.obtainMessage(1, i3, -1, lreVar));
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            int i4 = this.w.get();
            fnd fndVar2 = this.e;
            fndVar2.sendMessage(fndVar2.obtainMessage(6, i4, 3));
        } catch (SecurityException e3) {
            throw e3;
        }
    }

    public final IInterface h() {
        IInterface iInterface;
        synchronized (this.f) {
            try {
                if (this.m == 5) {
                    throw new DeadObjectException();
                }
                if (!l()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.j;
                brf.i(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String i();

    public abstract String j();

    public boolean k() {
        return f() >= 211700000;
    }

    public final boolean l() {
        boolean z;
        synchronized (this.f) {
            z = this.m == 4;
        }
        return z;
    }

    public final boolean m() {
        boolean z;
        synchronized (this.f) {
            int i = this.m;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public void n() {
        System.currentTimeMillis();
    }

    public boolean o() {
        return false;
    }

    public boolean p() {
        return this instanceof o8d;
    }

    public final /* synthetic */ boolean q(int i, int i2, IInterface iInterface) {
        synchronized (this.f) {
            try {
                if (this.m != i) {
                    return false;
                }
                r(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(int i, IInterface iInterface) {
        nd ndVar;
        brf.b((i == 4) == (iInterface != null));
        synchronized (this.f) {
            try {
                this.m = i;
                this.j = iInterface;
                Bundle bundle = null;
                if (i == 1) {
                    moe moeVar = this.l;
                    if (moeVar != null) {
                        akf akfVar = this.d;
                        String str = this.b.b;
                        brf.h(str);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        akfVar.b(str, moeVar, this.b.c);
                        this.l = null;
                    }
                } else if (i == 2 || i == 3) {
                    moe moeVar2 = this.l;
                    if (moeVar2 != null && (ndVar = this.b) != null) {
                        String str2 = ndVar.b;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str2);
                        sb.append(" on com.google.android.gms");
                        Log.e("GmsClient", sb.toString());
                        akf akfVar2 = this.d;
                        String str3 = this.b.b;
                        brf.h(str3);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        akfVar2.b(str3, moeVar2, this.b.c);
                        this.w.incrementAndGet();
                    }
                    moe moeVar3 = new moe(this, this.w.get());
                    this.l = moeVar3;
                    String strJ = j();
                    boolean zK = k();
                    this.b = new nd(strJ, 1, zK);
                    if (zK && f() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.b.b)));
                    }
                    akf akfVar3 = this.d;
                    String str4 = this.b.b;
                    brf.h(str4);
                    this.b.getClass();
                    String name = this.q;
                    if (name == null) {
                        name = this.c.getClass().getName();
                    }
                    ConnectionResult connectionResultA = akfVar3.a(new agf(str4, this.b.c), moeVar3, name);
                    if (!(connectionResultA.b == 0)) {
                        String str5 = this.b.b;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 34 + "com.google.android.gms".length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str5);
                        sb2.append(" on com.google.android.gms");
                        Log.w("GmsClient", sb2.toString());
                        int i2 = connectionResultA.b;
                        if (i2 == -1) {
                            i2 = 16;
                        }
                        if (connectionResultA.c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", connectionResultA.c);
                        }
                        int i3 = this.w.get();
                        wue wueVar = new wue(this, i2, bundle);
                        fnd fndVar = this.e;
                        fndVar.sendMessage(fndVar.obtainMessage(7, i3, -1, wueVar));
                    }
                } else if (i == 4) {
                    brf.h(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

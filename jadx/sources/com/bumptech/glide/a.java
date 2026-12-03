package com.bumptech.glide;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import defpackage.cm7;
import defpackage.em7;
import defpackage.ep4;
import defpackage.gb;
import defpackage.gr9;
import defpackage.h9d;
import defpackage.hh3;
import defpackage.imc;
import defpackage.jt9;
import defpackage.kaf;
import defpackage.kt9;
import defpackage.kv7;
import defpackage.mm5;
import defpackage.mnf;
import defpackage.ms4;
import defpackage.o26;
import defpackage.of5;
import defpackage.oq3;
import defpackage.ou0;
import defpackage.pt2;
import defpackage.q40;
import defpackage.qf5;
import defpackage.r4;
import defpackage.rf5;
import defpackage.s7b;
import defpackage.tmd;
import defpackage.tsf;
import defpackage.wx6;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ComponentCallbacks2 {
    public static volatile a X;
    public static volatile boolean Y;
    public final ou0 a;
    public final em7 b;
    public final of5 c;
    public final wx6 d;
    public final kt9 e;
    public final pt2 f;
    public final ArrayList g = new ArrayList();

    public a(Context context, ep4 ep4Var, em7 em7Var, ou0 ou0Var, wx6 wx6Var, kt9 kt9Var, pt2 pt2Var, mnf mnfVar, q40 q40Var, List list, ArrayList arrayList, tmd tmdVar, h9d h9dVar) {
        this.a = ou0Var;
        this.d = wx6Var;
        this.b = em7Var;
        this.e = kt9Var;
        this.f = pt2Var;
        this.c = new of5(context, wx6Var, new s7b(this, arrayList, tmdVar), new tsf(28), mnfVar, q40Var, list, ep4Var, h9dVar);
    }

    public static a a(Context context) {
        if (X == null) {
            GeneratedAppGlideModule generatedAppGlideModule = null;
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
            } catch (IllegalAccessException e) {
                ms4.k("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
                return null;
            } catch (InstantiationException e2) {
                ms4.k("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
                return null;
            } catch (NoSuchMethodException e3) {
                ms4.k("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
                return null;
            } catch (InvocationTargetException e4) {
                ms4.k("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
                return null;
            }
            synchronized (a.class) {
                if (X == null) {
                    if (Y) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    Y = true;
                    try {
                        b(context, generatedAppGlideModule);
                        Y = false;
                    } catch (Throwable th) {
                        Y = false;
                        throw th;
                    }
                }
            }
        }
        return X;
    }

    public static void b(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        q40 q40Var = new q40(0);
        gr9 gr9Var = new gr9(1);
        mnf mnfVar = new mnf(27);
        Context applicationContext = context.getApplicationContext();
        List list = Collections.EMPTY_LIST;
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        kaf.a(str);
                        throw null;
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
        } catch (PackageManager.NameNotFoundException e) {
            if (Log.isLoggable("ManifestParser", 6)) {
                Log.e("ManifestParser", "Failed to parse glide modules", e);
            }
        }
        if (generatedAppGlideModule != null && !new HashSet().isEmpty()) {
            new HashSet();
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw hh3.h(it);
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                throw hh3.h(it2);
            }
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            throw hh3.h(it3);
        }
        gb gbVar = new gb(1);
        if (rf5.b == 0) {
            rf5.b = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        int i = rf5.b;
        if (TextUtils.isEmpty("source")) {
            oq3.n("Name must be non-null and non-empty, but given: source");
            return;
        }
        PriorityBlockingQueue priorityBlockingQueue = new PriorityBlockingQueue();
        qf5 qf5Var = new qf5(gbVar, "source", false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        rf5 rf5Var = new rf5(new ThreadPoolExecutor(i, i, 0L, timeUnit, priorityBlockingQueue, qf5Var));
        gb gbVar2 = new gb(1);
        if (TextUtils.isEmpty("disk-cache")) {
            oq3.n("Name must be non-null and non-empty, but given: disk-cache");
            return;
        }
        rf5 rf5Var2 = new rf5(new ThreadPoolExecutor(1, 1, 0L, timeUnit, new PriorityBlockingQueue(), new qf5(gbVar2, "disk-cache", true)));
        if (rf5.b == 0) {
            rf5.b = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        int i2 = rf5.b >= 4 ? 2 : 1;
        gb gbVar3 = new gb(1);
        if (TextUtils.isEmpty("animation")) {
            oq3.n("Name must be non-null and non-empty, but given: animation");
            return;
        }
        rf5 rf5Var3 = new rf5(new ThreadPoolExecutor(i2, i2, 0L, timeUnit, new PriorityBlockingQueue(), new qf5(gbVar3, "animation", true)));
        kv7 kv7Var = new kv7(applicationContext);
        r4 r4Var = new r4();
        Context context2 = kv7Var.a;
        float f = kv7Var.d;
        ActivityManager activityManager = kv7Var.b;
        int i3 = activityManager.isLowRamDevice() ? 2097152 : 4194304;
        r4Var.c = i3;
        int iRound = Math.round(activityManager.getMemoryClass() * 1048576 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = (DisplayMetrics) kv7Var.c.b;
        float f2 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        int iRound2 = Math.round(f2 * f);
        int iRound3 = Math.round(f2 * 2.0f);
        int i4 = iRound - i3;
        int i5 = iRound3 + iRound2;
        if (i5 <= i4) {
            r4Var.b = iRound3;
            r4Var.a = iRound2;
        } else {
            float f3 = i4 / (f + 2.0f);
            iRound3 = Math.round(2.0f * f3);
            r4Var.b = iRound3;
            iRound2 = Math.round(f3 * f);
            r4Var.a = iRound2;
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb.append(Formatter.formatFileSize(context2, iRound3));
            sb.append(", pool size: ");
            sb.append(Formatter.formatFileSize(context2, iRound2));
            sb.append(", byte array size: ");
            sb.append(Formatter.formatFileSize(context2, i3));
            sb.append(", memory class limited? ");
            sb.append(i5 > iRound);
            sb.append(", max size: ");
            sb.append(Formatter.formatFileSize(context2, iRound));
            sb.append(", memoryClass: ");
            sb.append(activityManager.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(activityManager.isLowRamDevice());
            Log.d("MemorySizeCalculator", sb.toString());
        }
        pt2 pt2Var = new pt2(22);
        int i6 = r4Var.a;
        ou0 cm7Var = i6 > 0 ? new cm7(i6) : new mm5();
        wx6 wx6Var = new wx6(r4Var.c);
        em7 em7Var = new em7(r4Var.b, 4);
        a aVar = new a(applicationContext, new ep4(em7Var, new o26(applicationContext), rf5Var2, rf5Var, new rf5(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 10000L, timeUnit, new SynchronousQueue(), new qf5(new gb(1), "source-unlimited", false))), rf5Var3), em7Var, cm7Var, wx6Var, new kt9(), pt2Var, mnfVar, q40Var, Collections.EMPTY_LIST, arrayList, generatedAppGlideModule, new h9d(gr9Var));
        applicationContext.registerComponentCallbacks(aVar);
        X = aVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        imc.e();
        this.b.j(0L);
        this.a.r();
        wx6 wx6Var = this.d;
        synchronized (wx6Var) {
            wx6Var.c(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        long j;
        imc.e();
        synchronized (this.g) {
            try {
                ArrayList arrayList = this.g;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((jt9) obj).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        em7 em7Var = this.b;
        em7Var.getClass();
        if (i >= 40) {
            em7Var.j(0L);
        } else if (i >= 20 || i == 15) {
            synchronized (em7Var) {
                j = em7Var.a;
            }
            em7Var.j(j / 2);
        }
        this.a.o(i);
        wx6 wx6Var = this.d;
        synchronized (wx6Var) {
            try {
                if (i >= 40) {
                    synchronized (wx6Var) {
                        wx6Var.c(0);
                    }
                } else if (i >= 20 || i == 15) {
                    wx6Var.c(wx6Var.a / 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}

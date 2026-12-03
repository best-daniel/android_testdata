package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gsf {
    public static ume k;
    public static final ine l;
    public final String a;
    public final String b;
    public final csf c;
    public final f4b d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        Objects.requireNonNull(objArr[0]);
        Objects.requireNonNull(objArr[1]);
        l = new ine(0, objArr);
    }

    public gsf(Context context, f4b f4bVar, csf csfVar, String str) {
        this.a = context.getPackageName();
        this.b = fx2.a(context);
        this.d = f4bVar;
        this.c = csfVar;
        tsf.y();
        this.g = str;
        pm7.Q();
        this.e = pm7.X(new d84(this, 8));
        pm7.Q();
        Objects.requireNonNull(f4bVar);
        this.f = pm7.X(new qef(f4bVar, 2));
        ine ineVar = l;
        this.h = ineVar.containsKey(str) ? xf4.d(context, (String) ineVar.get(str), false) : -1;
    }

    public static long a(double d, ArrayList arrayList) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * ((double) arrayList.size()))) - 1, 0))).longValue();
    }

    public final void b(esf esfVar, jlf jlfVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (d(jlfVar, jElapsedRealtime)) {
            this.i.put(jlfVar, Long.valueOf(jElapsedRealtime));
            dwd.a(1, new cn1(this, esfVar.zza(), jlfVar, c(), false, 7));
        }
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return d27.c.a(this.g);
    }

    public final boolean d(jlf jlfVar, long j) {
        HashMap map = this.i;
        return map.get(jlfVar) == null || j - ((Long) map.get(jlfVar)).longValue() > 30000;
    }
}

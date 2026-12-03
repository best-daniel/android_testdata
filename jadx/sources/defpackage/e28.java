package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e28 implements d28 {
    public final Context a;
    public cf3 b;
    public final mbb c = j.b(1.0f);
    public ekb d;

    public e28(Context context) {
        this.a = context;
    }

    @Override // defpackage.lh3
    public final Object fold(Object obj, bb5 bb5Var) {
        return bb5Var.invoke(obj, this);
    }

    @Override // defpackage.lh3
    public final jh3 get(kh3 kh3Var) {
        return jkf.j(this, kh3Var);
    }

    @Override // defpackage.lh3
    public final lh3 minusKey(kh3 kh3Var) {
        return jkf.q(this, kh3Var);
    }

    @Override // defpackage.d28
    public final float p() {
        jf3 jf3Var;
        zkb zkbVar;
        if (this.d == null) {
            Context context = this.a;
            q68 q68Var = j1d.a;
            synchronized (q68Var) {
                try {
                    Object objG = q68Var.g(context);
                    jf3Var = null;
                    if (objG == null) {
                        ContentResolver contentResolver = context.getContentResolver();
                        Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                        l21 l21VarA = a4f.a(-1, null, null, 6);
                        objG = qj1.h(new yp3(new aw(contentResolver, uriFor, new i1d(l21VarA, Handler.createAsync(Looper.getMainLooper())), l21VarA, context, null, 18), 5), qkf.b(), new qkb(Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                        q68Var.m(context, objG);
                    }
                    zkbVar = (zkb) objG;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.c.m(((Number) zkbVar.getValue()).floatValue());
            cf3 cf3Var = this.b;
            if (cf3Var == null) {
                oq3.j("MotionDurationScale scale factor requested before recomposer loop start");
                return 0.0f;
            }
            this.d = wye.e(cf3Var, null, null, new cy5(zkbVar, this, jf3Var, 13), 3);
        }
        return this.c.k();
    }

    @Override // defpackage.lh3
    public final lh3 plus(lh3 lh3Var) {
        return jkf.u(this, lh3Var);
    }
}

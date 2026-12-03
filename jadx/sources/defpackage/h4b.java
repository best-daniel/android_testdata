package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.pickle.client.platform.media.VideoTranscodeException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h4b {
    public final cr9 a;
    public final q93 b;
    public final Context c;
    public final String d;
    public final xub e;
    public final Set f;

    public h4b(Context context, String str, Set set, cr9 cr9Var, q93 q93Var) {
        set.getClass();
        wr9 wr9Var = new wr9(15, context, str);
        this.a = cr9Var;
        this.b = q93Var;
        this.c = context;
        this.d = str;
        this.e = new xub(wr9Var);
        this.f = set == j4b.a ? null : jv2.z0(set);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Object obj, kf3 kf3Var) throws VideoTranscodeException {
        g4b g4bVar;
        if (kf3Var instanceof g4b) {
            g4bVar = (g4b) kf3Var;
            int i = g4bVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                g4bVar.c = i - Integer.MIN_VALUE;
            } else {
                g4bVar = new g4b(this, kf3Var);
            }
        } else {
            g4bVar = new g4b(this, kf3Var);
        }
        Object objInvoke = g4bVar.a;
        int i2 = g4bVar.c;
        boolean z = true;
        if (i2 == 0) {
            mwc.g(objInvoke);
            g4bVar.c = 1;
            objInvoke = this.a.invoke(obj, g4bVar);
            zh3 zh3Var = zh3.a;
            if (objInvoke == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Boolean.FALSE;
        }
        xub xubVar = this.e;
        Set set = this.f;
        if (set == null) {
            Map<String, ?> all = ((SharedPreferences) xubVar.getValue()).getAll();
            all.getClass();
            if (all.isEmpty()) {
                z = false;
            }
        } else {
            Set set2 = set;
            SharedPreferences sharedPreferences = (SharedPreferences) xubVar.getValue();
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                z = false;
            } else {
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (sharedPreferences.contains((String) it.next())) {
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}

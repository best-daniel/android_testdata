package defpackage;

import android.os.Trace;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cr0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ cr0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w68 w68VarC;
        int i = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (i) {
            case 0:
                i6c i6cVar = (i6c) obj6;
                vv6 vv6Var = (vv6) obj5;
                List list = (List) obj4;
                su suVar = (su) obj3;
                p24 p24Var = (p24) obj2;
                v55 v55Var = (v55) obj;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    abb abbVarH = hbb.h();
                    w68 w68Var = abbVarH instanceof w68 ? (w68) abbVarH : null;
                    if (w68Var == null || (w68VarC = w68Var.C(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                    }
                    try {
                        abb abbVarJ = w68VarC.j();
                        try {
                            i6c i6cVarK = naf.k(i6cVar, vv6Var);
                            if (list == null) {
                                list = bn4.a;
                            }
                            v7 v7Var = new v7(suVar, i6cVarK, list, p24Var, v55Var);
                            v7Var.f();
                            v7Var.e();
                            abb.q(abbVarJ);
                            w68VarC.w().c();
                            w68VarC.c();
                            Trace.endSection();
                            return;
                        } catch (Throwable th) {
                            abb.q(abbVarJ);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            w68VarC.c();
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            default:
                ((v7) obj6).t((af1) obj5, (af1) obj4, (xsb) obj3, (xsb) obj2, (Map.Entry) obj);
                return;
        }
    }
}

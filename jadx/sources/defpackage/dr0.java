package defpackage;

import android.content.res.Resources;
import android.os.Trace;
import android.view.View;
import android.view.Window;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dr0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dr0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w68 w68VarC;
        int i = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (i) {
            case 0:
                i6c i6cVar = (i6c) obj5;
                vv6 vv6Var = (vv6) obj4;
                String str = (String) obj3;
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
                            bn4 bn4Var = bn4.a;
                            jo joVar = new jo(str, i6cVarK, bn4Var, bn4Var, v55Var, p24Var);
                            joVar.f();
                            joVar.e();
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
                bj4 bj4Var = (bj4) obj5;
                cxb cxbVar = (cxb) obj4;
                cxb cxbVar2 = (cxb) obj3;
                View view = (View) obj;
                Window window = ((g23) obj2).getWindow();
                window.getClass();
                Function1 function1 = cxbVar.d;
                Resources resources = view.getResources();
                resources.getClass();
                boolean zBooleanValue = ((Boolean) function1.invoke(resources)).booleanValue();
                Function1 function2 = cxbVar2.d;
                Resources resources2 = view.getResources();
                resources2.getClass();
                bj4Var.b(cxbVar, cxbVar2, window, view, zBooleanValue, ((Boolean) function2.invoke(resources2)).booleanValue());
                return;
        }
    }
}

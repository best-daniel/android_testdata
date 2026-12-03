package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cv3 implements vr9 {
    public final Context a;
    public final wi3 b;

    public cv3(Context context) {
        this.a = context;
        this.b = new wi3(context, 1);
    }

    @Override // defpackage.vr9
    public final void a(dq0 dq0Var) {
        int i = dq0Var.b;
    }

    @Override // defpackage.vr9
    public final dq0[] b(Handler handler, yt4 yt4Var, yt4 yt4Var2, yt4 yt4Var3, yt4 yt4Var4) {
        ArrayList arrayList = new ArrayList();
        Context context = this.a;
        jt7 jt7Var = new jt7(context);
        wi3 wi3Var = this.b;
        jt7Var.c = wi3Var;
        jt7Var.d = 5000L;
        jt7Var.e = handler;
        jt7Var.f = yt4Var;
        jt7Var.g = 50;
        crf.q(!jt7Var.b);
        Handler handler2 = jt7Var.e;
        crf.q((handler2 == null && jt7Var.f == null) || !(handler2 == null || jt7Var.f == null));
        jt7Var.b = true;
        arrayList.add(new lt7(jt7Var));
        xx1 xx1Var = new xx1();
        xx1Var.b = context;
        xx1Var.c = fd0.f;
        crf.q(!xx1Var.a);
        xx1Var.a = true;
        if (((zr2) xx1Var.d) == null) {
            xx1Var.d = new zr2(new te0[0]);
        }
        bg0 bg0Var = (bg0) xx1Var.f;
        pz0 pz0Var = (pz0) xx1Var.g;
        if (bg0Var == null) {
            if (pz0Var == null) {
                xx1Var.g = new pz0(context);
            }
            if (((ike) xx1Var.e) == null) {
                xx1Var.e = ike.f;
            }
            hxa hxaVar = new hxa(context, 7);
            fd0 fd0Var = context != null ? null : (fd0) xx1Var.c;
            Context context2 = (Context) hxaVar.b;
            if (context2 == null) {
                hxaVar.e = fd0Var;
            }
            pz0 pz0Var2 = (pz0) xx1Var.g;
            hxaVar.c = pz0Var2;
            hxaVar.d = (ike) xx1Var.e;
            if (pz0Var2 == null) {
                hxaVar.c = new pz0(context2);
            }
            xx1Var.f = new bg0(hxaVar);
        } else {
            crf.q(pz0Var == null);
            crf.q(((ike) xx1Var.e) == null);
        }
        arrayList.add(new ys7(this.a, wi3Var, handler, yt4Var2, new bs3(xx1Var)));
        arrayList.add(new r5c(yt4Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new ly7(yt4Var4, looper));
        }
        arrayList.add(new if1());
        gu0 gu0Var = new gu0();
        context.getClass();
        gu0Var.a = context;
        arrayList.add(new p46(gu0Var));
        return (dq0[]) arrayList.toArray(new dq0[0]);
    }
}

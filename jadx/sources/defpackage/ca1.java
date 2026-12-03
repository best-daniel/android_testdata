package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import livekit.org.webrtc.p;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ca1 extends zc1 {
    public final ba1 a;
    public final String b;

    public ca1(ba1 ba1Var, String str, be1 be1Var) {
        this.a = ba1Var;
        this.b = str;
    }

    @Override // defpackage.npc
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.npc
    public final void b(p pVar, Context context, wk1 wk1Var) {
        this.a.b(pVar, context, wk1Var);
    }

    @Override // defpackage.npc
    public final void c() {
        this.a.c();
    }

    @Override // defpackage.npc
    public final void d(int i, int i2, int i3) {
        this.a.d(i, i2, i3);
    }

    @Override // defpackage.zc1
    public final c8b e(int i, int i2) {
        List<wd1> listD = m0f.d(da1.f(this.b));
        ArrayList arrayList = new ArrayList(kv2.d(listD, 10));
        for (wd1 wd1Var : listD) {
            arrayList.add(new c8b(wd1Var.a, wd1Var.b));
        }
        c8b c8bVarA = yd1.a(i, i2, arrayList);
        c8bVarA.getClass();
        return c8bVarA;
    }
}

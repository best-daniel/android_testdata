package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f7b {
    public final /* synthetic */ int a;
    public final fqc b;

    public f7b() {
        this.a = 2;
        this.b = new h39();
    }

    public final qqc a(Context context, tv2 tv2Var, pqc pqcVar, Executor executor, long j, boolean z) {
        int i = this.a;
        fqc fqcVar = this.b;
        switch (i) {
            case 0:
                return new g7b(context, (hx3) fqcVar, tv2Var, pqcVar, executor, z);
            case 1:
                return new i58(context, (hx3) fqcVar, tv2Var, pqcVar, executor, z);
            default:
                try {
                    return ((f7b) f7b.class.getConstructor(fqc.class).newInstance((h39) fqcVar)).a(context, tv2Var, pqcVar, executor, j, z);
                } catch (Exception e) {
                    x21.q(e);
                    return null;
                }
        }
    }

    public /* synthetic */ f7b(hx3 hx3Var, int i) {
        this.a = i;
        this.b = hx3Var;
    }
}

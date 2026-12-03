package androidx.compose.runtime;

import defpackage.jq9;
import defpackage.qkf;
import defpackage.xh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements jq9 {
    public final xh3 a;

    public b(xh3 xh3Var) {
        this.a = xh3Var;
    }

    @Override // defpackage.jq9
    public final void a() {
        xh3 xh3Var = this.a;
        if (xh3Var instanceof i) {
            ((i) xh3Var).e();
        } else {
            qkf.c(xh3Var, new LeftCompositionCancellationException());
        }
    }

    @Override // defpackage.jq9
    public final void b() {
        xh3 xh3Var = this.a;
        if (xh3Var instanceof i) {
            ((i) xh3Var).e();
        } else {
            qkf.c(xh3Var, new LeftCompositionCancellationException());
        }
    }

    @Override // defpackage.jq9
    public final void d() {
    }
}

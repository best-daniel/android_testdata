package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g53 {
    public boolean a;
    public s44 b;
    public final yr c;
    public final y68 d;

    public g53(boolean z, s44 s44Var) {
        s44Var.getClass();
        this.a = z;
        this.b = s44Var;
        this.c = yl3.a(z ? 1.0f : 0.0f);
        this.d = j.f(Boolean.FALSE);
    }

    public final float a(boolean z) {
        if (((Boolean) ((tbb) this.d).getValue()).booleanValue()) {
            return ((Number) this.c.e()).floatValue();
        }
        return z ? 1.0f : 0.0f;
    }
}

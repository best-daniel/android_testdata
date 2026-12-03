package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cw6 extends t08 implements dw6 {
    public Function3 C1;

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        return (ks7) this.C1.invoke(ls7Var, fs7Var, new bd3(j));
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.C1 + ')';
    }
}

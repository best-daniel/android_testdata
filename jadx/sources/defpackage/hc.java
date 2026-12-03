package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hc extends mv6 implements bb5 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ob8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc(boolean z, ob8 ob8Var, int i) {
        super(2);
        this.a = z;
        this.b = ob8Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        ob8 ob8Var = this.b;
        yl3.b(this.a, ob8Var, (Composer) obj, 1);
        return iic.a;
    }
}

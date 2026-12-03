package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bq4 extends mv6 implements Function1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ma5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq4(boolean z, ma5 ma5Var) {
        super(1);
        this.a = z;
        this.b = ma5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((fw9) obj).e(!this.a && ((Boolean) this.b.invoke()).booleanValue());
        return iic.a;
    }
}

package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a76 extends kf3 {
    public File a;
    public o90 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ uue d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a76(uue uueVar, kf3 kf3Var) {
        super(kf3Var);
        this.d = uueVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.z(null, null, this);
    }
}

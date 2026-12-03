package defpackage;

import java.io.File;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class asc extends kf3 {
    public File a;
    public kpc b;
    public Function1 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ i08 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asc(i08 i08Var, kf3 kf3Var) {
        super(kf3Var);
        this.e = i08Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.G(null, null, null, null, null, null, this);
    }
}

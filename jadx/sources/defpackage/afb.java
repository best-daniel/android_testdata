package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class afb extends kf3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ tm6 Y;
    public int Z;
    public peb a;
    public Function1 b;
    public String c;
    public List d;
    public Map e;
    public HashSet f;
    public Iterator g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afb(tm6 tm6Var, kf3 kf3Var) {
        super(kf3Var);
        this.Y = tm6Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.h(null, null, null, this);
    }
}

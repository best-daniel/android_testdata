package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e07 implements xy6 {
    public final Function1 a;
    public final Function1 b;
    public final z23 c;

    public e07(Function1 function1, Function1 function2, z23 z23Var) {
        this.a = function1;
        this.b = function2;
        this.c = z23Var;
    }

    @Override // defpackage.xy6
    public final Function1 getKey() {
        return this.a;
    }

    @Override // defpackage.xy6
    public final Function1 getType() {
        return this.b;
    }
}

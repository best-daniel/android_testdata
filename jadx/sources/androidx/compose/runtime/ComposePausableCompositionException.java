package androidx.compose.runtime;

import defpackage.ava;
import defpackage.bn4;
import defpackage.g68;
import defpackage.jv2;
import defpackage.kv2;
import defpackage.n58;
import defpackage.tob;
import defpackage.xua;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class ComposePausableCompositionException extends RuntimeException {
    public final g68 a;
    public final g68 b;
    public final n58 c;
    public final int d;

    public ComposePausableCompositionException(g68 g68Var, g68 g68Var2, n58 n58Var, int i, Exception exc) {
        super(exc);
        this.a = g68Var;
        this.b = g68Var2;
        this.c = n58Var;
        this.d = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        List listM;
        StringBuilder sb = new StringBuilder("\n            |Failed to execute op number ");
        sb.append(this.d);
        sb.append(":\n            |");
        xua xuaVarC = ava.c(new a(this, null));
        if (xuaVarC.hasNext()) {
            Object next = xuaVarC.next();
            if (xuaVarC.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (xuaVarC.hasNext()) {
                    arrayList.add(xuaVarC.next());
                }
                listM = arrayList;
            } else {
                listM = kv2.m(next);
            }
        } else {
            listM = bn4.a;
        }
        sb.append(jv2.V(jv2.o0(50, listM), "\n", null, null, null, 62));
        sb.append("\n            ");
        return tob.f(sb.toString());
    }
}

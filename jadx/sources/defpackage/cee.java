package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cee extends y4e {
    public final u1e a;
    public final y5e b;
    public final z71 c;
    public final w4e d;

    public cee(z71 z71Var, y5e y5eVar, u1e u1eVar, w4e w4eVar) {
        crf.l(z71Var, "method");
        this.c = z71Var;
        crf.l(y5eVar, "headers");
        this.b = y5eVar;
        crf.l(u1eVar, "callOptions");
        this.a = u1eVar;
        crf.l(w4eVar, "pickDetailsConsumer");
        this.d = w4eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cee.class == obj.getClass()) {
            cee ceeVar = (cee) obj;
            if (jmf.a(this.a, ceeVar.a) && jmf.a(this.b, ceeVar.b) && jmf.a(this.c, ceeVar.c) && jmf.a(this.d, ceeVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.c);
        String strValueOf2 = String.valueOf(this.b);
        String strValueOf3 = String.valueOf(this.a);
        int length = strValueOf.length();
        StringBuilder sb = new StringBuilder(length + 17 + strValueOf2.length() + 13 + strValueOf3.length() + 1);
        qq6.o(sb, "[method=", strValueOf, " headers=", strValueOf2);
        return hh3.j(sb, " callOptions=", strValueOf3, ']');
    }
}

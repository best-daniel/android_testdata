package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g7e {
    public final f7e a;
    public final Object b;

    public g7e(f7e f7eVar, Object obj) {
        this.a = f7eVar;
        this.b = obj;
    }

    public final boolean a() {
        return this.a == null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g7e)) {
            return false;
        }
        g7e g7eVar = (g7e) obj;
        if (a() == g7eVar.a()) {
            return a() ? jmf.a(this.b, g7eVar.b) : jmf.a(this.a, g7eVar.a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        m30 m30VarG = fjf.g(this);
        f7e f7eVar = this.a;
        if (f7eVar == null) {
            m30VarG.f(this.b, "value");
        } else {
            m30VarG.f(f7eVar, "error");
        }
        return m30VarG.toString();
    }
}

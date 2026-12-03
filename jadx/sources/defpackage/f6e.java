package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f6e {
    public final f7e a;
    public final Object b;

    public f6e(f7e f7eVar) {
        this.b = null;
        crf.l(f7eVar, "status");
        this.a = f7eVar;
        crf.h(!f7eVar.g(), "cannot use OK status: %s", f7eVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f6e.class == obj.getClass()) {
            f6e f6eVar = (f6e) obj;
            if (jmf.a(this.a, f6eVar.a) && jmf.a(this.b, f6eVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        Object obj = this.b;
        if (obj != null) {
            m30 m30VarG = fjf.g(this);
            m30VarG.f(obj, "config");
            return m30VarG.toString();
        }
        m30 m30VarG2 = fjf.g(this);
        m30VarG2.f(this.a, "error");
        return m30VarG2.toString();
    }

    public f6e(Object obj) {
        this.b = obj;
        this.a = null;
    }
}

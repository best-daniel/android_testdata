package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eo5 extends td {
    public final int c;
    public final int d;
    public final fo1 e;
    public final wf f;

    public eo5(int i, int i2, fo1 fo1Var, wf wfVar) {
        this.c = i;
        this.d = i2;
        this.e = fo1Var;
        this.f = wfVar;
    }

    public final int e() {
        fo1 fo1Var = fo1.A1;
        int i = this.d;
        fo1 fo1Var2 = this.e;
        if (fo1Var2 == fo1Var) {
            return i;
        }
        if (fo1Var2 == fo1.Z) {
            return i + 5;
        }
        if (fo1Var2 == fo1.y1) {
            return i + 5;
        }
        if (fo1Var2 == fo1.z1) {
            return i + 5;
        }
        oq3.j("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eo5)) {
            return false;
        }
        eo5 eo5Var = (eo5) obj;
        return eo5Var.c == this.c && eo5Var.e() == e() && eo5Var.e == this.e && eo5Var.f == this.f;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.c), Integer.valueOf(this.d), this.e, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HMAC Parameters (variant: ");
        sb.append(this.e);
        sb.append(", hashType: ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.d);
        sb.append("-byte tags, and ");
        return ch0.h(this.c, "-byte key)", sb);
    }
}

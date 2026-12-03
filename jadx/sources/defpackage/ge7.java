package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ge7 {
    public final long a;
    public final float b;
    public final long c;

    public ge7(fe7 fe7Var) {
        this.a = fe7Var.a;
        this.b = fe7Var.b;
        this.c = fe7Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ge7)) {
            return false;
        }
        ge7 ge7Var = (ge7) obj;
        return this.a == ge7Var.a && this.b == ge7Var.b && this.c == ge7Var.c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}

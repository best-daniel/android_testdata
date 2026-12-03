package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aka {
    public static final aka b;
    public final i66 a;

    static {
        nn6 nn6Var = new nn6();
        nn6Var.a = i66.s(1, 5);
        b = new aka(nn6Var);
    }

    public aka(nn6 nn6Var) {
        this.a = (i66) nn6Var.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof aka) && this.a.equals(((aka) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}

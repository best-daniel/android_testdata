package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gu6 {
    public final Integer a;
    public final Set b;
    public final vn6 c;

    public gu6(Set set, vn6 vn6Var) {
        set.getClass();
        this.a = 5;
        this.b = set;
        this.c = vn6Var;
    }

    public final boolean equals(Object obj) {
        return obj instanceof gu6;
    }

    public final int hashCode() {
        return Long.hashCode(398591036L);
    }

    public final String toString() {
        Integer num = this.a;
        if (num == null) {
            return "398591036 without alias";
        }
        return "398591036 with alias " + num.intValue();
    }
}

package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f71 extends h71 {
    public final int a;

    public f71(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f71) {
            return this.a == ((f71) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a));
    }

    public final String toString() {
        return ch0.h(this.a, ")])", new StringBuilder("CallControlResult(Error[errorCode=("));
    }
}

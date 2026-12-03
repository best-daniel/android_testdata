package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fe extends td {
    public final int c;
    public final int d;
    public final ee e;

    public fe(int i, int i2, ee eeVar) {
        this.c = i;
        this.d = i2;
        this.e = eeVar;
    }

    public final int e() {
        ee eeVar = ee.f;
        int i = this.d;
        ee eeVar2 = this.e;
        if (eeVar2 == eeVar) {
            return i;
        }
        if (eeVar2 == ee.c) {
            return i + 5;
        }
        if (eeVar2 == ee.d) {
            return i + 5;
        }
        if (eeVar2 == ee.e) {
            return i + 5;
        }
        oq3.j("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fe)) {
            return false;
        }
        fe feVar = (fe) obj;
        return feVar.c == this.c && feVar.e() == e() && feVar.e == this.e;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.c), Integer.valueOf(this.d), this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AES-CMAC Parameters (variant: ");
        sb.append(this.e);
        sb.append(", ");
        sb.append(this.d);
        sb.append("-byte tags, and ");
        return ch0.h(this.c, "-byte key)", sb);
    }
}

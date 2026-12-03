package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class az7 {
    public final f08 a;
    public final int b;
    public final int c;
    public final int d;
    public final az7 e;
    public final int f;

    public az7(m30 m30Var, f08 f08Var, int i, int i2, int i3, az7 az7Var, bpc bpcVar) {
        this.a = f08Var;
        this.b = i;
        f08 f08Var2 = f08.BYTE;
        int i4 = (f08Var == f08Var2 || az7Var == null) ? i2 : az7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = az7Var;
        boolean z = false;
        int iA = az7Var != null ? az7Var.f : 0;
        if ((f08Var == f08Var2 && az7Var == null && i4 != 0) || (az7Var != null && i4 != az7Var.c)) {
            z = true;
        }
        iA = (az7Var == null || f08Var != az7Var.a || z) ? iA + f08Var.a(bpcVar) + 4 : iA;
        int iOrdinal = f08Var.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                iA += i3 != 1 ? 11 : 6;
            } else if (iOrdinal == 4) {
                iA += ((String) m30Var.c).substring(i, i3 + i).getBytes(((zg4) m30Var.d).a[i2].charset()).length * 8;
                if (z) {
                    iA += 12;
                }
            } else if (iOrdinal == 6) {
                iA += 13;
            }
        } else {
            iA += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
        }
        this.f = iA;
    }
}

package defpackage;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class du8 implements Comparable {
    public static final String b;
    public final e51 a;

    static {
        String str = File.separator;
        str.getClass();
        b = str;
    }

    public du8(e51 e51Var) {
        e51Var.getClass();
        this.a = e51Var;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iC = f.c(this);
        e51 e51Var = this.a;
        if (iC == -1) {
            iC = 0;
        } else if (iC < e51Var.d() && e51Var.i(iC) == 92) {
            iC++;
        }
        int iD = e51Var.d();
        int i = iC;
        while (iC < iD) {
            if (e51Var.i(iC) == 47 || e51Var.i(iC) == 92) {
                arrayList.add(e51Var.o(i, iC));
                i = iC + 1;
            }
            iC++;
        }
        if (i < e51Var.d()) {
            arrayList.add(e51Var.o(i, e51Var.d()));
        }
        return arrayList;
    }

    public final String b() {
        e51 e51Var = f.a;
        e51 e51VarP = this.a;
        int iK = e51.k(e51VarP, e51Var);
        if (iK == -1) {
            iK = e51.k(e51VarP, f.b);
        }
        if (iK != -1) {
            e51VarP = e51.p(e51VarP, iK + 1, 0, 2);
        } else if (f() != null && e51VarP.d() == 2) {
            e51VarP = e51.d;
        }
        return e51VarP.s();
    }

    public final du8 c() {
        e51 e51Var = f.d;
        e51 e51Var2 = this.a;
        if (rg6.d(e51Var2, e51Var)) {
            return null;
        }
        e51 e51Var3 = f.a;
        if (rg6.d(e51Var2, e51Var3)) {
            return null;
        }
        e51 e51Var4 = f.b;
        if (rg6.d(e51Var2, e51Var4)) {
            return null;
        }
        e51 e51Var5 = f.e;
        e51Var2.getClass();
        e51Var5.getClass();
        int iD = e51Var2.d();
        byte[] bArr = e51Var5.a;
        if (e51Var2.l(iD - bArr.length, e51Var5, bArr.length) && (e51Var2.d() == 2 || e51Var2.l(e51Var2.d() - 3, e51Var3, 1) || e51Var2.l(e51Var2.d() - 3, e51Var4, 1))) {
            return null;
        }
        int iK = e51.k(e51Var2, e51Var3);
        if (iK == -1) {
            iK = e51.k(e51Var2, e51Var4);
        }
        if (iK == 2 && f() != null) {
            if (e51Var2.d() == 3) {
                return null;
            }
            return new du8(e51.p(e51Var2, 0, 3, 1));
        }
        if (iK == 1) {
            e51Var4.getClass();
            if (e51Var2.l(0, e51Var4, e51Var4.d())) {
                return null;
            }
        }
        if (iK != -1 || f() == null) {
            if (iK == -1) {
                return new du8(e51Var);
            }
            return iK == 0 ? new du8(e51.p(e51Var2, 0, 1, 1)) : new du8(e51.p(e51Var2, 0, iK, 1));
        }
        if (e51Var2.d() == 2) {
            return null;
        }
        return new du8(e51.p(e51Var2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        du8 du8Var = (du8) obj;
        du8Var.getClass();
        return this.a.compareTo(du8Var.a);
    }

    public final du8 d(du8 du8Var) {
        du8Var.getClass();
        e51 e51Var = du8Var.a;
        int iC = f.c(this);
        e51 e51Var2 = this.a;
        du8 du8Var2 = iC == -1 ? null : new du8(e51Var2.o(0, iC));
        int iC2 = f.c(du8Var);
        if (!rg6.d(du8Var2, iC2 == -1 ? null : new du8(e51Var.o(0, iC2)))) {
            lb8.u("Paths of different roots cannot be relative to each other: ", this, " and ", du8Var);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = du8Var.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && rg6.d(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && e51Var2.d() == e51Var.d()) {
            return ir6.e(".");
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(f.e) != -1) {
            lb8.u("Impossible relative path to resolve: ", this, " and ", du8Var);
            return null;
        }
        if (rg6.d(e51Var, f.d)) {
            return this;
        }
        z11 z11Var = new z11();
        e51 e51VarB = f.b(du8Var);
        if (e51VarB == null && (e51VarB = f.b(this)) == null) {
            e51VarB = f.f(b);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            z11Var.x0(f.e);
            z11Var.x0(e51VarB);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            z11Var.x0((e51) arrayListA.get(i));
            z11Var.x0(e51VarB);
            i++;
        }
        return f.d(z11Var, false);
    }

    public final du8 e(String str) {
        str.getClass();
        z11 z11Var = new z11();
        z11Var.G0(str);
        return f.a(this, f.d(z11Var, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof du8) && rg6.d(((du8) obj).a, this.a);
    }

    public final Character f() {
        e51 e51Var = f.a;
        e51 e51Var2 = this.a;
        if (e51.g(e51Var2, e51Var) != -1 || e51Var2.d() < 2 || e51Var2.i(1) != 58) {
            return null;
        }
        char cI = (char) e51Var2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final File toFile() {
        return new File(this.a.s());
    }

    public final String toString() {
        return this.a.s();
    }
}

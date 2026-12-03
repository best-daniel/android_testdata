package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e6c extends w08 {
    public final String b;
    public final i6c c;
    public final v55 d;
    public final int e;
    public final boolean f;
    public final int g;
    public final int h;

    public e6c(String str, i6c i6cVar, v55 v55Var, int i, boolean z, int i2, int i3) {
        this.b = str;
        this.c = i6cVar;
        this.d = v55Var;
        this.e = i;
        this.f = z;
        this.g = i2;
        this.h = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e6c)) {
            return false;
        }
        e6c e6cVar = (e6c) obj;
        return rg6.d(this.b, e6cVar.b) && rg6.d(this.c, e6cVar.c) && rg6.d(this.d, e6cVar.d) && this.e == e6cVar.e && this.f == e6cVar.f && this.g == e6cVar.g && this.h == e6cVar.h;
    }

    @Override // defpackage.w08
    public final t08 f() {
        h6c h6cVar = new h6c();
        h6cVar.C1 = this.b;
        h6cVar.D1 = this.c;
        h6cVar.E1 = this.d;
        h6cVar.F1 = this.e;
        h6cVar.G1 = this.f;
        h6cVar.H1 = this.g;
        h6cVar.I1 = this.h;
        return h6cVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        boolean z;
        String str;
        String str2;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z3;
        boolean z4;
        v55 v55Var;
        v55 v55Var2;
        int i5;
        int i6;
        h6c h6cVar = (h6c) t08Var;
        h6cVar.getClass();
        i6c i6cVar = h6cVar.D1;
        boolean z5 = false;
        boolean z6 = true;
        i6c i6cVar2 = this.c;
        if (i6cVar2 != i6cVar) {
            if (!i6cVar2.a.b(i6cVar.a)) {
                z = true;
            }
            str = h6cVar.C1;
            str2 = this.b;
            if (!rg6.d(str, str2)) {
                h6cVar.C1 = str2;
                h6cVar.M1 = null;
                z5 = true;
            }
            z2 = !h6cVar.D1.c(i6cVar2);
            h6cVar.D1 = i6cVar2;
            i = h6cVar.I1;
            i2 = this.h;
            if (i != i2) {
                h6cVar.I1 = i2;
                z2 = true;
            }
            i3 = h6cVar.H1;
            i4 = this.g;
            if (i3 != i4) {
                h6cVar.H1 = i4;
                z2 = true;
            }
            z3 = h6cVar.G1;
            z4 = this.f;
            if (z3 != z4) {
                h6cVar.G1 = z4;
                z2 = true;
            }
            v55Var = h6cVar.E1;
            v55Var2 = this.d;
            if (!rg6.d(v55Var, v55Var2)) {
                h6cVar.E1 = v55Var2;
                z2 = true;
            }
            i5 = h6cVar.F1;
            i6 = this.e;
            if (i5 == i6) {
                z6 = z2;
            } else {
                h6cVar.F1 = i6;
            }
            if (z5 || z6) {
                sr8 sr8VarA1 = h6cVar.a1();
                String str3 = h6cVar.C1;
                i6c i6cVar3 = h6cVar.D1;
                v55 v55Var3 = h6cVar.E1;
                int i7 = h6cVar.F1;
                boolean z7 = h6cVar.G1;
                int i8 = h6cVar.H1;
                int i9 = h6cVar.I1;
                sr8VarA1.a = str3;
                sr8VarA1.b = i6cVar3;
                sr8VarA1.c = v55Var3;
                sr8VarA1.d = i7;
                sr8VarA1.e = z7;
                sr8VarA1.f = i8;
                sr8VarA1.g = i9;
                sr8VarA1.s = (sr8VarA1.s << 2) | 2;
                sr8VarA1.c();
            }
            if (h6cVar.B1) {
                if (z5 || (z && h6cVar.L1 != null)) {
                    gwe.d(h6cVar);
                }
                if (z5 || z6) {
                    v3f.e(h6cVar);
                    pof.b(h6cVar);
                }
                if (z) {
                    pof.b(h6cVar);
                }
            }
            return;
        }
        i6cVar2.getClass();
        z = false;
        str = h6cVar.C1;
        str2 = this.b;
        if (!rg6.d(str, str2)) {
            h6cVar.C1 = str2;
            h6cVar.M1 = null;
            z5 = true;
        }
        z2 = !h6cVar.D1.c(i6cVar2);
        h6cVar.D1 = i6cVar2;
        i = h6cVar.I1;
        i2 = this.h;
        if (i != i2) {
            h6cVar.I1 = i2;
            z2 = true;
        }
        i3 = h6cVar.H1;
        i4 = this.g;
        if (i3 != i4) {
            h6cVar.H1 = i4;
            z2 = true;
        }
        z3 = h6cVar.G1;
        z4 = this.f;
        if (z3 != z4) {
            h6cVar.G1 = z4;
            z2 = true;
        }
        v55Var = h6cVar.E1;
        v55Var2 = this.d;
        if (!rg6.d(v55Var, v55Var2)) {
            h6cVar.E1 = v55Var2;
            z2 = true;
        }
        i5 = h6cVar.F1;
        i6 = this.e;
        if (i5 == i6) {
            z6 = z2;
        } else {
            h6cVar.F1 = i6;
        }
        if (z5) {
            sr8 sr8VarA2 = h6cVar.a1();
            String str4 = h6cVar.C1;
            i6c i6cVar4 = h6cVar.D1;
            v55 v55Var4 = h6cVar.E1;
            int i10 = h6cVar.F1;
            boolean z8 = h6cVar.G1;
            int i11 = h6cVar.H1;
            int i12 = h6cVar.I1;
            sr8VarA2.a = str4;
            sr8VarA2.b = i6cVar4;
            sr8VarA2.c = v55Var4;
            sr8VarA2.d = i10;
            sr8VarA2.e = z8;
            sr8VarA2.f = i11;
            sr8VarA2.g = i12;
            sr8VarA2.s = (sr8VarA2.s << 2) | 2;
            sr8VarA2.c();
        } else {
            sr8 sr8VarA3 = h6cVar.a1();
            String str5 = h6cVar.C1;
            i6c i6cVar5 = h6cVar.D1;
            v55 v55Var5 = h6cVar.E1;
            int i13 = h6cVar.F1;
            boolean z9 = h6cVar.G1;
            int i14 = h6cVar.H1;
            int i15 = h6cVar.I1;
            sr8VarA3.a = str5;
            sr8VarA3.b = i6cVar5;
            sr8VarA3.c = v55Var5;
            sr8VarA3.d = i13;
            sr8VarA3.e = z9;
            sr8VarA3.f = i14;
            sr8VarA3.g = i15;
            sr8VarA3.s = (sr8VarA3.s << 2) | 2;
            sr8VarA3.c();
        }
        if (h6cVar.B1) {
            return;
        }
        if (z5) {
            gwe.d(h6cVar);
        } else {
            gwe.d(h6cVar);
        }
        if (z5) {
            v3f.e(h6cVar);
            pof.b(h6cVar);
        } else {
            v3f.e(h6cVar);
            pof.b(h6cVar);
        }
        if (z) {
            pof.b(h6cVar);
        }
    }

    public final int hashCode() {
        return (((ksb.i(px3.c(this.e, (this.d.hashCode() + oe9.f(this.c, this.b.hashCode() * 31, 31)) * 31, 31), 31, this.f) + this.g) * 31) + this.h) * 31;
    }
}

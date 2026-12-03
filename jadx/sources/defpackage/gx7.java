package defpackage;

import androidx.media3.common.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gx7 implements eu7, du7 {
    public eu7[] X;
    public s53 Y;
    public final eu7[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public du7 f;
    public gbc g;

    public gx7(tsf tsfVar, long[] jArr, eu7... eu7VarArr) {
        this.a = eu7VarArr;
        f45 f45Var = b66.b;
        up9 up9Var = up9.e;
        this.Y = new s53(up9Var, up9Var);
        this.c = new IdentityHashMap();
        this.X = new eu7[0];
        this.b = new boolean[eu7VarArr.length];
        for (int i = 0; i < eu7VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new u7c(eu7VarArr[i], j);
            }
        }
    }

    @Override // defpackage.eu7
    public final long a(long j) {
        boolean z = true;
        for (eu7 eu7Var : this.a) {
            z &= eu7Var.a(j) == j;
        }
        if (z) {
            return j;
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.du7
    public final void b(eu7 eu7Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(eu7Var);
        if (arrayList.isEmpty()) {
            eu7[] eu7VarArr = this.a;
            int i = 0;
            for (eu7 eu7Var2 : eu7VarArr) {
                i += eu7Var2.o().a;
            }
            fbc[] fbcVarArr = new fbc[i];
            int i2 = 0;
            for (int i3 = 0; i3 < eu7VarArr.length; i3++) {
                gbc gbcVarO = eu7VarArr[i3].o();
                int i4 = gbcVarO.a;
                int i5 = 0;
                while (i5 < i4) {
                    fbc fbcVarA = gbcVarO.a(i5);
                    int i6 = fbcVarA.a;
                    b[] bVarArr = new b[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        b bVar = fbcVarA.d[i7];
                        e75 e75VarA = bVar.a();
                        String str = bVar.n;
                        eu7[] eu7VarArr2 = eu7VarArr;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str2 = bVar.a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        e75VarA.a = sb.toString();
                        if (str != null) {
                            e75VarA.m = i3 + ":" + str;
                        }
                        bVarArr[i7] = new b(e75VarA);
                        i7++;
                        eu7VarArr = eu7VarArr2;
                    }
                    eu7[] eu7VarArr3 = eu7VarArr;
                    fbc fbcVar = new fbc(i3 + ":" + fbcVarA.b, bVarArr);
                    this.e.put(fbcVar, fbcVarA);
                    fbcVarArr[i2] = fbcVar;
                    i5++;
                    i2++;
                    eu7VarArr = eu7VarArr3;
                }
            }
            this.g = new gbc(fbcVarArr);
            du7 du7Var = this.f;
            du7Var.getClass();
            du7Var.b(this);
        }
    }

    @Override // defpackage.eu7
    public final long c(mu4[] mu4VarArr, boolean[] zArr, y8a[] y8aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr = new int[mu4VarArr.length];
        int[] iArr2 = new int[mu4VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = mu4VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            y8a y8aVar = y8aVarArr[i2];
            Integer num = y8aVar == null ? null : (Integer) identityHashMap.get(y8aVar);
            iArr[i2] = num == null ? -1 : num.intValue();
            mu4 mu4Var = mu4VarArr[i2];
            if (mu4Var != null) {
                String str = mu4Var.a().b;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = mu4VarArr.length;
        y8a[] y8aVarArr2 = new y8a[length2];
        y8a[] y8aVarArr3 = new y8a[mu4VarArr.length];
        mu4[] mu4VarArr2 = new mu4[mu4VarArr.length];
        eu7[] eu7VarArr = this.a;
        ArrayList arrayList = new ArrayList(eu7VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < eu7VarArr.length) {
            int i4 = i;
            while (i4 < mu4VarArr.length) {
                y8aVarArr3[i4] = iArr[i4] == i3 ? y8aVarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    mu4 mu4Var2 = mu4VarArr[i4];
                    mu4Var2.getClass();
                    fbc fbcVar = (fbc) this.e.get(mu4Var2.a());
                    fbcVar.getClass();
                    mu4VarArr2[i4] = new fx7(mu4Var2, fbcVar);
                } else {
                    mu4VarArr2[i4] = null;
                }
                i4++;
                iArr = iArr;
            }
            int[] iArr3 = iArr;
            eu7[] eu7VarArr2 = eu7VarArr;
            int i5 = i3;
            long jC = eu7VarArr2[i3].c(mu4VarArr2, zArr, y8aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jC;
            } else if (jC != j2) {
                oq3.j("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < mu4VarArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    y8a y8aVar2 = y8aVarArr3[i6];
                    y8aVar2.getClass();
                    y8aVarArr2[i6] = y8aVarArr3[i6];
                    identityHashMap.put(y8aVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr3[i6] == i5) {
                    crf.q(y8aVarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(eu7VarArr2[i5]);
            }
            i3 = i5 + 1;
            eu7VarArr = eu7VarArr2;
            iArr = iArr3;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(y8aVarArr2, i7, y8aVarArr, i7, length2);
        this.X = (eu7[]) arrayList.toArray(new eu7[i7]);
        this.Y = new s53(arrayList, q8f.z(arrayList, new b31(9)));
        return j2;
    }

    @Override // defpackage.eu7
    public final void d() {
        for (eu7 eu7Var : this.a) {
            eu7Var.d();
        }
    }

    @Override // defpackage.yua
    public final long e() {
        return this.Y.e();
    }

    @Override // defpackage.eu7
    public final long f(long j, kqa kqaVar) {
        eu7[] eu7VarArr = this.X;
        return (eu7VarArr.length > 0 ? eu7VarArr[0] : this.a[0]).f(j, kqaVar);
    }

    @Override // defpackage.eu7
    public final void g() {
        for (eu7 eu7Var : this.a) {
            eu7Var.g();
        }
    }

    @Override // defpackage.eu7
    public final long h(long j) {
        long jH = this.X[0].h(j);
        int i = 1;
        while (true) {
            eu7[] eu7VarArr = this.X;
            if (i >= eu7VarArr.length) {
                return jH;
            }
            if (eu7VarArr[i].h(jH) != jH) {
                oq3.j("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    @Override // defpackage.eu7
    public final void i(long j) {
        for (eu7 eu7Var : this.X) {
            eu7Var.i(j);
        }
    }

    @Override // defpackage.yua
    public final boolean j() {
        return this.Y.j();
    }

    @Override // defpackage.du7
    public final void k(yua yuaVar) {
        du7 du7Var = this.f;
        du7Var.getClass();
        du7Var.k(this);
    }

    @Override // defpackage.eu7
    public final long l() {
        long j;
        eu7 eu7Var;
        eu7[] eu7VarArr = this.X;
        int length = eu7VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            eu7 eu7Var2 = eu7VarArr[i];
            long jL = eu7Var2.l();
            if (jL == j2) {
                j = j2;
                if (j3 != j && eu7Var2.h(j3) != j3) {
                    oq3.j("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                eu7[] eu7VarArr2 = this.X;
                int length2 = eu7VarArr2.length;
                int i2 = 0;
                while (true) {
                    j = j2;
                    if (i2 >= length2 || (eu7Var = eu7VarArr2[i2]) == eu7Var2) {
                        break;
                    }
                    if (eu7Var.h(jL) != jL) {
                        oq3.j("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i2++;
                    j2 = j;
                }
                j3 = jL;
            } else {
                j = j2;
                if (jL != j3) {
                    oq3.j("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override // defpackage.eu7
    public final void m(du7 du7Var, long j) {
        this.f = du7Var;
        ArrayList arrayList = this.d;
        eu7[] eu7VarArr = this.a;
        Collections.addAll(arrayList, eu7VarArr);
        for (eu7 eu7Var : eu7VarArr) {
            eu7Var.m(this, j);
        }
    }

    @Override // defpackage.eu7
    public final gbc o() {
        gbc gbcVar = this.g;
        gbcVar.getClass();
        return gbcVar;
    }

    @Override // defpackage.yua
    public final boolean p(ge7 ge7Var) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return this.Y.p(ge7Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((eu7) arrayList.get(i)).p(ge7Var);
        }
        return false;
    }

    @Override // defpackage.yua
    public final long q() {
        return this.Y.q();
    }

    @Override // defpackage.yua
    public final void r(long j) {
        this.Y.r(j);
    }
}

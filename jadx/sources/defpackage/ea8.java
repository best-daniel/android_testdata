package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ea8 extends ba8 implements Iterable, yp6 {
    public static final /* synthetic */ int B1 = 0;
    public String A1;
    public final qhb Z;
    public int y1;
    public String z1;

    public ea8(ga8 ga8Var) {
        super(ga8Var);
        this.Z = new qhb(0);
    }

    @Override // defpackage.ba8
    public final z98 c(i46 i46Var) {
        return l(i46Var, false, this);
    }

    @Override // defpackage.ba8
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ea8) || !super.equals(obj)) {
            return false;
        }
        qhb qhbVar = this.Z;
        int iG = qhbVar.g();
        ea8 ea8Var = (ea8) obj;
        qhb qhbVar2 = ea8Var.Z;
        if (iG != qhbVar2.g() || this.y1 != ea8Var.y1) {
            return false;
        }
        for (ba8 ba8Var : (lc3) zua.d(new x2(qhbVar, 3))) {
            if (!ba8Var.equals(ymf.e(qhbVar2, ba8Var.f))) {
                return false;
            }
        }
        return true;
    }

    public final ba8 h(String str, boolean z) {
        Object next;
        ea8 ea8Var;
        ba8 ba8Var;
        str.getClass();
        Iterator it = ((lc3) zua.d(new x2(this.Z, 3))).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ba8Var = (ba8) next;
            if (zob.l(ba8Var.g, str, false)) {
                break;
            }
        } while (ba8Var.f(str) == null);
        ba8 ba8Var2 = (ba8) next;
        if (ba8Var2 != null) {
            return ba8Var2;
        }
        if (!z || (ea8Var = this.b) == null || sob.K(str)) {
            return null;
        }
        return ea8Var.h(str, true);
    }

    @Override // defpackage.ba8
    public final int hashCode() {
        int iD = this.y1;
        qhb qhbVar = this.Z;
        int iG = qhbVar.g();
        for (int i = 0; i < iG; i++) {
            iD = (((iD * 31) + qhbVar.d(i)) * 31) + ((ba8) qhbVar.h(i)).hashCode();
        }
        return iD;
    }

    public final ba8 i(int i, ea8 ea8Var, boolean z, ba8 ba8Var) {
        qhb qhbVar = this.Z;
        ba8 ba8VarI = (ba8) ymf.e(qhbVar, i);
        if (ba8Var != null) {
            if (rg6.d(ba8VarI, ba8Var) && rg6.d(ba8VarI.b, ba8Var.b)) {
                return ba8VarI;
            }
            ba8VarI = null;
        } else if (ba8VarI != null) {
            return ba8VarI;
        }
        if (z) {
            Iterator it = ((lc3) zua.d(new x2(qhbVar, 3))).iterator();
            do {
                if (!it.hasNext()) {
                    ba8VarI = null;
                    break;
                }
                ba8 ba8Var2 = (ba8) it.next();
                ba8VarI = (!(ba8Var2 instanceof ea8) || ba8Var2.equals(ea8Var)) ? null : ((ea8) ba8Var2).i(i, this, true, ba8Var);
            } while (ba8VarI == null);
        }
        if (ba8VarI != null) {
            return ba8VarI;
        }
        ea8 ea8Var2 = this.b;
        if (ea8Var2 == null || ea8Var2.equals(ea8Var)) {
            return null;
        }
        ea8 ea8Var3 = this.b;
        ea8Var3.getClass();
        return ea8Var3.i(i, this, z, ba8Var);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new da8(this);
    }

    public final z98 l(i46 i46Var, boolean z, ea8 ea8Var) {
        z98 z98VarL;
        z98 z98VarC = super.c(i46Var);
        ArrayList arrayList = new ArrayList();
        da8 da8Var = new da8(this);
        while (true) {
            z98VarL = null;
            if (!da8Var.hasNext()) {
                break;
            }
            ba8 ba8Var = (ba8) da8Var.next();
            z98VarL = rg6.d(ba8Var, ea8Var) ? null : ba8Var.c(i46Var);
            if (z98VarL != null) {
                arrayList.add(z98VarL);
            }
        }
        z98 z98Var = (z98) jv2.Y(arrayList);
        ea8 ea8Var2 = this.b;
        if (ea8Var2 != null && z && !ea8Var2.equals(ea8Var)) {
            z98VarL = ea8Var2.l(i46Var, true, this);
        }
        return (z98) jv2.Y(x40.v(new z98[]{z98VarC, z98Var, z98VarL}));
    }

    public final z98 n(String str, boolean z, ea8 ea8Var) {
        z98 z98VarN;
        z98 z98VarF = f(str);
        ArrayList arrayList = new ArrayList();
        da8 da8Var = new da8(this);
        while (true) {
            z98VarN = null;
            if (!da8Var.hasNext()) {
                break;
            }
            ba8 ba8Var = (ba8) da8Var.next();
            if (!rg6.d(ba8Var, ea8Var)) {
                z98VarN = ba8Var instanceof ea8 ? ((ea8) ba8Var).n(str, false, this) : ba8Var.f(str);
            }
            if (z98VarN != null) {
                arrayList.add(z98VarN);
            }
        }
        z98 z98Var = (z98) jv2.Y(arrayList);
        ea8 ea8Var2 = this.b;
        if (ea8Var2 != null && z && !ea8Var2.equals(ea8Var)) {
            z98VarN = ea8Var2.n(str, true, this);
        }
        return (z98) jv2.Y(x40.v(new z98[]{z98VarF, z98Var, z98VarN}));
    }

    @Override // defpackage.ba8
    public final String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        String str = this.A1;
        ba8 ba8VarH = (str == null || sob.K(str)) ? null : h(str, true);
        if (ba8VarH == null) {
            ba8VarH = i(this.y1, this, false, null);
        }
        sb.append(" startDestination=");
        if (ba8VarH == null) {
            String str2 = this.A1;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = this.z1;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(this.y1));
                }
            }
        } else {
            sb.append("{");
            sb.append(ba8VarH.toString());
            sb.append("}");
        }
        return sb.toString();
    }
}

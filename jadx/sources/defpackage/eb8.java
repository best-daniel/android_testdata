package defpackage;

import io.jsonwebtoken.JwtParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eb8 {
    public final clb a = anf.a(fb8.b);
    public final clb b;
    public final am9 c;
    public final f40 d;
    public final f40 e;
    public ab8 f;
    public int g;
    public db8 h;
    public final LinkedHashSet i;
    public final LinkedHashSet j;
    public final LinkedHashSet k;
    public boolean l;
    public boolean m;
    public boolean n;

    public eb8() {
        clb clbVarA = anf.a(new bb8());
        this.b = clbVarA;
        this.c = qj1.c(clbVarA);
        this.d = new f40();
        this.e = new f40();
        this.i = new LinkedHashSet();
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
    }

    public final void a(ya8 ya8Var, db8 db8Var, int i) {
        LinkedHashSet linkedHashSet;
        boolean z;
        if (db8Var.a != null) {
            StringBuilder sb = new StringBuilder("Input '");
            sb.append(db8Var);
            ya8 ya8Var2 = db8Var.a;
            sb.append("' is already added to dispatcher ");
            sb.append(ya8Var2);
            sb.append(JwtParser.SEPARATOR_CHAR);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i != 0) {
            linkedHashSet = i != 1 ? this.i : this.j;
        } else {
            linkedHashSet = this.k;
        }
        linkedHashSet.add(db8Var);
        db8Var.a = ya8Var;
        ((bb8) this.c.a.getValue()).getClass();
        if (i != 0) {
            z = i != 1 ? this.n : this.l;
        } else {
            z = this.m;
        }
        db8Var.b(z);
    }

    public final void b() {
        boolean z;
        boolean z2;
        bb8 bb8Var;
        f40 f40Var = this.d;
        if (!f40Var.isEmpty()) {
            Iterator it = f40Var.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((ab8) it.next()).b) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        f40 f40Var2 = this.e;
        if (!f40Var2.isEmpty()) {
            Iterator it2 = f40Var2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                } else if (((ab8) it2.next()).b) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        boolean z3 = z || z2;
        boolean z4 = this.m != z;
        boolean z5 = this.l != z2;
        boolean z6 = this.n != z3;
        LinkedHashSet linkedHashSet = this.k;
        if (z4) {
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                ((db8) it3.next()).b(z);
            }
        }
        LinkedHashSet linkedHashSet2 = this.j;
        if (z5) {
            Iterator it4 = linkedHashSet2.iterator();
            while (it4.hasNext()) {
                ((db8) it4.next()).b(z2);
            }
        }
        LinkedHashSet linkedHashSet3 = this.i;
        if (z6) {
            Iterator it5 = linkedHashSet3.iterator();
            while (it5.hasNext()) {
                ((db8) it5.next()).b(z3);
            }
        }
        this.m = z;
        this.l = z2;
        this.n = z3;
        ab8 ab8VarC = this.f;
        if (ab8VarC == null) {
            ab8VarC = c(0);
        }
        ab8 ab8VarC2 = this.f;
        if (ab8VarC2 == null) {
            ab8VarC2 = c(0);
        }
        if (rg6.d(ab8VarC2, ab8VarC)) {
            if (ab8VarC2 == null) {
                bb8Var = new bb8();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it6 = f40Var.iterator();
                while (it6.hasNext()) {
                    boolean z7 = ((ab8) it6.next()).b;
                }
                Iterator<E> it7 = f40Var2.iterator();
                while (it7.hasNext()) {
                    boolean z8 = ((ab8) it7.next()).b;
                }
                plf plfVar = ab8VarC2.a;
                m57 m57VarE = kv2.e();
                ov2.A(m57VarE, arrayList);
                m57VarE.add(plfVar);
                ov2.A(m57VarE, bn4.a);
                bb8Var = new bb8(kv2.c(m57VarE), arrayList.size());
            }
            clb clbVar = this.b;
            if (rg6.d((bb8) clbVar.getValue(), bb8Var)) {
                return;
            }
            clbVar.k(null, bb8Var);
            Iterator it8 = linkedHashSet.iterator();
            while (it8.hasNext()) {
                ((db8) it8.next()).getClass();
            }
            Iterator it9 = linkedHashSet2.iterator();
            while (it9.hasNext()) {
                ((db8) it9.next()).getClass();
            }
            Iterator it10 = linkedHashSet3.iterator();
            while (it10.hasNext()) {
                ((db8) it10.next()).getClass();
            }
        }
    }

    public final ab8 c(int i) {
        Object next;
        Object next2;
        f40 f40Var = this.e;
        f40 f40Var2 = this.d;
        Object obj = null;
        if (i == -1) {
            Iterator it = f40Var2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((ab8) next).b);
            ab8 ab8Var = (ab8) next;
            if (ab8Var != null) {
                return ab8Var;
            }
            for (Object obj2 : f40Var) {
                if (((ab8) obj2).b) {
                    obj = obj2;
                    break;
                }
            }
            return (ab8) obj;
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
            }
            Iterator it2 = f40Var2.iterator();
            while (it2.hasNext()) {
                ((ab8) it2.next()).getClass();
            }
            Iterator it3 = f40Var.iterator();
            while (it3.hasNext()) {
                ((ab8) it3.next()).getClass();
            }
            return null;
        }
        Iterator it4 = f40Var2.iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
        } while (!((ab8) next2).b);
        ab8 ab8Var2 = (ab8) next2;
        if (ab8Var2 != null) {
            return ab8Var2;
        }
        for (Object obj3 : f40Var) {
            if (((ab8) obj3).b) {
                obj = obj3;
                break;
            }
        }
        return (ab8) obj;
    }
}

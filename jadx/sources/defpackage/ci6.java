package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ci6 implements yk3 {
    public ArrayList a;

    public ci6(int i, boolean z) {
        switch (i) {
            case 2:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList(32);
                break;
        }
    }

    @Override // defpackage.yk3
    public long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((zk3) arrayList.get(0)).b) {
            return ((zk3) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((zk3) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((zk3) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((zk3) yxe.e(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // defpackage.yk3
    public boolean b(zk3 zk3Var, long j) {
        boolean z;
        ArrayList arrayList = this.a;
        long j2 = zk3Var.b;
        crf.f(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = zk3Var.d;
            if (j3 == -9223372036854775807L || j < j3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((zk3) arrayList.get(size)).b) {
                arrayList.add(size + 1, zk3Var);
                return z;
            }
            if (((zk3) arrayList.get(size)).b <= j) {
                z = false;
            }
        }
        arrayList.add(0, zk3Var);
        return z;
    }

    @Override // defpackage.yk3
    public b66 c(long j) {
        int iJ = j(j);
        if (iJ == 0) {
            f45 f45Var = b66.b;
            return up9.e;
        }
        zk3 zk3Var = (zk3) this.a.get(iJ - 1);
        long j2 = zk3Var.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return zk3Var.a;
        }
        f45 f45Var2 = b66.b;
        return up9.e;
    }

    @Override // defpackage.yk3
    public void clear() {
        this.a.clear();
    }

    @Override // defpackage.yk3
    public long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((zk3) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((zk3) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                zk3 zk3Var = (zk3) arrayList.get(i - 1);
                long j3 = zk3Var.d;
                return (j3 == -9223372036854775807L || j3 > j) ? zk3Var.b : j3;
            }
        }
        zk3 zk3Var2 = (zk3) yxe.e(arrayList);
        long j4 = zk3Var2.d;
        return (j4 == -9223372036854775807L || j < j4) ? zk3Var2.b : j4;
    }

    @Override // defpackage.yk3
    public void e(long j) {
        ArrayList arrayList = this.a;
        int iJ = j(j);
        if (iJ == 0) {
            return;
        }
        long j2 = ((zk3) arrayList.get(iJ - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            iJ--;
        }
        arrayList.subList(0, iJ).clear();
    }

    public void f(Object obj) {
        ArrayList arrayList = this.a;
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public void g() {
        this.a.add(lu8.c);
    }

    public void h(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new mu8(f, f2, f3, f4, f5, f6));
    }

    public void i(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new uu8(f, f2, f3, f4, f5, f6));
    }

    public int j(long j) {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            if (j < ((zk3) arrayList.get(i)).b) {
                return i;
            }
        }
        return arrayList.size();
    }

    public void k(float f, float f2) {
        this.a.add(new wu8(f, f2));
    }

    public void l(float f, float f2) {
        this.a.add(new pu8(f, f2));
    }

    public void m(float f, float f2, float f3, float f4) {
        this.a.add(new zu8(f, f2, f3, f4));
    }

    public ci6(int i) {
        this.a = new ArrayList(i);
    }
}

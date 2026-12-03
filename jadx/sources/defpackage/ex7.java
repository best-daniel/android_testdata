package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ex7 implements yk3 {
    public static final i63 b = new i63(new u31(new b31(7), h98.b), new u31(new b31(8), h98.d));
    public final ArrayList a = new ArrayList();

    @Override // defpackage.yk3
    public final long a(long j) {
        int i = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j2 = ((zk3) arrayList.get(i)).b;
            long j3 = ((zk3) arrayList.get(i)).d;
            if (j < j2) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j2);
                    break;
                }
                jMin = j2;
                break;
            }
            if (j < j3) {
                jMin = jMin == -9223372036854775807L ? j3 : Math.min(jMin, j3);
            }
            i++;
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.yk3
    public final boolean b(zk3 zk3Var, long j) {
        long j2 = zk3Var.b;
        crf.f(j2 != -9223372036854775807L);
        crf.f(zk3Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < zk3Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((zk3) arrayList.get(size)).b) {
                arrayList.add(size + 1, zk3Var);
                return z;
            }
        }
        arrayList.add(0, zk3Var);
        return z;
    }

    @Override // defpackage.yk3
    public final b66 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((zk3) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    zk3 zk3Var = (zk3) arrayList.get(i);
                    if (j >= zk3Var.b && j < zk3Var.d) {
                        arrayList2.add(zk3Var);
                    }
                    if (j < zk3Var.b) {
                        break;
                    }
                }
                up9 up9VarZ = b66.z(arrayList2, b);
                x56 x56VarO = b66.o();
                for (int i2 = 0; i2 < up9VarZ.d; i2++) {
                    x56VarO.d(((zk3) up9VarZ.get(i2)).a);
                }
                return x56VarO.g();
            }
        }
        f45 f45Var = b66.b;
        return up9.e;
    }

    @Override // defpackage.yk3
    public final void clear() {
        this.a.clear();
    }

    @Override // defpackage.yk3
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((zk3) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long jMax = ((zk3) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j2 = ((zk3) arrayList.get(i)).b;
            long j3 = ((zk3) arrayList.get(i)).d;
            if (j3 > j) {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            } else {
                jMax = Math.max(jMax, j3);
            }
        }
        return jMax;
    }

    @Override // defpackage.yk3
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((zk3) arrayList.get(i)).b;
            if (j > j2 && j > ((zk3) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}

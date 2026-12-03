package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class al3 implements lrb {
    public static final u31 c = new u31(new b31(4), h98.b);
    public final b66 a;
    public final long[] b;

    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    public al3(up9 up9Var) {
        int i = up9Var.d;
        int i2 = 0;
        long j = -9223372036854775807L;
        if (i == 1) {
            zk3 zk3Var = (zk3) yxe.f(up9Var);
            long j2 = zk3Var.b;
            long j3 = zk3Var.c;
            long j4 = j2 == -9223372036854775807L ? 0L : j2;
            b66 b66Var = zk3Var.a;
            if (j3 == -9223372036854775807L) {
                this.a = b66.u(b66Var);
                this.b = new long[]{j4};
                return;
            } else {
                f45 f45Var = b66.b;
                this.a = b66.v(b66Var, up9.e);
                this.b = new long[]{j4, j3 + j4};
                return;
            }
        }
        long[] jArr = new long[i * 2];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        up9 up9VarZ = b66.z(up9Var, c);
        int i3 = 0;
        while (i2 < up9VarZ.d) {
            zk3 zk3Var2 = (zk3) up9VarZ.get(i2);
            long j5 = zk3Var2.b;
            long j6 = zk3Var2.c;
            b66 b66Var2 = zk3Var2.a;
            j5 = j5 == j ? 0L : j5;
            long j7 = j5 + j6;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j8 = this.b[i4];
                if (j8 < j5) {
                    this.b[i3] = j5;
                    arrayList.add(b66Var2);
                    i3++;
                } else if (j8 == j5 && ((b66) arrayList.get(i4)).isEmpty()) {
                    arrayList.set(i4, b66Var2);
                } else {
                    q8f.B("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.b[i4] = j5;
                    arrayList.set(i4, b66Var2);
                }
            } else {
                this.b[i3] = j5;
                arrayList.add(b66Var2);
                i3++;
            }
            if (j6 != j) {
                this.b[i3] = j7;
                arrayList.add(up9.e);
                i3++;
            }
            i2++;
            j = j;
        }
        this.a = b66.q(arrayList);
    }

    @Override // defpackage.lrb
    public final int a(long j) {
        int iA = mmc.a(this.b, j, false);
        if (iA < this.a.size()) {
            return iA;
        }
        return -1;
    }

    @Override // defpackage.lrb
    public final long b(int i) {
        crf.f(i < this.a.size());
        return this.b[i];
    }

    @Override // defpackage.lrb
    public final List c(long j) {
        int iD = mmc.d(this.b, j, false);
        if (iD != -1) {
            return (b66) this.a.get(iD);
        }
        f45 f45Var = b66.b;
        return up9.e;
    }

    @Override // defpackage.lrb
    public final int e() {
        return this.a.size();
    }
}

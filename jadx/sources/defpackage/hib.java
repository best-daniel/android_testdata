package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hib extends wye {
    public final os8 b = new os8();
    public final rn1 c = new rn1();
    public l8c d;

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    @Override // defpackage.wye
    public final zx7 c(fy7 fy7Var, ByteBuffer byteBuffer) {
        xx7 jibVar;
        long j;
        long j2;
        os8 os8Var = this.b;
        rn1 rn1Var = this.c;
        l8c l8cVar = this.d;
        if (l8cVar != null) {
            long j3 = fy7Var.Z;
            synchronized (l8cVar) {
                j2 = l8cVar.b;
            }
            if (j3 != j2) {
                l8c l8cVar2 = new l8c(fy7Var.g);
                this.d = l8cVar2;
                l8cVar2.a(fy7Var.g - fy7Var.Z);
            }
        } else {
            l8c l8cVar3 = new l8c(fy7Var.g);
            this.d = l8cVar3;
            l8cVar3.a(fy7Var.g - fy7Var.Z);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        os8Var.K(bArrArray, iLimit);
        rn1Var.l(bArrArray, iLimit);
        rn1Var.o(39);
        long jG = (((long) rn1Var.g(1)) << 32) | ((long) rn1Var.g(32));
        rn1Var.o(20);
        int iG = rn1Var.g(12);
        int iG2 = rn1Var.g(8);
        os8Var.N(14);
        if (iG2 == 0) {
            jibVar = new jib();
        } else if (iG2 == 255) {
            long jB = os8Var.B();
            int i = iG - 4;
            os8Var.k(new byte[i], 0, i);
            jibVar = new ha9(jB, 0, jG);
        } else if (iG2 == 4) {
            int iZ = os8Var.z();
            ArrayList arrayList = new ArrayList(iZ);
            for (int i2 = 0; i2 < iZ; i2++) {
                os8Var.B();
                boolean z = (os8Var.z() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int iZ2 = os8Var.z();
                    boolean z2 = (iZ2 & 64) != 0;
                    boolean z3 = (iZ2 & 32) != 0;
                    if (z2) {
                        os8Var.B();
                    }
                    if (!z2) {
                        int iZ3 = os8Var.z();
                        ArrayList arrayList3 = new ArrayList(iZ3);
                        for (int i3 = 0; i3 < iZ3; i3++) {
                            os8Var.z();
                            os8Var.B();
                            arrayList3.add(new oo6(10));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        os8Var.z();
                        os8Var.B();
                    }
                    os8Var.G();
                    os8Var.z();
                    os8Var.z();
                }
                arrayList.add(new d26(arrayList2));
            }
            jibVar = new kib(arrayList);
        } else if (iG2 == 5) {
            l8c l8cVar4 = this.d;
            os8Var.B();
            boolean z4 = (os8Var.z() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int iZ4 = os8Var.z();
                boolean z5 = (iZ4 & 64) != 0;
                boolean z6 = (iZ4 & 32) != 0;
                boolean z7 = (iZ4 & 16) != 0;
                long jD = (!z5 || z7) ? -9223372036854775807L : ha9.d(jG, os8Var);
                if (!z5) {
                    int iZ5 = os8Var.z();
                    ArrayList arrayList4 = new ArrayList(iZ5);
                    for (int i4 = 0; i4 < iZ5; i4++) {
                        os8Var.z();
                        l8cVar4.b(!z7 ? ha9.d(jG, os8Var) : -9223372036854775807L);
                        arrayList4.add(new vm6(10));
                    }
                    list = arrayList4;
                }
                if (z6) {
                    os8Var.z();
                    os8Var.B();
                }
                os8Var.G();
                os8Var.z();
                os8Var.z();
                j = jD;
            }
            jibVar = new iib(j, l8cVar4.b(j), list);
        } else if (iG2 != 6) {
            jibVar = null;
        } else {
            l8c l8cVar5 = this.d;
            long jD2 = ha9.d(jG, os8Var);
            jibVar = new ha9(jD2, 1, l8cVar5.b(jD2));
        }
        return jibVar == null ? new zx7(new xx7[0]) : new zx7(jibVar);
    }
}

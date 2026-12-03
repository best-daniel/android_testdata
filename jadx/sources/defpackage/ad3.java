package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ad3 extends zc3 {
    public ko1[] A0;
    public ko1[] B0;
    public int C0;
    public boolean D0;
    public boolean E0;
    public WeakReference F0;
    public WeakReference G0;
    public WeakReference H0;
    public WeakReference I0;
    public final HashSet J0;
    public final oq0 K0;
    public ArrayList p0 = new ArrayList();
    public final b20 q0;
    public final my3 r0;
    public int s0;
    public jd9 t0;
    public boolean u0;
    public final s47 v0;
    public int w0;
    public int x0;
    public int y0;
    public int z0;

    public ad3() {
        b20 b20Var = new b20();
        b20Var.a = new ArrayList();
        b20Var.b = new oq0();
        b20Var.c = this;
        this.q0 = b20Var;
        my3 my3Var = new my3();
        my3Var.b = true;
        my3Var.c = true;
        my3Var.d = new ArrayList();
        new ArrayList();
        my3Var.g = null;
        my3Var.h = new oq0();
        my3Var.i = new ArrayList();
        my3Var.e = this;
        my3Var.f = this;
        this.r0 = my3Var;
        this.t0 = null;
        this.u0 = false;
        this.v0 = new s47();
        this.y0 = 0;
        this.z0 = 0;
        this.A0 = new ko1[4];
        this.B0 = new ko1[4];
        this.C0 = 257;
        this.D0 = false;
        this.E0 = false;
        this.F0 = null;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = new HashSet();
        this.K0 = new oq0();
    }

    public static void R(zc3 zc3Var, jd9 jd9Var, oq0 oq0Var) {
        int i;
        int i2;
        if (jd9Var == null) {
            return;
        }
        int i3 = zc3Var.f0;
        int[] iArr = zc3Var.t;
        if (i3 == 8 || (zc3Var instanceof pj5) || (zc3Var instanceof jp0)) {
            oq0Var.e = 0;
            oq0Var.f = 0;
            return;
        }
        int[] iArr2 = zc3Var.o0;
        oq0Var.a = iArr2[0];
        oq0Var.b = iArr2[1];
        oq0Var.c = zc3Var.o();
        oq0Var.d = zc3Var.i();
        oq0Var.i = false;
        oq0Var.j = 0;
        boolean z = oq0Var.a == 3;
        boolean z2 = oq0Var.b == 3;
        boolean z3 = z && zc3Var.V > 0.0f;
        boolean z4 = z2 && zc3Var.V > 0.0f;
        if (z && zc3Var.r(0) && zc3Var.r == 0 && !z3) {
            oq0Var.a = 2;
            if (z2 && zc3Var.s == 0) {
                oq0Var.a = 1;
            }
            z = false;
        }
        if (z2 && zc3Var.r(1) && zc3Var.s == 0 && !z4) {
            oq0Var.b = 2;
            if (z && zc3Var.r == 0) {
                oq0Var.b = 1;
            }
            z2 = false;
        }
        if (zc3Var.y()) {
            oq0Var.a = 1;
            z = false;
        }
        if (zc3Var.z()) {
            oq0Var.b = 1;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                oq0Var.a = 1;
            } else if (!z2) {
                if (oq0Var.b == 1) {
                    i2 = oq0Var.d;
                } else {
                    oq0Var.a = 2;
                    jd9Var.d(zc3Var, oq0Var);
                    i2 = oq0Var.f;
                }
                oq0Var.a = 1;
                oq0Var.c = (int) (zc3Var.V * i2);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                oq0Var.b = 1;
            } else if (!z) {
                if (oq0Var.a == 1) {
                    i = oq0Var.c;
                } else {
                    oq0Var.b = 2;
                    jd9Var.d(zc3Var, oq0Var);
                    i = oq0Var.e;
                }
                oq0Var.b = 1;
                int i4 = zc3Var.W;
                float f = zc3Var.V;
                if (i4 == -1) {
                    oq0Var.d = (int) (i / f);
                } else {
                    oq0Var.d = (int) (f * i);
                }
            }
        }
        jd9Var.d(zc3Var, oq0Var);
        zc3Var.K(oq0Var.e);
        zc3Var.H(oq0Var.f);
        zc3Var.E = oq0Var.h;
        int i5 = oq0Var.g;
        zc3Var.Z = i5;
        zc3Var.E = i5 > 0;
        oq0Var.j = 0;
    }

    @Override // defpackage.zc3
    public final void A() {
        this.v0.t();
        this.w0 = 0;
        this.x0 = 0;
        this.p0.clear();
        super.A();
    }

    @Override // defpackage.zc3
    public final void C(b20 b20Var) {
        super.C(b20Var);
        int size = this.p0.size();
        for (int i = 0; i < size; i++) {
            ((zc3) this.p0.get(i)).C(b20Var);
        }
    }

    @Override // defpackage.zc3
    public final void L(boolean z, boolean z2) {
        super.L(z, z2);
        int size = this.p0.size();
        for (int i = 0; i < size; i++) {
            ((zc3) this.p0.get(i)).L(z, z2);
        }
    }

    public final void N(zc3 zc3Var, int i) {
        if (i == 0) {
            int i2 = this.y0 + 1;
            ko1[] ko1VarArr = this.B0;
            if (i2 >= ko1VarArr.length) {
                ko1VarArr = (ko1[]) Arrays.copyOf(ko1VarArr, ko1VarArr.length * 2);
                this.B0 = ko1VarArr;
            }
            int i3 = this.y0;
            ko1VarArr[i3] = new ko1(zc3Var, 0, this.u0);
            this.y0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.z0 + 1;
            ko1[] ko1VarArr2 = this.A0;
            if (i4 >= ko1VarArr2.length) {
                ko1VarArr2 = (ko1[]) Arrays.copyOf(ko1VarArr2, ko1VarArr2.length * 2);
                this.A0 = ko1VarArr2;
            }
            int i5 = this.z0;
            ko1VarArr2[i5] = new ko1(zc3Var, 1, this.u0);
            this.z0 = i5 + 1;
        }
    }

    public final void O(s47 s47Var) {
        ad3 ad3Var;
        s47 s47Var2;
        boolean zS = S(64);
        b(s47Var, zS);
        int size = this.p0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            zc3 zc3Var = (zc3) this.p0.get(i);
            boolean[] zArr = zc3Var.R;
            zArr[0] = false;
            zArr[1] = false;
            if (zc3Var instanceof jp0) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                zc3 zc3Var2 = (zc3) this.p0.get(i2);
                if (zc3Var2 instanceof jp0) {
                    jp0 jp0Var = (jp0) zc3Var2;
                    for (int i3 = 0; i3 < jp0Var.q0; i3++) {
                        zc3 zc3Var3 = jp0Var.p0[i3];
                        if (jp0Var.s0 || zc3Var3.c()) {
                            int i4 = jp0Var.r0;
                            if (i4 == 0 || i4 == 1) {
                                zc3Var3.R[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                zc3Var3.R[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.J0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            zc3 zc3Var4 = (zc3) this.p0.get(i5);
            zc3Var4.getClass();
            if (zc3Var4 instanceof pj5) {
                zc3Var4.b(s47Var, zS);
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            if (it.hasNext()) {
                ((zc3) it.next()).getClass();
                lb8.a();
                return;
            } else if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((zc3) it2.next()).b(s47Var, zS);
                }
                hashSet.clear();
            }
        }
        if (s47.p) {
            HashSet<zc3> hashSet2 = new HashSet();
            for (int i6 = 0; i6 < size; i6++) {
                zc3 zc3Var5 = (zc3) this.p0.get(i6);
                zc3Var5.getClass();
                if (!(zc3Var5 instanceof pj5)) {
                    hashSet2.add(zc3Var5);
                }
            }
            ad3Var = this;
            s47Var2 = s47Var;
            ad3Var.a(this, s47Var2, hashSet2, this.o0[0] == 2 ? 0 : 1, false);
            for (zc3 zc3Var6 : hashSet2) {
                abf.c(ad3Var, s47Var2, zc3Var6);
                zc3Var6.b(s47Var2, zS);
            }
        } else {
            ad3Var = this;
            s47Var2 = s47Var;
            for (int i7 = 0; i7 < size; i7++) {
                zc3 zc3Var7 = (zc3) ad3Var.p0.get(i7);
                if (zc3Var7 instanceof ad3) {
                    int[] iArr = zc3Var7.o0;
                    int i8 = iArr[0];
                    int i9 = iArr[1];
                    if (i8 == 2) {
                        zc3Var7.I(1);
                    }
                    if (i9 == 2) {
                        zc3Var7.J(1);
                    }
                    zc3Var7.b(s47Var2, zS);
                    if (i8 == 2) {
                        zc3Var7.I(i8);
                    }
                    if (i9 == 2) {
                        zc3Var7.J(i9);
                    }
                } else {
                    abf.c(ad3Var, s47Var2, zc3Var7);
                    if (!(zc3Var7 instanceof pj5)) {
                        zc3Var7.b(s47Var2, zS);
                    }
                }
            }
        }
        if (ad3Var.y0 > 0) {
            l3f.b(ad3Var, s47Var2, null, 0);
        }
        if (ad3Var.z0 > 0) {
            l3f.b(ad3Var, s47Var2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009a  */
    public final boolean P(int i, boolean z) {
        boolean z2;
        my3 my3Var = this.r0;
        ArrayList arrayList = (ArrayList) my3Var.d;
        ad3 ad3Var = (ad3) my3Var.e;
        boolean z3 = false;
        int iH = ad3Var.h(0);
        int iH2 = ad3Var.h(1);
        int iP = ad3Var.p();
        int iQ = ad3Var.q();
        if (z && (iH == 2 || iH2 == 2)) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                kyc kycVar = (kyc) obj;
                if (kycVar.f == i && !kycVar.k()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && iH == 2) {
                    ad3Var.I(1);
                    ad3Var.K(my3Var.e(ad3Var, 0));
                    ad3Var.d.e.d(ad3Var.o());
                }
            } else if (z && iH2 == 2) {
                ad3Var.J(1);
                ad3Var.H(my3Var.e(ad3Var, 1));
                ad3Var.e.e.d(ad3Var.i());
            }
        }
        int[] iArr = ad3Var.o0;
        if (i == 0) {
            int i3 = iArr[0];
            if (i3 == 1 || i3 == 4) {
                int iO = ad3Var.o() + iP;
                ad3Var.d.i.d(iO);
                ad3Var.d.e.d(iO - iP);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            int i4 = iArr[1];
            if (i4 == 1 || i4 == 4) {
                int i5 = ad3Var.i() + iQ;
                ad3Var.e.i.d(i5);
                ad3Var.e.e.d(i5 - iQ);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        my3Var.u();
        int size2 = arrayList.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList.get(i6);
            i6++;
            kyc kycVar2 = (kyc) obj2;
            if (kycVar2.f == i && (kycVar2.b != ad3Var || kycVar2.g)) {
                kycVar2.e();
            }
        }
        int size3 = arrayList.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj3 = arrayList.get(i7);
            i7++;
            kyc kycVar3 = (kyc) obj3;
            if (kycVar3.f == i && (z2 || kycVar3.b != ad3Var)) {
                if (!kycVar3.h.j || !kycVar3.i.j || (!(kycVar3 instanceof lo1) && !kycVar3.e.j)) {
                    ad3Var.I(iH);
                    ad3Var.J(iH2);
                    return z3;
                }
            }
        }
        z3 = true;
        ad3Var.I(iH);
        ad3Var.J(iH2);
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:332:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:334:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:342:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:343:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:349:0x0609  */
    /* JADX WARN: Code duplicated, block: B:355:0x0622  */
    /* JADX WARN: Code duplicated, block: B:358:0x0628  */
    /* JADX WARN: Code duplicated, block: B:360:0x0630 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:363:0x063e  */
    /* JADX WARN: Code duplicated, block: B:369:0x064e  */
    /* JADX WARN: Code duplicated, block: B:373:0x0659  */
    /* JADX WARN: Code duplicated, block: B:376:0x0664 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:378:0x066a  */
    /* JADX WARN: Code duplicated, block: B:381:0x0672  */
    /* JADX WARN: Code duplicated, block: B:385:0x0679  */
    /* JADX WARN: Code duplicated, block: B:388:0x0683  */
    /* JADX WARN: Code duplicated, block: B:390:0x068f  */
    /* JADX WARN: Code duplicated, block: B:394:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:397:0x06b2 A[Catch: Exception -> 0x06c0, LOOP:12: B:396:0x06b0->B:397:0x06b2, LOOP_END, TryCatch #0 {Exception -> 0x06c0, blocks: (B:395:0x06a4, B:397:0x06b2, B:400:0x06c9), top: B:525:0x06a4 }] */
    /* JADX WARN: Code duplicated, block: B:405:0x06d6 A[Catch: Exception -> 0x06ff, TRY_LEAVE, TryCatch #1 {Exception -> 0x06ff, blocks: (B:403:0x06d0, B:405:0x06d6), top: B:527:0x06d0 }] */
    /* JADX WARN: Code duplicated, block: B:421:0x0703  */
    /* JADX WARN: Code duplicated, block: B:424:0x070b A[Catch: Exception -> 0x06f3, TryCatch #7 {Exception -> 0x06f3, blocks: (B:410:0x06ec, B:422:0x0707, B:424:0x070b, B:426:0x0711, B:427:0x072b, B:429:0x072f, B:431:0x0735, B:435:0x074b, B:438:0x0756, B:440:0x075a, B:442:0x0760), top: B:539:0x06ec }] */
    /* JADX WARN: Code duplicated, block: B:429:0x072f A[Catch: Exception -> 0x06f3, TryCatch #7 {Exception -> 0x06f3, blocks: (B:410:0x06ec, B:422:0x0707, B:424:0x070b, B:426:0x0711, B:427:0x072b, B:429:0x072f, B:431:0x0735, B:435:0x074b, B:438:0x0756, B:440:0x075a, B:442:0x0760), top: B:539:0x06ec }] */
    /* JADX WARN: Code duplicated, block: B:440:0x075a A[Catch: Exception -> 0x06f3, TryCatch #7 {Exception -> 0x06f3, blocks: (B:410:0x06ec, B:422:0x0707, B:424:0x070b, B:426:0x0711, B:427:0x072b, B:429:0x072f, B:431:0x0735, B:435:0x074b, B:438:0x0756, B:440:0x075a, B:442:0x0760), top: B:539:0x06ec }] */
    /* JADX WARN: Code duplicated, block: B:454:0x0785  */
    /* JADX WARN: Code duplicated, block: B:462:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:464:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:466:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:468:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:471:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:473:0x07fc A[LOOP:15: B:472:0x07fa->B:473:0x07fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:477:0x0810 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:482:0x081d A[LOOP:14: B:481:0x081b->B:482:0x081d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:485:0x0851  */
    /* JADX WARN: Code duplicated, block: B:489:0x0864  */
    /* JADX WARN: Code duplicated, block: B:494:0x0885  */
    /* JADX WARN: Code duplicated, block: B:495:0x0892  */
    /* JADX WARN: Code duplicated, block: B:498:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:499:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:501:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:503:0x08b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:506:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:509:0x08d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:515:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:517:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:518:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:522:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:527:0x06d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x0694 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0127  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r32v0, types: [ad3, zc3] */
    /* JADX WARN: Type inference failed for: r4v55, types: [int] */
    /* JADX WARN: Type inference failed for: r5v57, types: [int] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v74, types: [int] */
    /* JADX WARN: Type inference failed for: r7v22, types: [int] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [boolean] */
    public final void Q() {
        ?? r22;
        int i;
        int i2;
        int i3;
        int i4;
        mc3 mc3Var;
        mc3 mc3Var2;
        int i5;
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        int i6;
        int i7;
        boolean zS;
        ?? r12;
        int i8;
        boolean z4;
        boolean z5;
        int i9;
        mc3 mc3Var3;
        boolean z6;
        boolean z7;
        boolean[] zArr;
        boolean[] zArr2;
        int i10;
        boolean z8;
        int iMax;
        ?? r8;
        ?? r18;
        boolean z9;
        int iMax2;
        ?? r0;
        boolean z10;
        boolean z11;
        ?? r1;
        boolean z12;
        ?? r2;
        boolean z13;
        boolean z14;
        ?? r3;
        ?? r4;
        int i11;
        int iMax3;
        int iMax4;
        int iMax5;
        int iMax6;
        boolean zS2;
        int size;
        int i12;
        boolean z15;
        zc3 zc3Var;
        boolean z16;
        int i13;
        WeakReference weakReference;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        mc3 mc3Var4;
        zc3 zc3Var2;
        int i14;
        int i15;
        int i16;
        int i17;
        char c2;
        dyc dycVar;
        dyc dycVar2;
        int i18;
        int iO;
        int i19;
        int i20;
        int size2;
        int i21;
        int i22;
        dyc dycVar3;
        int iB;
        int iB2;
        dyc dycVar4;
        dyc dycVar5;
        int i23;
        boolean z17;
        this.X = 0;
        this.Y = 0;
        this.D0 = false;
        this.E0 = false;
        int size3 = this.p0.size();
        int iMax7 = Math.max(0, o());
        int iMax8 = Math.max(0, i());
        int[] iArr = this.o0;
        int i24 = iArr[1];
        int i25 = iArr[0];
        int i26 = this.s0;
        mc3 mc3Var5 = this.I;
        mc3 mc3Var6 = this.H;
        if (i26 == 0 && abf.d(this.C0, 1)) {
            jd9 jd9Var = this.t0;
            int i27 = iArr[0];
            int i28 = iArr[1];
            B();
            ArrayList arrayList = this.p0;
            int size4 = arrayList.size();
            for (int i29 = 0; i29 < size4; i29++) {
                ((zc3) arrayList.get(i29)).B();
            }
            boolean z18 = this.u0;
            if (i27 == 1) {
                F(0, o());
            } else {
                mc3Var6.i(0);
                this.X = 0;
            }
            int i30 = 0;
            boolean z19 = false;
            boolean z20 = false;
            while (i30 < size4) {
                int[] iArr2 = iArr;
                zc3 zc3Var3 = (zc3) arrayList.get(i30);
                int i31 = i30;
                if (zc3Var3 instanceof pj5) {
                    pj5 pj5Var = (pj5) zc3Var3;
                    z17 = z19;
                    if (pj5Var.t0 == 1) {
                        int i32 = pj5Var.q0;
                        if (i32 != -1) {
                            pj5Var.N(i32);
                        } else if (pj5Var.r0 != -1 && y()) {
                            pj5Var.N(o() - pj5Var.r0);
                        } else if (y()) {
                            pj5Var.N((int) ((pj5Var.p0 * o()) + 0.5f));
                        }
                        z17 = true;
                    }
                } else {
                    z17 = z19;
                    if ((zc3Var3 instanceof jp0) && ((jp0) zc3Var3).P() == 0) {
                        z19 = z17;
                        z20 = true;
                    }
                    i30 = i31 + 1;
                    iArr = iArr2;
                }
                z19 = z17;
                i30 = i31 + 1;
                iArr = iArr2;
            }
            r22 = iArr;
            if (z19) {
                for (int i33 = 0; i33 < size4; i33 = i23 + 1) {
                    zc3 zc3Var4 = (zc3) arrayList.get(i33);
                    if (zc3Var4 instanceof pj5) {
                        pj5 pj5Var2 = (pj5) zc3Var4;
                        i23 = i33;
                        if (pj5Var2.t0 == 1) {
                            yxe.g(0, pj5Var2, jd9Var, z18);
                        }
                    } else {
                        i23 = i33;
                    }
                }
            }
            yxe.g(0, this, jd9Var, z18);
            if (z20) {
                for (int i34 = 0; i34 < size4; i34++) {
                    zc3 zc3Var5 = (zc3) arrayList.get(i34);
                    if (zc3Var5 instanceof jp0) {
                        jp0 jp0Var = (jp0) zc3Var5;
                        if (jp0Var.P() == 0 && jp0Var.O()) {
                            yxe.g(1, jp0Var, jd9Var, z18);
                        }
                    }
                }
            }
            if (i28 == 1) {
                G(0, i());
            } else {
                mc3Var5.i(0);
                this.Y = 0;
            }
            int i35 = 0;
            boolean z21 = false;
            boolean z22 = false;
            while (i35 < size4) {
                zc3 zc3Var6 = (zc3) arrayList.get(i35);
                int i36 = i35;
                if (zc3Var6 instanceof pj5) {
                    pj5 pj5Var3 = (pj5) zc3Var6;
                    if (pj5Var3.t0 == 0) {
                        int i37 = pj5Var3.q0;
                        if (i37 != -1) {
                            pj5Var3.N(i37);
                        } else if (pj5Var3.r0 != -1 && z()) {
                            pj5Var3.N(i() - pj5Var3.r0);
                        } else if (z()) {
                            pj5Var3.N((int) ((pj5Var3.p0 * i()) + 0.5f));
                        }
                        z21 = true;
                    }
                } else if ((zc3Var6 instanceof jp0) && ((jp0) zc3Var6).P() == 1) {
                    z22 = true;
                }
                i35 = i36 + 1;
            }
            if (z21) {
                for (int i38 = 0; i38 < size4; i38++) {
                    zc3 zc3Var7 = (zc3) arrayList.get(i38);
                    if (zc3Var7 instanceof pj5) {
                        pj5 pj5Var4 = (pj5) zc3Var7;
                        if (pj5Var4.t0 == 0) {
                            yxe.n(1, pj5Var4, jd9Var);
                        }
                    }
                }
            }
            yxe.n(0, this, jd9Var);
            if (z22) {
                for (int i39 = 0; i39 < size4; i39++) {
                    zc3 zc3Var8 = (zc3) arrayList.get(i39);
                    if (zc3Var8 instanceof jp0) {
                        jp0 jp0Var2 = (jp0) zc3Var8;
                        if (jp0Var2.P() == 1 && jp0Var2.O()) {
                            yxe.n(1, jp0Var2, jd9Var);
                        }
                    }
                }
            }
            for (int i40 = 0; i40 < size4; i40++) {
                zc3 zc3Var9 = (zc3) arrayList.get(i40);
                if (zc3Var9.x() && yxe.c(zc3Var9)) {
                    R(zc3Var9, jd9Var, yxe.a);
                    if (!(zc3Var9 instanceof pj5)) {
                        yxe.g(0, zc3Var9, jd9Var, z18);
                        yxe.n(0, zc3Var9, jd9Var);
                    } else if (((pj5) zc3Var9).t0 == 0) {
                        yxe.n(0, zc3Var9, jd9Var);
                    } else {
                        yxe.g(0, zc3Var9, jd9Var, z18);
                    }
                }
            }
            for (int i41 = 0; i41 < size3; i41++) {
                zc3 zc3Var10 = (zc3) this.p0.get(i41);
                if (zc3Var10.x() && !(zc3Var10 instanceof pj5) && !(zc3Var10 instanceof jp0)) {
                    int iH = zc3Var10.h(0);
                    int iH2 = zc3Var10.h(1);
                    if (iH != 3 || zc3Var10.r == 1 || iH2 != 3 || zc3Var10.s == 1) {
                        R(zc3Var10, this.t0, new oq0());
                    }
                }
            }
        } else {
            r22 = iArr;
        }
        s47 s47Var = this.v0;
        if (size3 <= 2 || !((i25 == 2 || i24 == 2) && abf.d(this.C0, 1024))) {
            i = size3;
            i2 = iMax8;
            i3 = i24;
            i4 = i25;
            mc3Var = mc3Var5;
            mc3Var2 = mc3Var6;
            i5 = iMax7;
        } else {
            jd9 jd9Var2 = this.t0;
            ArrayList arrayList2 = this.p0;
            int size5 = arrayList2.size();
            int i42 = 0;
            while (true) {
                if (i42 < size5) {
                    zc3 zc3Var11 = (zc3) arrayList2.get(i42);
                    ?? r5 = r22[0];
                    ?? r6 = r22[1];
                    int[] iArr3 = zc3Var11.o0;
                    int i43 = i42;
                    if (kjd.i(r5, r6, iArr3[0], iArr3[1])) {
                        i42 = i43 + 1;
                    } else {
                        i14 = iMax7;
                        i = size3;
                        i15 = iMax8;
                        i16 = i24;
                        i17 = i25;
                        mc3Var = mc3Var5;
                        mc3Var2 = mc3Var6;
                    }
                } else {
                    i = size3;
                    mc3Var = mc3Var5;
                    mc3Var2 = mc3Var6;
                    int i44 = 0;
                    ArrayList arrayList3 = null;
                    ArrayList arrayList4 = null;
                    ArrayList arrayList5 = null;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    while (i44 < size5) {
                        int i45 = i44;
                        zc3 zc3Var12 = (zc3) arrayList2.get(i44);
                        int i46 = iMax8;
                        ?? r7 = r22[0];
                        int i47 = i24;
                        ?? r9 = r22[1];
                        int i48 = iMax7;
                        int[] iArr4 = zc3Var12.o0;
                        int i49 = i25;
                        if (!kjd.i(r7, r9, iArr4[0], iArr4[1])) {
                            R(zc3Var12, jd9Var2, this.K0);
                        }
                        boolean z23 = zc3Var12 instanceof pj5;
                        if (z23) {
                            pj5 pj5Var5 = (pj5) zc3Var12;
                            if (pj5Var5.t0 == 0) {
                                if (arrayList8 == null) {
                                    arrayList8 = new ArrayList();
                                }
                                arrayList8.add(pj5Var5);
                            }
                            if (pj5Var5.t0 == 1) {
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList4.add(pj5Var5);
                            }
                        }
                        if (zc3Var12 instanceof jp0) {
                            if (zc3Var12 instanceof jp0) {
                                jp0 jp0Var3 = (jp0) zc3Var12;
                                if (jp0Var3.P() == 0) {
                                    if (arrayList5 == null) {
                                        arrayList5 = new ArrayList();
                                    }
                                    arrayList5.add(jp0Var3);
                                }
                                if (jp0Var3.P() == 1) {
                                    if (arrayList7 == null) {
                                        arrayList7 = new ArrayList();
                                    }
                                    arrayList7.add(jp0Var3);
                                }
                            } else {
                                jp0 jp0Var4 = (jp0) zc3Var12;
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(jp0Var4);
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                }
                                arrayList7.add(jp0Var4);
                            }
                        }
                        if (zc3Var12.H.f == null && zc3Var12.J.f == null && !z23 && !(zc3Var12 instanceof jp0)) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(zc3Var12);
                        }
                        if (zc3Var12.I.f == null && zc3Var12.K.f == null && zc3Var12.L.f == null && !z23 && !(zc3Var12 instanceof jp0)) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(zc3Var12);
                        }
                        i44 = i45 + 1;
                        iMax8 = i46;
                        i24 = i47;
                        iMax7 = i48;
                        i25 = i49;
                    }
                    i14 = iMax7;
                    i15 = iMax8;
                    i16 = i24;
                    i17 = i25;
                    ArrayList arrayList9 = new ArrayList();
                    if (arrayList4 != null) {
                        int size6 = arrayList4.size();
                        int i50 = 0;
                        while (i50 < size6) {
                            Object obj = arrayList4.get(i50);
                            i50++;
                            kjd.a((pj5) obj, 0, arrayList9, null);
                        }
                    }
                    if (arrayList5 != null) {
                        int size7 = arrayList5.size();
                        int i51 = 0;
                        while (i51 < size7) {
                            Object obj2 = arrayList5.get(i51);
                            i51++;
                            jp0 jp0Var5 = (jp0) obj2;
                            dyc dycVarA = kjd.a(jp0Var5, 0, arrayList9, null);
                            jp0Var5.N(0, dycVarA, arrayList9);
                            dycVarA.a(arrayList9);
                        }
                    }
                    HashSet hashSet = g(2).a;
                    if (hashSet != null) {
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            kjd.a(((mc3) it.next()).d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet2 = g(4).a;
                    if (hashSet2 != null) {
                        Iterator it2 = hashSet2.iterator();
                        while (it2.hasNext()) {
                            kjd.a(((mc3) it2.next()).d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet3 = g(7).a;
                    if (hashSet3 != null) {
                        Iterator it3 = hashSet3.iterator();
                        while (it3.hasNext()) {
                            kjd.a(((mc3) it3.next()).d, 0, arrayList9, null);
                        }
                    }
                    if (arrayList6 != null) {
                        int size8 = arrayList6.size();
                        int i52 = 0;
                        while (i52 < size8) {
                            Object obj3 = arrayList6.get(i52);
                            i52++;
                            kjd.a((zc3) obj3, 0, arrayList9, null);
                        }
                    }
                    if (arrayList8 != null) {
                        int size9 = arrayList8.size();
                        int i53 = 0;
                        while (i53 < size9) {
                            Object obj4 = arrayList8.get(i53);
                            i53++;
                            kjd.a((pj5) obj4, 1, arrayList9, null);
                        }
                    }
                    if (arrayList7 != null) {
                        int size10 = arrayList7.size();
                        int i54 = 0;
                        while (i54 < size10) {
                            Object obj5 = arrayList7.get(i54);
                            i54++;
                            jp0 jp0Var6 = (jp0) obj5;
                            dyc dycVarA2 = kjd.a(jp0Var6, 1, arrayList9, null);
                            jp0Var6.N(1, dycVarA2, arrayList9);
                            dycVarA2.a(arrayList9);
                        }
                    }
                    HashSet hashSet4 = g(3).a;
                    if (hashSet4 != null) {
                        Iterator it4 = hashSet4.iterator();
                        while (it4.hasNext()) {
                            kjd.a(((mc3) it4.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet5 = g(6).a;
                    if (hashSet5 != null) {
                        Iterator it5 = hashSet5.iterator();
                        while (it5.hasNext()) {
                            kjd.a(((mc3) it5.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet6 = g(5).a;
                    if (hashSet6 != null) {
                        Iterator it6 = hashSet6.iterator();
                        while (it6.hasNext()) {
                            kjd.a(((mc3) it6.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet7 = g(7).a;
                    if (hashSet7 != null) {
                        Iterator it7 = hashSet7.iterator();
                        while (it7.hasNext()) {
                            kjd.a(((mc3) it7.next()).d, 1, arrayList9, null);
                        }
                    }
                    if (arrayList3 != null) {
                        int size11 = arrayList3.size();
                        int i55 = 0;
                        while (i55 < size11) {
                            Object obj6 = arrayList3.get(i55);
                            i55++;
                            kjd.a((zc3) obj6, 1, arrayList9, null);
                        }
                    }
                    char c3 = 1;
                    int i56 = 0;
                    while (i56 < size5) {
                        zc3 zc3Var13 = (zc3) arrayList2.get(i56);
                        int[] iArr5 = zc3Var13.o0;
                        if (iArr5[0] == 3 && iArr5[c3] == 3) {
                            int i57 = zc3Var13.m0;
                            int size12 = arrayList9.size();
                            int i58 = 0;
                            while (true) {
                                if (i58 >= size12) {
                                    dycVar4 = null;
                                    break;
                                }
                                dycVar4 = (dyc) arrayList9.get(i58);
                                if (i57 == dycVar4.b) {
                                    break;
                                } else {
                                    i58++;
                                }
                            }
                            int i59 = zc3Var13.n0;
                            int size13 = arrayList9.size();
                            int i60 = 0;
                            while (true) {
                                if (i60 >= size13) {
                                    dycVar5 = null;
                                    break;
                                }
                                dycVar5 = (dyc) arrayList9.get(i60);
                                if (i59 == dycVar5.b) {
                                    break;
                                } else {
                                    i60++;
                                }
                            }
                            if (dycVar4 != null && dycVar5 != null) {
                                dycVar4.c(0, dycVar5);
                                dycVar5.c = 2;
                                arrayList9.remove(dycVar4);
                            }
                        }
                        i56++;
                        c3 = 1;
                    }
                    if (arrayList9.size() > 1) {
                        if (r22[0] == 2) {
                            int size14 = arrayList9.size();
                            int i61 = 0;
                            int i62 = 0;
                            dycVar = null;
                            while (i62 < size14) {
                                Object obj7 = arrayList9.get(i62);
                                i62++;
                                dyc dycVar6 = (dyc) obj7;
                                if (dycVar6.c != 1 && (iB2 = dycVar6.b(s47Var, 0)) > i61) {
                                    dycVar = dycVar6;
                                    i61 = iB2;
                                }
                            }
                            c2 = 1;
                            if (dycVar != null) {
                                I(1);
                                K(i61);
                            }
                            if (r22[c2] == 2) {
                                size2 = arrayList9.size();
                                i21 = 0;
                                i22 = 0;
                                dycVar2 = null;
                                while (i22 < size2) {
                                    Object obj8 = arrayList9.get(i22);
                                    i22++;
                                    dycVar3 = (dyc) obj8;
                                    if (dycVar3.c != 0 && (iB = dycVar3.b(s47Var, 1)) > i21) {
                                        dycVar2 = dycVar3;
                                        i21 = iB;
                                    }
                                }
                                if (dycVar2 != null) {
                                    J(1);
                                    H(i21);
                                } else {
                                    dycVar2 = null;
                                }
                            } else {
                                dycVar2 = null;
                            }
                            if (dycVar == null || dycVar2 != null) {
                                i4 = i17;
                                if (i4 == 2) {
                                    i18 = i14;
                                    if (i18 < o() || i18 <= 0) {
                                        iO = o();
                                    } else {
                                        K(i18);
                                        this.D0 = true;
                                    }
                                    i3 = i16;
                                    if (i3 == 2) {
                                        i19 = i15;
                                        if (i19 < i() || i19 <= 0) {
                                            i20 = i();
                                        } else {
                                            H(i19);
                                            this.E0 = true;
                                        }
                                        i2 = i20;
                                        i5 = iO;
                                        z = true;
                                    } else {
                                        i19 = i15;
                                    }
                                    i20 = i19;
                                    i2 = i20;
                                    i5 = iO;
                                    z = true;
                                } else {
                                    i18 = i14;
                                }
                                iO = i18;
                                i3 = i16;
                                if (i3 == 2) {
                                    i19 = i15;
                                    if (i19 < i()) {
                                    }
                                    i20 = i();
                                    i2 = i20;
                                    i5 = iO;
                                    z = true;
                                } else {
                                    i19 = i15;
                                }
                                i20 = i19;
                                i2 = i20;
                                i5 = iO;
                                z = true;
                            }
                            if (!S(64) || S(128)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            s47Var.getClass();
                            s47Var.g = false;
                            if (this.C0 == 0 && z2) {
                                c = 1;
                                s47Var.g = true;
                            } else {
                                c = 1;
                            }
                            ArrayList arrayList10 = this.p0;
                            if (r22[0] != 2 || r22[c] == 2) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            this.y0 = 0;
                            this.z0 = 0;
                            i6 = i;
                            for (i7 = 0; i7 < i6; i7++) {
                                zc3Var2 = (zc3) this.p0.get(i7);
                                if (zc3Var2 instanceof ad3) {
                                    ((ad3) zc3Var2).Q();
                                }
                            }
                            zS = S(64);
                            r12 = z;
                            i8 = 0;
                            z4 = true;
                            while (z4) {
                                i9 = i8 + 1;
                                try {
                                    s47Var.t();
                                    this.y0 = 0;
                                    this.z0 = 0;
                                    e(s47Var);
                                    for (i13 = 0; i13 < i6; i13++) {
                                        ((zc3) this.p0.get(i13)).e(s47Var);
                                    }
                                    O(s47Var);
                                    try {
                                        weakReference = this.F0;
                                        if (weakReference != null) {
                                            try {
                                                if (weakReference.get() != null) {
                                                    mc3Var3 = mc3Var;
                                                    try {
                                                        try {
                                                            z6 = z3;
                                                            try {
                                                                s47Var.f(s47Var.k((mc3) this.F0.get()), s47Var.k(mc3Var3), 0, 5);
                                                                this.F0 = null;
                                                            } catch (Exception e) {
                                                                e = e;
                                                                z16 = true;
                                                                e.printStackTrace();
                                                                System.out.println("EXCEPTION : " + e);
                                                                z7 = z16;
                                                                zArr = abf.a;
                                                                if (z7) {
                                                                    zArr[2] = false;
                                                                    zS2 = S(64);
                                                                    M(s47Var, zS2);
                                                                    size = this.p0.size();
                                                                    i12 = 0;
                                                                    z15 = false;
                                                                    while (i12 < size) {
                                                                        zc3Var = (zc3) this.p0.get(i12);
                                                                        zc3Var.M(s47Var, zS2);
                                                                        boolean[] zArr3 = zArr;
                                                                        boolean z24 = zS2;
                                                                        if (zc3Var.h == -1) {
                                                                            z15 = true;
                                                                        } else {
                                                                            z15 = true;
                                                                        }
                                                                        i12++;
                                                                        zArr = zArr3;
                                                                        zS2 = z24;
                                                                        z15 = z15;
                                                                    }
                                                                    zArr2 = zArr;
                                                                    z8 = z15;
                                                                } else {
                                                                    zArr2 = zArr;
                                                                    M(s47Var, zS);
                                                                    for (i10 = 0; i10 < i6; i10++) {
                                                                        ((zc3) this.p0.get(i10)).M(s47Var, zS);
                                                                    }
                                                                    z8 = false;
                                                                }
                                                                if (z6) {
                                                                    iMax3 = 0;
                                                                    iMax4 = 0;
                                                                    for (i11 = 0; i11 < i6; i11++) {
                                                                        zc3 zc3Var14 = (zc3) this.p0.get(i11);
                                                                        iMax3 = Math.max(iMax3, zc3Var14.o() + zc3Var14.X);
                                                                        iMax4 = Math.max(iMax4, zc3Var14.i() + zc3Var14.Y);
                                                                    }
                                                                    iMax5 = Math.max(this.a0, iMax3);
                                                                    iMax6 = Math.max(this.b0, iMax4);
                                                                    z8 = z8;
                                                                    r12 = r12;
                                                                    if (i4 == 2) {
                                                                        z8 = z8;
                                                                        r12 = r12;
                                                                        K(iMax5);
                                                                        r22[0] = 2;
                                                                        z8 = true;
                                                                        r12 = 1;
                                                                    }
                                                                    if (i3 == 2) {
                                                                        H(iMax6);
                                                                        r22[1] = 2;
                                                                        z8 = true;
                                                                        r12 = 1;
                                                                    }
                                                                }
                                                                iMax = Math.max(this.a0, o());
                                                                if (iMax > o()) {
                                                                    K(iMax);
                                                                    r8 = 1;
                                                                    r22[0] = 1;
                                                                    z9 = true;
                                                                    r18 = 1;
                                                                } else {
                                                                    r8 = 1;
                                                                    r18 = r12;
                                                                    z9 = z8;
                                                                }
                                                                iMax2 = Math.max(this.b0, i());
                                                                if (iMax2 > i()) {
                                                                    H(iMax2);
                                                                    r22[r8] = r8;
                                                                    r4 = r8;
                                                                    z10 = r4 == true ? 1 : 0;
                                                                } else {
                                                                    r0 = r18;
                                                                }
                                                                if (r0 == 0) {
                                                                    z10 = z9;
                                                                    if (r22[0] == 2) {
                                                                        r3 = r0;
                                                                        z14 = z10;
                                                                        if (o() > i5) {
                                                                            this.D0 = r8;
                                                                            r22[0] = r8;
                                                                            K(i5);
                                                                            ?? r10 = r8;
                                                                            z14 = r10 == true ? 1 : 0;
                                                                            r3 = r10;
                                                                        }
                                                                    }
                                                                    r0 = r4;
                                                                    r3 = r0;
                                                                    r3 = r0;
                                                                    z14 = z10;
                                                                    z14 = z10;
                                                                    r1 = r3;
                                                                    r1 = r3;
                                                                    z11 = z14;
                                                                    z11 = z14;
                                                                    if (r22[r8] != 2) {
                                                                    }
                                                                    if (i9 > 8) {
                                                                        z13 = false;
                                                                    } else {
                                                                        z13 = z12;
                                                                    }
                                                                    r12 = r2;
                                                                    i8 = i9;
                                                                    z3 = z6;
                                                                    mc3Var = mc3Var3;
                                                                    z4 = z13;
                                                                } else {
                                                                    z10 = z9;
                                                                    r0 = r4;
                                                                    r1 = r0;
                                                                    z11 = z10;
                                                                }
                                                                r1 = r3;
                                                                z11 = z14;
                                                                z12 = z11;
                                                                r2 = r1;
                                                                if (i9 > 8) {
                                                                    z13 = false;
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                r12 = r2;
                                                                i8 = i9;
                                                                z3 = z6;
                                                                mc3Var = mc3Var3;
                                                                z4 = z13;
                                                            }
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            z6 = z3;
                                                            z16 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            z7 = z16;
                                                            zArr = abf.a;
                                                            if (z7) {
                                                                zArr[2] = false;
                                                                zS2 = S(64);
                                                                M(s47Var, zS2);
                                                                size = this.p0.size();
                                                                i12 = 0;
                                                                z15 = false;
                                                                while (i12 < size) {
                                                                    zc3Var = (zc3) this.p0.get(i12);
                                                                    zc3Var.M(s47Var, zS2);
                                                                    boolean[] zArr4 = zArr;
                                                                    boolean z25 = zS2;
                                                                    if (zc3Var.h == -1) {
                                                                        z15 = true;
                                                                    } else {
                                                                        z15 = true;
                                                                    }
                                                                    i12++;
                                                                    zArr = zArr4;
                                                                    zS2 = z25;
                                                                    z15 = z15;
                                                                }
                                                                zArr2 = zArr;
                                                                z8 = z15;
                                                            } else {
                                                                zArr2 = zArr;
                                                                M(s47Var, zS);
                                                                while (i10 < i6) {
                                                                    ((zc3) this.p0.get(i10)).M(s47Var, zS);
                                                                }
                                                                z8 = false;
                                                            }
                                                            if (z6) {
                                                                iMax3 = 0;
                                                                iMax4 = 0;
                                                                while (i11 < i6) {
                                                                    zc3 zc3Var15 = (zc3) this.p0.get(i11);
                                                                    iMax3 = Math.max(iMax3, zc3Var15.o() + zc3Var15.X);
                                                                    iMax4 = Math.max(iMax4, zc3Var15.i() + zc3Var15.Y);
                                                                }
                                                                iMax5 = Math.max(this.a0, iMax3);
                                                                iMax6 = Math.max(this.b0, iMax4);
                                                                z8 = z8;
                                                                r12 = r12;
                                                                if (i4 == 2) {
                                                                    z8 = z8;
                                                                    r12 = r12;
                                                                    K(iMax5);
                                                                    r22[0] = 2;
                                                                    z8 = true;
                                                                    r12 = 1;
                                                                }
                                                                if (i3 == 2) {
                                                                    H(iMax6);
                                                                    r22[1] = 2;
                                                                    z8 = true;
                                                                    r12 = 1;
                                                                }
                                                            }
                                                            iMax = Math.max(this.a0, o());
                                                            if (iMax > o()) {
                                                                K(iMax);
                                                                r8 = 1;
                                                                r22[0] = 1;
                                                                z9 = true;
                                                                r18 = 1;
                                                            } else {
                                                                r8 = 1;
                                                                r18 = r12;
                                                                z9 = z8;
                                                            }
                                                            iMax2 = Math.max(this.b0, i());
                                                            if (iMax2 > i()) {
                                                                H(iMax2);
                                                                r22[r8] = r8;
                                                                r4 = r8;
                                                                z10 = r4 == true ? 1 : 0;
                                                            } else {
                                                                r0 = r18;
                                                            }
                                                            if (r0 == 0) {
                                                                z10 = z9;
                                                                if (r22[0] == 2) {
                                                                    r3 = r0;
                                                                    z14 = z10;
                                                                    if (o() > i5) {
                                                                        this.D0 = r8;
                                                                        r22[0] = r8;
                                                                        K(i5);
                                                                        ?? r11 = r8;
                                                                        z14 = r11 == true ? 1 : 0;
                                                                        r3 = r11;
                                                                    }
                                                                }
                                                                r0 = r4;
                                                                r3 = r0;
                                                                r3 = r0;
                                                                z14 = z10;
                                                                z14 = z10;
                                                                r1 = r3;
                                                                r1 = r3;
                                                                z11 = z14;
                                                                z11 = z14;
                                                                if (r22[r8] != 2) {
                                                                }
                                                                if (i9 > 8) {
                                                                    z13 = false;
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                r12 = r2;
                                                                i8 = i9;
                                                                z3 = z6;
                                                                mc3Var = mc3Var3;
                                                                z4 = z13;
                                                            } else {
                                                                z10 = z9;
                                                                r0 = r4;
                                                                r1 = r0;
                                                                z11 = z10;
                                                            }
                                                            r1 = r3;
                                                            z11 = z14;
                                                            z12 = z11;
                                                            r2 = r1;
                                                            if (i9 > 8) {
                                                                z13 = false;
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            r12 = r2;
                                                            i8 = i9;
                                                            z3 = z6;
                                                            mc3Var = mc3Var3;
                                                            z4 = z13;
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                    }
                                                } else {
                                                    mc3Var3 = mc3Var;
                                                    z6 = z3;
                                                }
                                                weakReference2 = this.H0;
                                                if (weakReference2 != null && weakReference2.get() != null) {
                                                    s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                                                    this.H0 = null;
                                                }
                                                weakReference3 = this.G0;
                                                if (weakReference3 != null && weakReference3.get() != null) {
                                                    mc3Var4 = mc3Var2;
                                                    try {
                                                        mc3Var2 = mc3Var4;
                                                        s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                                                        this.G0 = null;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        mc3Var2 = mc3Var4;
                                                        z16 = true;
                                                        e.printStackTrace();
                                                        System.out.println("EXCEPTION : " + e);
                                                        z7 = z16;
                                                        zArr = abf.a;
                                                        if (z7) {
                                                            zArr[2] = false;
                                                            zS2 = S(64);
                                                            M(s47Var, zS2);
                                                            size = this.p0.size();
                                                            i12 = 0;
                                                            z15 = false;
                                                            while (i12 < size) {
                                                                zc3Var = (zc3) this.p0.get(i12);
                                                                zc3Var.M(s47Var, zS2);
                                                                boolean[] zArr5 = zArr;
                                                                boolean z26 = zS2;
                                                                if (zc3Var.h == -1) {
                                                                    z15 = true;
                                                                } else {
                                                                    z15 = true;
                                                                }
                                                                i12++;
                                                                zArr = zArr5;
                                                                zS2 = z26;
                                                                z15 = z15;
                                                            }
                                                            zArr2 = zArr;
                                                            z8 = z15;
                                                        } else {
                                                            zArr2 = zArr;
                                                            M(s47Var, zS);
                                                            while (i10 < i6) {
                                                                ((zc3) this.p0.get(i10)).M(s47Var, zS);
                                                            }
                                                            z8 = false;
                                                        }
                                                        if (z6) {
                                                            iMax3 = 0;
                                                            iMax4 = 0;
                                                            while (i11 < i6) {
                                                                zc3 zc3Var16 = (zc3) this.p0.get(i11);
                                                                iMax3 = Math.max(iMax3, zc3Var16.o() + zc3Var16.X);
                                                                iMax4 = Math.max(iMax4, zc3Var16.i() + zc3Var16.Y);
                                                            }
                                                            iMax5 = Math.max(this.a0, iMax3);
                                                            iMax6 = Math.max(this.b0, iMax4);
                                                            z8 = z8;
                                                            r12 = r12;
                                                            if (i4 == 2) {
                                                                z8 = z8;
                                                                r12 = r12;
                                                                K(iMax5);
                                                                r22[0] = 2;
                                                                z8 = true;
                                                                r12 = 1;
                                                            }
                                                            if (i3 == 2) {
                                                                H(iMax6);
                                                                r22[1] = 2;
                                                                z8 = true;
                                                                r12 = 1;
                                                            }
                                                        }
                                                        iMax = Math.max(this.a0, o());
                                                        if (iMax > o()) {
                                                            K(iMax);
                                                            r8 = 1;
                                                            r22[0] = 1;
                                                            z9 = true;
                                                            r18 = 1;
                                                        } else {
                                                            r8 = 1;
                                                            r18 = r12;
                                                            z9 = z8;
                                                        }
                                                        iMax2 = Math.max(this.b0, i());
                                                        if (iMax2 > i()) {
                                                            H(iMax2);
                                                            r22[r8] = r8;
                                                            r4 = r8;
                                                            z10 = r4 == true ? 1 : 0;
                                                        } else {
                                                            r0 = r18;
                                                        }
                                                        if (r0 == 0) {
                                                            z10 = z9;
                                                            if (r22[0] == 2) {
                                                                r3 = r0;
                                                                z14 = z10;
                                                                if (o() > i5) {
                                                                    this.D0 = r8;
                                                                    r22[0] = r8;
                                                                    K(i5);
                                                                    ?? r13 = r8;
                                                                    z14 = r13 == true ? 1 : 0;
                                                                    r3 = r13;
                                                                }
                                                            }
                                                            r0 = r4;
                                                            r3 = r0;
                                                            r3 = r0;
                                                            z14 = z10;
                                                            z14 = z10;
                                                            r1 = r3;
                                                            r1 = r3;
                                                            z11 = z14;
                                                            z11 = z14;
                                                            if (r22[r8] != 2) {
                                                            }
                                                            if (i9 > 8) {
                                                                z13 = false;
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            r12 = r2;
                                                            i8 = i9;
                                                            z3 = z6;
                                                            mc3Var = mc3Var3;
                                                            z4 = z13;
                                                        } else {
                                                            z10 = z9;
                                                            r0 = r4;
                                                            r1 = r0;
                                                            z11 = z10;
                                                        }
                                                        r1 = r3;
                                                        z11 = z14;
                                                        z12 = z11;
                                                        r2 = r1;
                                                        if (i9 > 8) {
                                                            z13 = false;
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        r12 = r2;
                                                        i8 = i9;
                                                        z3 = z6;
                                                        mc3Var = mc3Var3;
                                                        z4 = z13;
                                                    }
                                                }
                                                weakReference4 = this.I0;
                                                if (weakReference4 == null && weakReference4.get() != null) {
                                                    try {
                                                        try {
                                                            s47Var.f(s47Var.k(this.J), s47Var.k((mc3) this.I0.get()), 0, 5);
                                                            try {
                                                                this.I0 = null;
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                                z16 = true;
                                                                e.printStackTrace();
                                                                System.out.println("EXCEPTION : " + e);
                                                                z7 = z16;
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            z16 = true;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            z7 = z16;
                                                            zArr = abf.a;
                                                            if (z7) {
                                                                zArr[2] = false;
                                                                zS2 = S(64);
                                                                M(s47Var, zS2);
                                                                size = this.p0.size();
                                                                i12 = 0;
                                                                z15 = false;
                                                                while (i12 < size) {
                                                                    zc3Var = (zc3) this.p0.get(i12);
                                                                    zc3Var.M(s47Var, zS2);
                                                                    boolean[] zArr6 = zArr;
                                                                    boolean z27 = zS2;
                                                                    if (zc3Var.h == -1) {
                                                                        z15 = true;
                                                                    } else {
                                                                        z15 = true;
                                                                    }
                                                                    i12++;
                                                                    zArr = zArr6;
                                                                    zS2 = z27;
                                                                    z15 = z15;
                                                                }
                                                                zArr2 = zArr;
                                                                z8 = z15;
                                                            } else {
                                                                zArr2 = zArr;
                                                                M(s47Var, zS);
                                                                while (i10 < i6) {
                                                                    ((zc3) this.p0.get(i10)).M(s47Var, zS);
                                                                }
                                                                z8 = false;
                                                            }
                                                            if (z6) {
                                                                iMax3 = 0;
                                                                iMax4 = 0;
                                                                while (i11 < i6) {
                                                                    zc3 zc3Var17 = (zc3) this.p0.get(i11);
                                                                    iMax3 = Math.max(iMax3, zc3Var17.o() + zc3Var17.X);
                                                                    iMax4 = Math.max(iMax4, zc3Var17.i() + zc3Var17.Y);
                                                                }
                                                                iMax5 = Math.max(this.a0, iMax3);
                                                                iMax6 = Math.max(this.b0, iMax4);
                                                                z8 = z8;
                                                                r12 = r12;
                                                                if (i4 == 2) {
                                                                    z8 = z8;
                                                                    r12 = r12;
                                                                    K(iMax5);
                                                                    r22[0] = 2;
                                                                    z8 = true;
                                                                    r12 = 1;
                                                                }
                                                                if (i3 == 2) {
                                                                    H(iMax6);
                                                                    r22[1] = 2;
                                                                    z8 = true;
                                                                    r12 = 1;
                                                                }
                                                            }
                                                            iMax = Math.max(this.a0, o());
                                                            if (iMax > o()) {
                                                                K(iMax);
                                                                r8 = 1;
                                                                r22[0] = 1;
                                                                z9 = true;
                                                                r18 = 1;
                                                            } else {
                                                                r8 = 1;
                                                                r18 = r12;
                                                                z9 = z8;
                                                            }
                                                            iMax2 = Math.max(this.b0, i());
                                                            if (iMax2 > i()) {
                                                                H(iMax2);
                                                                r22[r8] = r8;
                                                                r4 = r8;
                                                                z10 = r4 == true ? 1 : 0;
                                                            } else {
                                                                r0 = r18;
                                                            }
                                                            if (r0 == 0) {
                                                                z10 = z9;
                                                                if (r22[0] == 2) {
                                                                    r3 = r0;
                                                                    z14 = z10;
                                                                    if (o() > i5) {
                                                                        this.D0 = r8;
                                                                        r22[0] = r8;
                                                                        K(i5);
                                                                        ?? r14 = r8;
                                                                        z14 = r14 == true ? 1 : 0;
                                                                        r3 = r14;
                                                                    }
                                                                }
                                                                r0 = r4;
                                                                r3 = r0;
                                                                r3 = r0;
                                                                z14 = z10;
                                                                z14 = z10;
                                                                r1 = r3;
                                                                r1 = r3;
                                                                z11 = z14;
                                                                z11 = z14;
                                                                if (r22[r8] != 2) {
                                                                }
                                                                if (i9 > 8) {
                                                                    z13 = false;
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                r12 = r2;
                                                                i8 = i9;
                                                                z3 = z6;
                                                                mc3Var = mc3Var3;
                                                                z4 = z13;
                                                            } else {
                                                                z10 = z9;
                                                                r0 = r4;
                                                                r1 = r0;
                                                                z11 = z10;
                                                            }
                                                            r1 = r3;
                                                            z11 = z14;
                                                            z12 = z11;
                                                            r2 = r1;
                                                            if (i9 > 8) {
                                                                z13 = false;
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            r12 = r2;
                                                            i8 = i9;
                                                            z3 = z6;
                                                            mc3Var = mc3Var3;
                                                            z4 = z13;
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                    }
                                                }
                                                s47Var.p();
                                                z7 = true;
                                            } catch (Exception e8) {
                                                e = e8;
                                                mc3Var3 = mc3Var;
                                            }
                                        } else {
                                            mc3Var3 = mc3Var;
                                            z6 = z3;
                                            weakReference2 = this.H0;
                                            if (weakReference2 != null) {
                                                s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                                                this.H0 = null;
                                            }
                                            weakReference3 = this.G0;
                                            if (weakReference3 != null) {
                                                mc3Var4 = mc3Var2;
                                                mc3Var2 = mc3Var4;
                                                s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                                                this.G0 = null;
                                            }
                                            weakReference4 = this.I0;
                                            if (weakReference4 == null) {
                                            }
                                            s47Var.p();
                                            z7 = true;
                                        }
                                    } catch (Exception e9) {
                                        e = e9;
                                        mc3Var3 = mc3Var;
                                        z6 = z3;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    mc3Var3 = mc3Var;
                                    z6 = z3;
                                    z16 = z4;
                                }
                                zArr = abf.a;
                                if (z7) {
                                    zArr[2] = false;
                                    zS2 = S(64);
                                    M(s47Var, zS2);
                                    size = this.p0.size();
                                    i12 = 0;
                                    z15 = false;
                                    while (i12 < size) {
                                        zc3Var = (zc3) this.p0.get(i12);
                                        zc3Var.M(s47Var, zS2);
                                        boolean[] zArr7 = zArr;
                                        boolean z28 = zS2;
                                        if (zc3Var.h == -1 || zc3Var.i != -1) {
                                            z15 = true;
                                        }
                                        i12++;
                                        zArr = zArr7;
                                        zS2 = z28;
                                        z15 = z15;
                                    }
                                    zArr2 = zArr;
                                    z8 = z15;
                                } else {
                                    zArr2 = zArr;
                                    M(s47Var, zS);
                                    while (i10 < i6) {
                                        ((zc3) this.p0.get(i10)).M(s47Var, zS);
                                    }
                                    z8 = false;
                                }
                                if (z6 && i9 < 8 && zArr2[2]) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    while (i11 < i6) {
                                        zc3 zc3Var18 = (zc3) this.p0.get(i11);
                                        iMax3 = Math.max(iMax3, zc3Var18.o() + zc3Var18.X);
                                        iMax4 = Math.max(iMax4, zc3Var18.i() + zc3Var18.Y);
                                    }
                                    iMax5 = Math.max(this.a0, iMax3);
                                    iMax6 = Math.max(this.b0, iMax4);
                                    z8 = z8;
                                    r12 = r12;
                                    if (i4 == 2 && o() < iMax5) {
                                        z8 = z8;
                                        r12 = r12;
                                        K(iMax5);
                                        r22[0] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                    if (i3 == 2 && i() < iMax6) {
                                        H(iMax6);
                                        r22[1] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                }
                                iMax = Math.max(this.a0, o());
                                if (iMax > o()) {
                                    K(iMax);
                                    r8 = 1;
                                    r22[0] = 1;
                                    z9 = true;
                                    r18 = 1;
                                } else {
                                    r8 = 1;
                                    r18 = r12;
                                    z9 = z8;
                                }
                                iMax2 = Math.max(this.b0, i());
                                if (iMax2 > i()) {
                                    H(iMax2);
                                    r22[r8] = r8;
                                    r4 = r8;
                                    z10 = r4 == true ? 1 : 0;
                                } else {
                                    r0 = r18;
                                }
                                if (r0 == 0) {
                                    z10 = z9;
                                    if (r22[0] == 2 && i5 > 0) {
                                        r3 = r0;
                                        z14 = z10;
                                        if (o() > i5) {
                                            this.D0 = r8;
                                            r22[0] = r8;
                                            K(i5);
                                            ?? r15 = r8;
                                            z14 = r15 == true ? 1 : 0;
                                            r3 = r15;
                                        }
                                    }
                                    r0 = r4;
                                    r3 = r0;
                                    r3 = r0;
                                    z14 = z10;
                                    z14 = z10;
                                    r1 = r3;
                                    r1 = r3;
                                    z11 = z14;
                                    z11 = z14;
                                    if (r22[r8] != 2 && i2 > 0 && i() > i2) {
                                        r1 = r3;
                                        z11 = z14;
                                        this.E0 = r8;
                                        r22[r8] = r8;
                                        H(i2);
                                        r2 = 1;
                                        z12 = true;
                                    }
                                    if (i9 > 8) {
                                        z13 = false;
                                    } else {
                                        z13 = z12;
                                    }
                                    r12 = r2;
                                    i8 = i9;
                                    z3 = z6;
                                    mc3Var = mc3Var3;
                                    z4 = z13;
                                } else {
                                    z10 = z9;
                                    r0 = r4;
                                    r1 = r0;
                                    z11 = z10;
                                }
                                r1 = r3;
                                z11 = z14;
                                z12 = z11;
                                r2 = r1;
                                if (i9 > 8) {
                                    z13 = false;
                                } else {
                                    z13 = z12;
                                }
                                r12 = r2;
                                i8 = i9;
                                z3 = z6;
                                mc3Var = mc3Var3;
                                z4 = z13;
                            }
                            z5 = r12 == true ? 1 : 0;
                            this.p0 = arrayList10;
                            if (z5) {
                                r22[0] = i4;
                                r22[1] = i3;
                            }
                            C(s47Var.l);
                        }
                        c2 = 1;
                        dycVar = null;
                        if (r22[c2] == 2) {
                            size2 = arrayList9.size();
                            i21 = 0;
                            i22 = 0;
                            dycVar2 = null;
                            while (i22 < size2) {
                                Object obj9 = arrayList9.get(i22);
                                i22++;
                                dycVar3 = (dyc) obj9;
                                if (dycVar3.c != 0) {
                                    dycVar2 = dycVar3;
                                    i21 = iB;
                                }
                            }
                            if (dycVar2 != null) {
                                J(1);
                                H(i21);
                            } else {
                                dycVar2 = null;
                            }
                        } else {
                            dycVar2 = null;
                        }
                        if (dycVar == null) {
                        }
                        i4 = i17;
                        if (i4 == 2) {
                            i18 = i14;
                            if (i18 < o()) {
                            }
                            iO = o();
                            i3 = i16;
                            if (i3 == 2) {
                                i19 = i15;
                                if (i19 < i()) {
                                }
                                i20 = i();
                                i2 = i20;
                                i5 = iO;
                                z = true;
                                if (S(64)) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                s47Var.getClass();
                                s47Var.g = false;
                                if (this.C0 == 0) {
                                    c = 1;
                                } else {
                                    c = 1;
                                }
                                ArrayList arrayList11 = this.p0;
                                if (r22[0] != 2) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                this.y0 = 0;
                                this.z0 = 0;
                                i6 = i;
                                while (i7 < i6) {
                                    zc3Var2 = (zc3) this.p0.get(i7);
                                    if (zc3Var2 instanceof ad3) {
                                        ((ad3) zc3Var2).Q();
                                    }
                                }
                                zS = S(64);
                                r12 = z;
                                i8 = 0;
                                z4 = true;
                                while (z4) {
                                    i9 = i8 + 1;
                                    s47Var.t();
                                    this.y0 = 0;
                                    this.z0 = 0;
                                    e(s47Var);
                                    while (i13 < i6) {
                                        ((zc3) this.p0.get(i13)).e(s47Var);
                                    }
                                    O(s47Var);
                                    weakReference = this.F0;
                                    if (weakReference != null) {
                                        if (weakReference.get() != null) {
                                            mc3Var3 = mc3Var;
                                            z6 = z3;
                                            s47Var.f(s47Var.k((mc3) this.F0.get()), s47Var.k(mc3Var3), 0, 5);
                                            this.F0 = null;
                                        } else {
                                            mc3Var3 = mc3Var;
                                            z6 = z3;
                                        }
                                        weakReference2 = this.H0;
                                        if (weakReference2 != null) {
                                            s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                                            this.H0 = null;
                                        }
                                        weakReference3 = this.G0;
                                        if (weakReference3 != null) {
                                            mc3Var4 = mc3Var2;
                                            mc3Var2 = mc3Var4;
                                            s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                                            this.G0 = null;
                                        }
                                        weakReference4 = this.I0;
                                        if (weakReference4 == null) {
                                        }
                                        s47Var.p();
                                        z7 = true;
                                    } else {
                                        mc3Var3 = mc3Var;
                                        z6 = z3;
                                        weakReference2 = this.H0;
                                        if (weakReference2 != null) {
                                            s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                                            this.H0 = null;
                                        }
                                        weakReference3 = this.G0;
                                        if (weakReference3 != null) {
                                            mc3Var4 = mc3Var2;
                                            mc3Var2 = mc3Var4;
                                            s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                                            this.G0 = null;
                                        }
                                        weakReference4 = this.I0;
                                        if (weakReference4 == null) {
                                        }
                                        s47Var.p();
                                        z7 = true;
                                    }
                                    zArr = abf.a;
                                    if (z7) {
                                        zArr[2] = false;
                                        zS2 = S(64);
                                        M(s47Var, zS2);
                                        size = this.p0.size();
                                        i12 = 0;
                                        z15 = false;
                                        while (i12 < size) {
                                            zc3Var = (zc3) this.p0.get(i12);
                                            zc3Var.M(s47Var, zS2);
                                            boolean[] zArr8 = zArr;
                                            boolean z29 = zS2;
                                            if (zc3Var.h == -1) {
                                                z15 = true;
                                            } else {
                                                z15 = true;
                                            }
                                            i12++;
                                            zArr = zArr8;
                                            zS2 = z29;
                                            z15 = z15;
                                        }
                                        zArr2 = zArr;
                                        z8 = z15;
                                    } else {
                                        zArr2 = zArr;
                                        M(s47Var, zS);
                                        while (i10 < i6) {
                                            ((zc3) this.p0.get(i10)).M(s47Var, zS);
                                        }
                                        z8 = false;
                                    }
                                    if (z6) {
                                        iMax3 = 0;
                                        iMax4 = 0;
                                        while (i11 < i6) {
                                            zc3 zc3Var19 = (zc3) this.p0.get(i11);
                                            iMax3 = Math.max(iMax3, zc3Var19.o() + zc3Var19.X);
                                            iMax4 = Math.max(iMax4, zc3Var19.i() + zc3Var19.Y);
                                        }
                                        iMax5 = Math.max(this.a0, iMax3);
                                        iMax6 = Math.max(this.b0, iMax4);
                                        z8 = z8;
                                        r12 = r12;
                                        if (i4 == 2) {
                                            z8 = z8;
                                            r12 = r12;
                                            K(iMax5);
                                            r22[0] = 2;
                                            z8 = true;
                                            r12 = 1;
                                        }
                                        if (i3 == 2) {
                                            H(iMax6);
                                            r22[1] = 2;
                                            z8 = true;
                                            r12 = 1;
                                        }
                                    }
                                    iMax = Math.max(this.a0, o());
                                    if (iMax > o()) {
                                        K(iMax);
                                        r8 = 1;
                                        r22[0] = 1;
                                        z9 = true;
                                        r18 = 1;
                                    } else {
                                        r8 = 1;
                                        r18 = r12;
                                        z9 = z8;
                                    }
                                    iMax2 = Math.max(this.b0, i());
                                    if (iMax2 > i()) {
                                        H(iMax2);
                                        r22[r8] = r8;
                                        r4 = r8;
                                        z10 = r4 == true ? 1 : 0;
                                    } else {
                                        r0 = r18;
                                    }
                                    if (r0 == 0) {
                                        z10 = z9;
                                        if (r22[0] == 2) {
                                            r3 = r0;
                                            z14 = z10;
                                            if (o() > i5) {
                                                this.D0 = r8;
                                                r22[0] = r8;
                                                K(i5);
                                                ?? r16 = r8;
                                                z14 = r16 == true ? 1 : 0;
                                                r3 = r16;
                                            }
                                        }
                                        r0 = r4;
                                        r3 = r0;
                                        r3 = r0;
                                        z14 = z10;
                                        z14 = z10;
                                        r1 = r3;
                                        r1 = r3;
                                        z11 = z14;
                                        z11 = z14;
                                        if (r22[r8] != 2) {
                                        }
                                        if (i9 > 8) {
                                            z13 = false;
                                        } else {
                                            z13 = z12;
                                        }
                                        r12 = r2;
                                        i8 = i9;
                                        z3 = z6;
                                        mc3Var = mc3Var3;
                                        z4 = z13;
                                    } else {
                                        z10 = z9;
                                        r0 = r4;
                                        r1 = r0;
                                        z11 = z10;
                                    }
                                    r1 = r3;
                                    z11 = z14;
                                    z12 = z11;
                                    r2 = r1;
                                    if (i9 > 8) {
                                        z13 = false;
                                    } else {
                                        z13 = z12;
                                    }
                                    r12 = r2;
                                    i8 = i9;
                                    z3 = z6;
                                    mc3Var = mc3Var3;
                                    z4 = z13;
                                }
                                z5 = r12 == true ? 1 : 0;
                                this.p0 = arrayList11;
                                if (z5) {
                                    r22[0] = i4;
                                    r22[1] = i3;
                                }
                                C(s47Var.l);
                            }
                            i19 = i15;
                            i20 = i19;
                            i2 = i20;
                            i5 = iO;
                            z = true;
                            if (S(64)) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            s47Var.getClass();
                            s47Var.g = false;
                            if (this.C0 == 0) {
                                c = 1;
                            } else {
                                c = 1;
                            }
                            ArrayList arrayList12 = this.p0;
                            if (r22[0] != 2) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            this.y0 = 0;
                            this.z0 = 0;
                            i6 = i;
                            while (i7 < i6) {
                                zc3Var2 = (zc3) this.p0.get(i7);
                                if (zc3Var2 instanceof ad3) {
                                    ((ad3) zc3Var2).Q();
                                }
                            }
                            zS = S(64);
                            r12 = z;
                            i8 = 0;
                            z4 = true;
                            while (z4) {
                                i9 = i8 + 1;
                                s47Var.t();
                                this.y0 = 0;
                                this.z0 = 0;
                                e(s47Var);
                                while (i13 < i6) {
                                    ((zc3) this.p0.get(i13)).e(s47Var);
                                }
                                O(s47Var);
                                weakReference = this.F0;
                                if (weakReference != null) {
                                    if (weakReference.get() != null) {
                                        mc3Var3 = mc3Var;
                                        z6 = z3;
                                        s47Var.f(s47Var.k((mc3) this.F0.get()), s47Var.k(mc3Var3), 0, 5);
                                        this.F0 = null;
                                    } else {
                                        mc3Var3 = mc3Var;
                                        z6 = z3;
                                    }
                                    weakReference2 = this.H0;
                                    if (weakReference2 != null) {
                                        s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference3 = this.G0;
                                    if (weakReference3 != null) {
                                        mc3Var4 = mc3Var2;
                                        mc3Var2 = mc3Var4;
                                        s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                                        this.G0 = null;
                                    }
                                    weakReference4 = this.I0;
                                    if (weakReference4 == null) {
                                    }
                                    s47Var.p();
                                    z7 = true;
                                } else {
                                    mc3Var3 = mc3Var;
                                    z6 = z3;
                                    weakReference2 = this.H0;
                                    if (weakReference2 != null) {
                                        s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference3 = this.G0;
                                    if (weakReference3 != null) {
                                        mc3Var4 = mc3Var2;
                                        mc3Var2 = mc3Var4;
                                        s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                                        this.G0 = null;
                                    }
                                    weakReference4 = this.I0;
                                    if (weakReference4 == null) {
                                    }
                                    s47Var.p();
                                    z7 = true;
                                }
                                zArr = abf.a;
                                if (z7) {
                                    zArr[2] = false;
                                    zS2 = S(64);
                                    M(s47Var, zS2);
                                    size = this.p0.size();
                                    i12 = 0;
                                    z15 = false;
                                    while (i12 < size) {
                                        zc3Var = (zc3) this.p0.get(i12);
                                        zc3Var.M(s47Var, zS2);
                                        boolean[] zArr9 = zArr;
                                        boolean z210 = zS2;
                                        if (zc3Var.h == -1) {
                                            z15 = true;
                                        } else {
                                            z15 = true;
                                        }
                                        i12++;
                                        zArr = zArr9;
                                        zS2 = z210;
                                        z15 = z15;
                                    }
                                    zArr2 = zArr;
                                    z8 = z15;
                                } else {
                                    zArr2 = zArr;
                                    M(s47Var, zS);
                                    while (i10 < i6) {
                                        ((zc3) this.p0.get(i10)).M(s47Var, zS);
                                    }
                                    z8 = false;
                                }
                                if (z6) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    while (i11 < i6) {
                                        zc3 zc3Var110 = (zc3) this.p0.get(i11);
                                        iMax3 = Math.max(iMax3, zc3Var110.o() + zc3Var110.X);
                                        iMax4 = Math.max(iMax4, zc3Var110.i() + zc3Var110.Y);
                                    }
                                    iMax5 = Math.max(this.a0, iMax3);
                                    iMax6 = Math.max(this.b0, iMax4);
                                    z8 = z8;
                                    r12 = r12;
                                    if (i4 == 2) {
                                        z8 = z8;
                                        r12 = r12;
                                        K(iMax5);
                                        r22[0] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                    if (i3 == 2) {
                                        H(iMax6);
                                        r22[1] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                }
                                iMax = Math.max(this.a0, o());
                                if (iMax > o()) {
                                    K(iMax);
                                    r8 = 1;
                                    r22[0] = 1;
                                    z9 = true;
                                    r18 = 1;
                                } else {
                                    r8 = 1;
                                    r18 = r12;
                                    z9 = z8;
                                }
                                iMax2 = Math.max(this.b0, i());
                                if (iMax2 > i()) {
                                    H(iMax2);
                                    r22[r8] = r8;
                                    r4 = r8;
                                    z10 = r4 == true ? 1 : 0;
                                } else {
                                    r0 = r18;
                                }
                                if (r0 == 0) {
                                    z10 = z9;
                                    if (r22[0] == 2) {
                                        r3 = r0;
                                        z14 = z10;
                                        if (o() > i5) {
                                            this.D0 = r8;
                                            r22[0] = r8;
                                            K(i5);
                                            ?? r17 = r8;
                                            z14 = r17 == true ? 1 : 0;
                                            r3 = r17;
                                        }
                                    }
                                    r0 = r4;
                                    r3 = r0;
                                    r3 = r0;
                                    z14 = z10;
                                    z14 = z10;
                                    r1 = r3;
                                    r1 = r3;
                                    z11 = z14;
                                    z11 = z14;
                                    if (r22[r8] != 2) {
                                    }
                                    if (i9 > 8) {
                                        z13 = false;
                                    } else {
                                        z13 = z12;
                                    }
                                    r12 = r2;
                                    i8 = i9;
                                    z3 = z6;
                                    mc3Var = mc3Var3;
                                    z4 = z13;
                                } else {
                                    z10 = z9;
                                    r0 = r4;
                                    r1 = r0;
                                    z11 = z10;
                                }
                                r1 = r3;
                                z11 = z14;
                                z12 = z11;
                                r2 = r1;
                                if (i9 > 8) {
                                    z13 = false;
                                } else {
                                    z13 = z12;
                                }
                                r12 = r2;
                                i8 = i9;
                                z3 = z6;
                                mc3Var = mc3Var3;
                                z4 = z13;
                            }
                            z5 = r12 == true ? 1 : 0;
                            this.p0 = arrayList12;
                            if (z5) {
                                r22[0] = i4;
                                r22[1] = i3;
                            }
                            C(s47Var.l);
                        }
                        i18 = i14;
                        iO = i18;
                        i3 = i16;
                        if (i3 == 2) {
                            i19 = i15;
                            if (i19 < i()) {
                            }
                            i20 = i();
                            i2 = i20;
                            i5 = iO;
                            z = true;
                            if (S(64)) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            s47Var.getClass();
                            s47Var.g = false;
                            if (this.C0 == 0) {
                                c = 1;
                            } else {
                                c = 1;
                            }
                            ArrayList arrayList13 = this.p0;
                            if (r22[0] != 2) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            this.y0 = 0;
                            this.z0 = 0;
                            i6 = i;
                            while (i7 < i6) {
                                zc3Var2 = (zc3) this.p0.get(i7);
                                if (zc3Var2 instanceof ad3) {
                                    ((ad3) zc3Var2).Q();
                                }
                            }
                            zS = S(64);
                            r12 = z;
                            i8 = 0;
                            z4 = true;
                            while (z4) {
                                i9 = i8 + 1;
                                s47Var.t();
                                this.y0 = 0;
                                this.z0 = 0;
                                e(s47Var);
                                while (i13 < i6) {
                                    ((zc3) this.p0.get(i13)).e(s47Var);
                                }
                                O(s47Var);
                                weakReference = this.F0;
                                if (weakReference != null) {
                                    if (weakReference.get() != null) {
                                        mc3Var3 = mc3Var;
                                        z6 = z3;
                                        s47Var.f(s47Var.k((mc3) this.F0.get()), s47Var.k(mc3Var3), 0, 5);
                                        this.F0 = null;
                                    } else {
                                        mc3Var3 = mc3Var;
                                        z6 = z3;
                                    }
                                    weakReference2 = this.H0;
                                    if (weakReference2 != null) {
                                        s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference3 = this.G0;
                                    if (weakReference3 != null) {
                                        mc3Var4 = mc3Var2;
                                        mc3Var2 = mc3Var4;
                                        s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                                        this.G0 = null;
                                    }
                                    weakReference4 = this.I0;
                                    if (weakReference4 == null) {
                                    }
                                    s47Var.p();
                                    z7 = true;
                                } else {
                                    mc3Var3 = mc3Var;
                                    z6 = z3;
                                    weakReference2 = this.H0;
                                    if (weakReference2 != null) {
                                        s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference3 = this.G0;
                                    if (weakReference3 != null) {
                                        mc3Var4 = mc3Var2;
                                        mc3Var2 = mc3Var4;
                                        s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                                        this.G0 = null;
                                    }
                                    weakReference4 = this.I0;
                                    if (weakReference4 == null) {
                                    }
                                    s47Var.p();
                                    z7 = true;
                                }
                                zArr = abf.a;
                                if (z7) {
                                    zArr[2] = false;
                                    zS2 = S(64);
                                    M(s47Var, zS2);
                                    size = this.p0.size();
                                    i12 = 0;
                                    z15 = false;
                                    while (i12 < size) {
                                        zc3Var = (zc3) this.p0.get(i12);
                                        zc3Var.M(s47Var, zS2);
                                        boolean[] zArr10 = zArr;
                                        boolean z211 = zS2;
                                        if (zc3Var.h == -1) {
                                            z15 = true;
                                        } else {
                                            z15 = true;
                                        }
                                        i12++;
                                        zArr = zArr10;
                                        zS2 = z211;
                                        z15 = z15;
                                    }
                                    zArr2 = zArr;
                                    z8 = z15;
                                } else {
                                    zArr2 = zArr;
                                    M(s47Var, zS);
                                    while (i10 < i6) {
                                        ((zc3) this.p0.get(i10)).M(s47Var, zS);
                                    }
                                    z8 = false;
                                }
                                if (z6) {
                                    iMax3 = 0;
                                    iMax4 = 0;
                                    while (i11 < i6) {
                                        zc3 zc3Var111 = (zc3) this.p0.get(i11);
                                        iMax3 = Math.max(iMax3, zc3Var111.o() + zc3Var111.X);
                                        iMax4 = Math.max(iMax4, zc3Var111.i() + zc3Var111.Y);
                                    }
                                    iMax5 = Math.max(this.a0, iMax3);
                                    iMax6 = Math.max(this.b0, iMax4);
                                    z8 = z8;
                                    r12 = r12;
                                    if (i4 == 2) {
                                        z8 = z8;
                                        r12 = r12;
                                        K(iMax5);
                                        r22[0] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                    if (i3 == 2) {
                                        H(iMax6);
                                        r22[1] = 2;
                                        z8 = true;
                                        r12 = 1;
                                    }
                                }
                                iMax = Math.max(this.a0, o());
                                if (iMax > o()) {
                                    K(iMax);
                                    r8 = 1;
                                    r22[0] = 1;
                                    z9 = true;
                                    r18 = 1;
                                } else {
                                    r8 = 1;
                                    r18 = r12;
                                    z9 = z8;
                                }
                                iMax2 = Math.max(this.b0, i());
                                if (iMax2 > i()) {
                                    H(iMax2);
                                    r22[r8] = r8;
                                    r4 = r8;
                                    z10 = r4 == true ? 1 : 0;
                                } else {
                                    r0 = r18;
                                }
                                if (r0 == 0) {
                                    z10 = z9;
                                    if (r22[0] == 2) {
                                        r3 = r0;
                                        z14 = z10;
                                        if (o() > i5) {
                                            this.D0 = r8;
                                            r22[0] = r8;
                                            K(i5);
                                            ?? r19 = r8;
                                            z14 = r19 == true ? 1 : 0;
                                            r3 = r19;
                                        }
                                    }
                                    r0 = r4;
                                    r3 = r0;
                                    r3 = r0;
                                    z14 = z10;
                                    z14 = z10;
                                    r1 = r3;
                                    r1 = r3;
                                    z11 = z14;
                                    z11 = z14;
                                    if (r22[r8] != 2) {
                                    }
                                    if (i9 > 8) {
                                        z13 = false;
                                    } else {
                                        z13 = z12;
                                    }
                                    r12 = r2;
                                    i8 = i9;
                                    z3 = z6;
                                    mc3Var = mc3Var3;
                                    z4 = z13;
                                } else {
                                    z10 = z9;
                                    r0 = r4;
                                    r1 = r0;
                                    z11 = z10;
                                }
                                r1 = r3;
                                z11 = z14;
                                z12 = z11;
                                r2 = r1;
                                if (i9 > 8) {
                                    z13 = false;
                                } else {
                                    z13 = z12;
                                }
                                r12 = r2;
                                i8 = i9;
                                z3 = z6;
                                mc3Var = mc3Var3;
                                z4 = z13;
                            }
                            z5 = r12 == true ? 1 : 0;
                            this.p0 = arrayList13;
                            if (z5) {
                                r22[0] = i4;
                                r22[1] = i3;
                            }
                            C(s47Var.l);
                        }
                        i19 = i15;
                        i20 = i19;
                        i2 = i20;
                        i5 = iO;
                        z = true;
                        if (S(64)) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        s47Var.getClass();
                        s47Var.g = false;
                        if (this.C0 == 0) {
                            c = 1;
                        } else {
                            c = 1;
                        }
                        ArrayList arrayList14 = this.p0;
                        if (r22[0] != 2) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        this.y0 = 0;
                        this.z0 = 0;
                        i6 = i;
                        while (i7 < i6) {
                            zc3Var2 = (zc3) this.p0.get(i7);
                            if (zc3Var2 instanceof ad3) {
                                ((ad3) zc3Var2).Q();
                            }
                        }
                        zS = S(64);
                        r12 = z;
                        i8 = 0;
                        z4 = true;
                        while (z4) {
                            i9 = i8 + 1;
                            s47Var.t();
                            this.y0 = 0;
                            this.z0 = 0;
                            e(s47Var);
                            while (i13 < i6) {
                                ((zc3) this.p0.get(i13)).e(s47Var);
                            }
                            O(s47Var);
                            weakReference = this.F0;
                            if (weakReference != null) {
                                if (weakReference.get() != null) {
                                    mc3Var3 = mc3Var;
                                    z6 = z3;
                                    s47Var.f(s47Var.k((mc3) this.F0.get()), s47Var.k(mc3Var3), 0, 5);
                                    this.F0 = null;
                                } else {
                                    mc3Var3 = mc3Var;
                                    z6 = z3;
                                }
                                weakReference2 = this.H0;
                                if (weakReference2 != null) {
                                    s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                                    this.H0 = null;
                                }
                                weakReference3 = this.G0;
                                if (weakReference3 != null) {
                                    mc3Var4 = mc3Var2;
                                    mc3Var2 = mc3Var4;
                                    s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                                    this.G0 = null;
                                }
                                weakReference4 = this.I0;
                                if (weakReference4 == null) {
                                }
                                s47Var.p();
                                z7 = true;
                            } else {
                                mc3Var3 = mc3Var;
                                z6 = z3;
                                weakReference2 = this.H0;
                                if (weakReference2 != null) {
                                    s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                                    this.H0 = null;
                                }
                                weakReference3 = this.G0;
                                if (weakReference3 != null) {
                                    mc3Var4 = mc3Var2;
                                    mc3Var2 = mc3Var4;
                                    s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                                    this.G0 = null;
                                }
                                weakReference4 = this.I0;
                                if (weakReference4 == null) {
                                }
                                s47Var.p();
                                z7 = true;
                            }
                            zArr = abf.a;
                            if (z7) {
                                zArr[2] = false;
                                zS2 = S(64);
                                M(s47Var, zS2);
                                size = this.p0.size();
                                i12 = 0;
                                z15 = false;
                                while (i12 < size) {
                                    zc3Var = (zc3) this.p0.get(i12);
                                    zc3Var.M(s47Var, zS2);
                                    boolean[] zArr11 = zArr;
                                    boolean z212 = zS2;
                                    if (zc3Var.h == -1) {
                                        z15 = true;
                                    } else {
                                        z15 = true;
                                    }
                                    i12++;
                                    zArr = zArr11;
                                    zS2 = z212;
                                    z15 = z15;
                                }
                                zArr2 = zArr;
                                z8 = z15;
                            } else {
                                zArr2 = zArr;
                                M(s47Var, zS);
                                while (i10 < i6) {
                                    ((zc3) this.p0.get(i10)).M(s47Var, zS);
                                }
                                z8 = false;
                            }
                            if (z6) {
                                iMax3 = 0;
                                iMax4 = 0;
                                while (i11 < i6) {
                                    zc3 zc3Var112 = (zc3) this.p0.get(i11);
                                    iMax3 = Math.max(iMax3, zc3Var112.o() + zc3Var112.X);
                                    iMax4 = Math.max(iMax4, zc3Var112.i() + zc3Var112.Y);
                                }
                                iMax5 = Math.max(this.a0, iMax3);
                                iMax6 = Math.max(this.b0, iMax4);
                                z8 = z8;
                                r12 = r12;
                                if (i4 == 2) {
                                    z8 = z8;
                                    r12 = r12;
                                    K(iMax5);
                                    r22[0] = 2;
                                    z8 = true;
                                    r12 = 1;
                                }
                                if (i3 == 2) {
                                    H(iMax6);
                                    r22[1] = 2;
                                    z8 = true;
                                    r12 = 1;
                                }
                            }
                            iMax = Math.max(this.a0, o());
                            if (iMax > o()) {
                                K(iMax);
                                r8 = 1;
                                r22[0] = 1;
                                z9 = true;
                                r18 = 1;
                            } else {
                                r8 = 1;
                                r18 = r12;
                                z9 = z8;
                            }
                            iMax2 = Math.max(this.b0, i());
                            if (iMax2 > i()) {
                                H(iMax2);
                                r22[r8] = r8;
                                r4 = r8;
                                z10 = r4 == true ? 1 : 0;
                            } else {
                                r0 = r18;
                            }
                            if (r0 == 0) {
                                z10 = z9;
                                if (r22[0] == 2) {
                                    r3 = r0;
                                    z14 = z10;
                                    if (o() > i5) {
                                        this.D0 = r8;
                                        r22[0] = r8;
                                        K(i5);
                                        ?? r110 = r8;
                                        z14 = r110 == true ? 1 : 0;
                                        r3 = r110;
                                    }
                                }
                                r0 = r4;
                                r3 = r0;
                                r3 = r0;
                                z14 = z10;
                                z14 = z10;
                                r1 = r3;
                                r1 = r3;
                                z11 = z14;
                                z11 = z14;
                                if (r22[r8] != 2) {
                                }
                                if (i9 > 8) {
                                    z13 = false;
                                } else {
                                    z13 = z12;
                                }
                                r12 = r2;
                                i8 = i9;
                                z3 = z6;
                                mc3Var = mc3Var3;
                                z4 = z13;
                            } else {
                                z10 = z9;
                                r0 = r4;
                                r1 = r0;
                                z11 = z10;
                            }
                            r1 = r3;
                            z11 = z14;
                            z12 = z11;
                            r2 = r1;
                            if (i9 > 8) {
                                z13 = false;
                            } else {
                                z13 = z12;
                            }
                            r12 = r2;
                            i8 = i9;
                            z3 = z6;
                            mc3Var = mc3Var3;
                            z4 = z13;
                        }
                        z5 = r12 == true ? 1 : 0;
                        this.p0 = arrayList14;
                        if (z5) {
                            r22[0] = i4;
                            r22[1] = i3;
                        }
                        C(s47Var.l);
                    }
                }
                i2 = i15;
                i3 = i16;
                i5 = i14;
                i4 = i17;
            }
        }
        z = false;
        if (S(64)) {
            z2 = true;
        } else {
            z2 = true;
        }
        s47Var.getClass();
        s47Var.g = false;
        if (this.C0 == 0) {
            c = 1;
        } else {
            c = 1;
        }
        ArrayList arrayList15 = this.p0;
        if (r22[0] != 2) {
            z3 = true;
        } else {
            z3 = true;
        }
        this.y0 = 0;
        this.z0 = 0;
        i6 = i;
        while (i7 < i6) {
            zc3Var2 = (zc3) this.p0.get(i7);
            if (zc3Var2 instanceof ad3) {
                ((ad3) zc3Var2).Q();
            }
        }
        zS = S(64);
        r12 = z;
        i8 = 0;
        z4 = true;
        while (z4) {
            i9 = i8 + 1;
            s47Var.t();
            this.y0 = 0;
            this.z0 = 0;
            e(s47Var);
            while (i13 < i6) {
                ((zc3) this.p0.get(i13)).e(s47Var);
            }
            O(s47Var);
            weakReference = this.F0;
            if (weakReference != null) {
                if (weakReference.get() != null) {
                    mc3Var3 = mc3Var;
                    z6 = z3;
                    s47Var.f(s47Var.k((mc3) this.F0.get()), s47Var.k(mc3Var3), 0, 5);
                    this.F0 = null;
                } else {
                    mc3Var3 = mc3Var;
                    z6 = z3;
                }
                weakReference2 = this.H0;
                if (weakReference2 != null) {
                    s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                    this.H0 = null;
                }
                weakReference3 = this.G0;
                if (weakReference3 != null) {
                    mc3Var4 = mc3Var2;
                    mc3Var2 = mc3Var4;
                    s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                    this.G0 = null;
                }
                weakReference4 = this.I0;
                if (weakReference4 == null) {
                }
                s47Var.p();
                z7 = true;
            } else {
                mc3Var3 = mc3Var;
                z6 = z3;
                weakReference2 = this.H0;
                if (weakReference2 != null) {
                    s47Var.f(s47Var.k(this.K), s47Var.k((mc3) this.H0.get()), 0, 5);
                    this.H0 = null;
                }
                weakReference3 = this.G0;
                if (weakReference3 != null) {
                    mc3Var4 = mc3Var2;
                    mc3Var2 = mc3Var4;
                    s47Var.f(s47Var.k((mc3) this.G0.get()), s47Var.k(mc3Var4), 0, 5);
                    this.G0 = null;
                }
                weakReference4 = this.I0;
                if (weakReference4 == null) {
                }
                s47Var.p();
                z7 = true;
            }
            zArr = abf.a;
            if (z7) {
                zArr[2] = false;
                zS2 = S(64);
                M(s47Var, zS2);
                size = this.p0.size();
                i12 = 0;
                z15 = false;
                while (i12 < size) {
                    zc3Var = (zc3) this.p0.get(i12);
                    zc3Var.M(s47Var, zS2);
                    boolean[] zArr12 = zArr;
                    boolean z213 = zS2;
                    if (zc3Var.h == -1) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    i12++;
                    zArr = zArr12;
                    zS2 = z213;
                    z15 = z15;
                }
                zArr2 = zArr;
                z8 = z15;
            } else {
                zArr2 = zArr;
                M(s47Var, zS);
                while (i10 < i6) {
                    ((zc3) this.p0.get(i10)).M(s47Var, zS);
                }
                z8 = false;
            }
            if (z6) {
                iMax3 = 0;
                iMax4 = 0;
                while (i11 < i6) {
                    zc3 zc3Var113 = (zc3) this.p0.get(i11);
                    iMax3 = Math.max(iMax3, zc3Var113.o() + zc3Var113.X);
                    iMax4 = Math.max(iMax4, zc3Var113.i() + zc3Var113.Y);
                }
                iMax5 = Math.max(this.a0, iMax3);
                iMax6 = Math.max(this.b0, iMax4);
                z8 = z8;
                r12 = r12;
                if (i4 == 2) {
                    z8 = z8;
                    r12 = r12;
                    K(iMax5);
                    r22[0] = 2;
                    z8 = true;
                    r12 = 1;
                }
                if (i3 == 2) {
                    H(iMax6);
                    r22[1] = 2;
                    z8 = true;
                    r12 = 1;
                }
            }
            iMax = Math.max(this.a0, o());
            if (iMax > o()) {
                K(iMax);
                r8 = 1;
                r22[0] = 1;
                z9 = true;
                r18 = 1;
            } else {
                r8 = 1;
                r18 = r12;
                z9 = z8;
            }
            iMax2 = Math.max(this.b0, i());
            if (iMax2 > i()) {
                H(iMax2);
                r22[r8] = r8;
                r4 = r8;
                z10 = r4 == true ? 1 : 0;
            } else {
                r0 = r18;
            }
            if (r0 == 0) {
                z10 = z9;
                if (r22[0] == 2) {
                    r3 = r0;
                    z14 = z10;
                    if (o() > i5) {
                        this.D0 = r8;
                        r22[0] = r8;
                        K(i5);
                        ?? r111 = r8;
                        z14 = r111 == true ? 1 : 0;
                        r3 = r111;
                    }
                }
                r0 = r4;
                r3 = r0;
                r3 = r0;
                z14 = z10;
                z14 = z10;
                r1 = r3;
                r1 = r3;
                z11 = z14;
                z11 = z14;
                if (r22[r8] != 2) {
                }
                if (i9 > 8) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                r12 = r2;
                i8 = i9;
                z3 = z6;
                mc3Var = mc3Var3;
                z4 = z13;
            } else {
                z10 = z9;
                r0 = r4;
                r1 = r0;
                z11 = z10;
            }
            r1 = r3;
            z11 = z14;
            z12 = z11;
            r2 = r1;
            if (i9 > 8) {
                z13 = false;
            } else {
                z13 = z12;
            }
            r12 = r2;
            i8 = i9;
            z3 = z6;
            mc3Var = mc3Var3;
            z4 = z13;
        }
        z5 = r12 == true ? 1 : 0;
        this.p0 = arrayList15;
        if (z5) {
            r22[0] = i4;
            r22[1] = i3;
        }
        C(s47Var.l);
    }

    public final boolean S(int i) {
        return (this.C0 & i) == i;
    }

    @Override // defpackage.zc3
    public final void l(StringBuilder sb) {
        sb.append(this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.T);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.U);
        sb.append("\n");
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zc3) obj).l(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}

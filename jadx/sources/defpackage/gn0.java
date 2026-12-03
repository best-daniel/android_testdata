package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class gn0 implements Serializable {
    public final Stack X;
    public final TreeMap Y;
    public int Z;
    public final transient pvc a;
    public final int b;
    public final ArrayList c;
    public final int d;
    public e4d e;
    public final ArrayList f;
    public final TreeMap g;
    public boolean y1;
    public final transient int z1;

    public gn0(gn0 gn0Var, m0 m0Var, int i) {
        this.a = new pvc(i > 0 ? new c62(m0Var, i) : new c62(m0Var));
        this.b = gn0Var.b;
        this.d = gn0Var.d;
        this.e = gn0Var.e;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.addAll(gn0Var.f);
        this.g = new TreeMap();
        for (Integer num : gn0Var.g.keySet()) {
            this.g.put(num, (LinkedList) ((LinkedList) gn0Var.g.get(num)).clone());
        }
        Stack stack = new Stack();
        this.X = stack;
        stack.addAll(gn0Var.X);
        this.c = new ArrayList();
        Iterator it = gn0Var.c.iterator();
        while (it.hasNext()) {
            this.c.add(((ln0) it.next()).clone());
        }
        this.Y = new TreeMap((Map) gn0Var.Y);
        this.Z = gn0Var.Z;
        this.z1 = gn0Var.z1;
        this.y1 = gn0Var.y1;
        c();
    }

    public static void e(e4d e4dVar, int i, int i2, int i3) {
        if (e4dVar != null) {
            byte[] bArrC = mmf.c(e4dVar.b);
            int i4 = e4dVar.a;
            if (i4 < i2 || i4 > i3 || bArrC.length != i) {
                oq3.j("XMSS node in BDS state out of bounds");
            }
        }
    }

    public final void a(byte[] bArr, byte[] bArr2, tg8 tg8Var) {
        tg8 tg8Var2;
        int i;
        tg8 tg8Var3 = tg8Var;
        long j = tg8Var3.b;
        int i2 = tg8Var3.a;
        int i3 = 0;
        hv6 hv6Var = new hv6(0);
        hv6Var.c = i2;
        hv6Var.b = j;
        iv6 iv6Var = new iv6(hv6Var);
        xl5 xl5Var = new xl5();
        xl5Var.c = i2;
        xl5Var.b = j;
        yl5 yl5Var = new yl5(xl5Var);
        int i4 = 0;
        while (true) {
            int i5 = this.b;
            int i6 = 1 << i5;
            Stack stack = this.X;
            if (i4 >= i6) {
                this.e = (e4d) stack.pop();
                return;
            }
            hv6 hv6Var2 = new hv6(1);
            hv6Var2.c = tg8Var3.a;
            hv6Var2.b = tg8Var3.b;
            hv6Var2.e = i4;
            hv6Var2.f = tg8Var3.f;
            hv6Var2.g = tg8Var3.g;
            hv6Var2.d = tg8Var3.d;
            tg8 tg8Var4 = new tg8(hv6Var2);
            pvc pvcVar = this.a;
            pvcVar.h(pvcVar.f(bArr2, tg8Var4), bArr);
            nn6 nn6VarD = pvcVar.d(tg8Var4);
            hv6 hv6Var3 = new hv6(i3);
            hv6Var3.c = iv6Var.a;
            hv6Var3.b = iv6Var.b;
            hv6Var3.e = i4;
            hv6Var3.f = iv6Var.f;
            hv6Var3.g = iv6Var.g;
            hv6Var3.d = iv6Var.d;
            iv6Var = new iv6(hv6Var3);
            e4d e4dVarE = kmf.e(pvcVar, nn6VarD, iv6Var);
            xl5 xl5Var2 = new xl5();
            xl5Var2.c = yl5Var.a;
            xl5Var2.b = yl5Var.b;
            xl5Var2.f = i4;
            xl5Var2.d = yl5Var.d;
            yl5Var = new yl5(xl5Var2);
            while (!stack.isEmpty()) {
                int i7 = ((e4d) stack.peek()).a;
                int i8 = e4dVarE.a;
                if (i7 != i8) {
                    break;
                }
                int i9 = i4 / (1 << i8);
                if (i9 == 1) {
                    this.f.add(e4dVarE);
                }
                int i10 = this.d;
                if (i9 == 3) {
                    if (i8 < i5 - i10) {
                        ln0 ln0Var = (ln0) this.c.get(i8);
                        ln0Var.a = e4dVarE;
                        ln0Var.c = i8;
                        tg8Var2 = tg8Var4;
                        if (i8 == ln0Var.b) {
                            ln0Var.f = true;
                        }
                    } else {
                        tg8Var2 = tg8Var4;
                    }
                    i = 3;
                } else {
                    tg8Var2 = tg8Var4;
                    i = 3;
                }
                if (i9 >= i && (i9 & 1) == 1 && i8 >= i5 - i10 && i8 <= i5 - 2) {
                    Integer numValueOf = Integer.valueOf(i8);
                    TreeMap treeMap = this.g;
                    if (treeMap.get(numValueOf) == null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(e4dVarE);
                        treeMap.put(Integer.valueOf(i8), linkedList);
                    } else {
                        ((LinkedList) treeMap.get(Integer.valueOf(i8))).add(e4dVarE);
                    }
                }
                xl5 xl5Var3 = new xl5();
                xl5Var3.c = yl5Var.a;
                xl5Var3.b = yl5Var.b;
                xl5Var3.e = yl5Var.e;
                xl5Var3.f = (yl5Var.f - 1) / 2;
                xl5Var3.d = yl5Var.d;
                yl5 yl5Var2 = new yl5(xl5Var3);
                e4d e4dVarF = kmf.f(pvcVar, (e4d) stack.pop(), e4dVarE, yl5Var2);
                e4dVarE = new e4d(mmf.c(e4dVarF.b), e4dVarF.a + 1);
                xl5 xl5Var4 = new xl5();
                xl5Var4.c = yl5Var2.a;
                xl5Var4.b = yl5Var2.b;
                xl5Var4.e = yl5Var2.e + 1;
                xl5Var4.f = yl5Var2.f;
                xl5Var4.d = yl5Var2.d;
                yl5Var = new yl5(xl5Var4);
                tg8Var4 = tg8Var2;
            }
            stack.push(e4dVarE);
            i4++;
            tg8Var3 = tg8Var4;
            i3 = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [int] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r5v20, types: [int] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [int] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public final void b(byte[] bArr, byte[] bArr2, tg8 tg8Var) {
        int i;
        ?? r9;
        tg8 tg8Var2;
        int i2;
        int i3;
        int i4;
        long j;
        Stack stack;
        int i5;
        int i6;
        int i7;
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        tg8 tg8Var3 = tg8Var;
        long j2 = tg8Var3.b;
        int i8 = tg8Var3.a;
        if (this.y1) {
            oq3.j("index already used");
            return;
        }
        int i9 = this.Z;
        ?? r10 = 1;
        if (i9 > this.z1 - 1) {
            oq3.j("index out of bounds");
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i = this.b;
            if (i11 >= i) {
                i11 = 0;
                break;
            } else if (((i9 >> i11) & 1) == 0) {
                break;
            } else {
                i11++;
            }
        }
        int i12 = (this.Z >> (i11 + 1)) & 1;
        TreeMap treeMap = this.Y;
        ArrayList arrayList = this.f;
        if (i12 == 0 && i11 < i - 1) {
            treeMap.put(Integer.valueOf(i11), (e4d) arrayList.get(i11));
        }
        ArrayList arrayList2 = this.c;
        int i13 = this.d;
        pvc pvcVar = this.a;
        if (i11 == 0) {
            hv6 hv6Var = new hv6(1);
            hv6Var.c = i8;
            hv6Var.b = j2;
            hv6Var.e = this.Z;
            hv6Var.f = tg8Var3.f;
            hv6Var.g = tg8Var3.g;
            hv6Var.d = tg8Var3.d;
            tg8Var3 = new tg8(hv6Var);
            pvcVar.h(pvcVar.f(bArr4, tg8Var3), bArr3);
            nn6 nn6VarD = pvcVar.d(tg8Var3);
            hv6 hv6Var2 = new hv6(0);
            hv6Var2.c = i8;
            hv6Var2.b = j2;
            hv6Var2.e = this.Z;
            hv6Var2.f = 0;
            hv6Var2.g = 0;
            hv6Var2.d = 0;
            arrayList.set(0, kmf.e(pvcVar, nn6VarD, new iv6(hv6Var2)));
        } else {
            ?? r16 = 1;
            xl5 xl5Var = new xl5();
            xl5Var.c = i8;
            xl5Var.b = j2;
            int i14 = i11 - 1;
            xl5Var.e = i14;
            xl5Var.f = this.Z >> i11;
            xl5Var.d = 0;
            yl5 yl5Var = new yl5(xl5Var);
            pvcVar.h(pvcVar.f(bArr4, tg8Var3), bArr3);
            e4d e4dVarF = kmf.f(pvcVar, (e4d) arrayList.get(i14), (e4d) treeMap.get(Integer.valueOf(i14)), yl5Var);
            arrayList.set(i11, new e4d(mmf.c(e4dVarF.b), e4dVarF.a + 1));
            treeMap.remove(Integer.valueOf(i14));
            int i15 = 0;
            while (i15 < i11) {
                arrayList.set(i15, i15 < i - i13 ? ((ln0) arrayList2.get(i15)).a : (e4d) ((LinkedList) this.g.get(Integer.valueOf(i15))).removeFirst());
                i15++;
            }
            int iMin = Math.min(i11, i - i13);
            int i16 = 0;
            while (i16 < iMin) {
                int i17 = ((r16 << i16) * 3) + this.Z + 1;
                if (i17 < (r16 << i)) {
                    ln0 ln0Var = (ln0) arrayList2.get(i16);
                    ln0Var.a = null;
                    ln0Var.c = ln0Var.b;
                    ln0Var.d = i17;
                    r9 = r16;
                    ln0Var.e = r9;
                    ln0Var.f = false;
                } else {
                    r9 = r16;
                }
                i16++;
                r16 = r9;
            }
            r10 = r16;
        }
        ln0 ln0Var2 = null;
        int i18 = 0;
        ?? r11 = r10;
        while (i18 < ((i - i13) >> r11)) {
            int size = arrayList2.size();
            int i19 = i10;
            ln0 ln0Var3 = ln0Var2;
            while (i19 < size) {
                Object obj = arrayList2.get(i19);
                i19++;
                ln0 ln0Var4 = (ln0) obj;
                if (!ln0Var4.f && ln0Var4.e && (ln0Var3 == null || ln0Var4.d() < ln0Var3.d() || (ln0Var4.d() == ln0Var3.d() && ln0Var4.d < ln0Var3.d))) {
                    ln0Var3 = ln0Var4;
                }
            }
            if (ln0Var3 != null) {
                int i20 = ln0Var3.b;
                if (ln0Var3.f || !ln0Var3.e) {
                    oq3.j("finished or not initialized");
                    return;
                }
                hv6 hv6Var3 = new hv6(1);
                hv6Var3.c = tg8Var3.a;
                hv6Var3.b = tg8Var3.b;
                int i21 = ln0Var3.d;
                hv6Var3.e = i21;
                hv6Var3.f = tg8Var3.f;
                hv6Var3.g = tg8Var3.g;
                hv6Var3.d = tg8Var3.d;
                tg8 tg8Var4 = new tg8(hv6Var3);
                tg8 tg8Var5 = tg8Var3;
                int i22 = i18;
                long j3 = tg8Var4.b;
                tg8Var2 = tg8Var5;
                hv6 hv6Var4 = new hv6(i10);
                int i23 = tg8Var4.a;
                hv6Var4.c = i23;
                hv6Var4.b = j3;
                hv6Var4.e = i21;
                i3 = i;
                iv6 iv6Var = new iv6(hv6Var4);
                xl5 xl5Var2 = new xl5();
                xl5Var2.c = i23;
                xl5Var2.b = j3;
                xl5Var2.f = i21;
                yl5 yl5Var2 = new yl5(xl5Var2);
                pvcVar.h(pvcVar.f(bArr4, tg8Var4), bArr3);
                e4d e4dVarE = kmf.e(pvcVar, pvcVar.d(tg8Var4), iv6Var);
                while (true) {
                    i4 = yl5Var2.d;
                    j = yl5Var2.b;
                    stack = this.X;
                    boolean zIsEmpty = stack.isEmpty();
                    i5 = yl5Var2.f;
                    i6 = yl5Var2.e;
                    i7 = yl5Var2.a;
                    if (zIsEmpty || ((e4d) stack.peek()).a != e4dVarE.a || ((e4d) stack.peek()).a == i20) {
                        break;
                    }
                    xl5 xl5Var3 = new xl5();
                    xl5Var3.c = i7;
                    xl5Var3.b = j;
                    xl5Var3.e = i6;
                    xl5Var3.f = (i5 - 1) / 2;
                    xl5Var3.d = i4;
                    yl5 yl5Var3 = new yl5(xl5Var3);
                    e4d e4dVarF2 = kmf.f(pvcVar, (e4d) stack.pop(), e4dVarE, yl5Var3);
                    e4dVarE = new e4d(mmf.c(e4dVarF2.b), e4dVarF2.a + 1);
                    xl5 xl5Var4 = new xl5();
                    xl5Var4.c = yl5Var3.a;
                    xl5Var4.b = yl5Var3.b;
                    xl5Var4.e = yl5Var3.e + 1;
                    xl5Var4.f = yl5Var3.f;
                    xl5Var4.d = yl5Var3.d;
                    yl5Var2 = new yl5(xl5Var4);
                }
                e4d e4dVar = ln0Var3.a;
                if (e4dVar == null) {
                    ln0Var3.a = e4dVarE;
                    i2 = i22;
                } else {
                    i2 = i22;
                    if (e4dVar.a == e4dVarE.a) {
                        xl5 xl5Var5 = new xl5();
                        xl5Var5.c = i7;
                        xl5Var5.b = j;
                        xl5Var5.e = i6;
                        xl5Var5.f = (i5 - 1) / 2;
                        xl5Var5.d = i4;
                        e4dVarE = new e4d(mmf.c(kmf.f(pvcVar, e4dVar, e4dVarE, new yl5(xl5Var5)).b), ln0Var3.a.a + 1);
                        ln0Var3.a = e4dVarE;
                    } else {
                        stack.push(e4dVarE);
                    }
                }
                if (ln0Var3.a.a == i20) {
                    ln0Var3.f = true;
                } else {
                    ln0Var3.c = e4dVarE.a;
                    ln0Var3.d++;
                }
            } else {
                tg8Var2 = tg8Var3;
                i2 = i18;
                i3 = i;
            }
            i18 = i2 + 1;
            bArr3 = bArr;
            bArr4 = bArr2;
            tg8Var3 = tg8Var2;
            i = i3;
            i10 = 0;
            r11 = 1;
            ln0Var2 = null;
        }
        this.Z++;
    }

    public final void c() {
        int i;
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            oq3.j("authenticationPath == null");
            return;
        }
        TreeMap treeMap = this.g;
        if (treeMap == null) {
            oq3.j("retain == null");
            return;
        }
        Stack stack = this.X;
        if (stack == null) {
            oq3.j("stack == null");
            return;
        }
        ArrayList arrayList2 = this.c;
        if (arrayList2 == null) {
            oq3.j("treeHashInstances == null");
            return;
        }
        TreeMap treeMap2 = this.Y;
        if (treeMap2 == null) {
            oq3.j("keep == null");
            return;
        }
        int i2 = this.b;
        if (i2 < 2 || i2 > 30) {
            oq3.j("treeHeight in BDS state out of bounds");
            return;
        }
        int i3 = this.d;
        if (i3 <= i2 && i3 >= 2) {
            int i4 = i2 - i3;
            if ((i4 & 1) == 0) {
                int i5 = (1 << i2) - 1;
                int i6 = this.z1;
                if (i6 < 0 || i6 > i5 || (i = this.Z) < 0 || i > i6 + 1) {
                    oq3.j("index in BDS state out of bounds");
                    return;
                }
                e4d e4dVar = this.e;
                if (e4dVar == null) {
                    if (!arrayList.isEmpty()) {
                        oq3.j("authenticationPath present without root");
                        return;
                    }
                } else if (e4dVar.a != i2 || arrayList.size() != i2) {
                    oq3.j("inconsistent root or authenticationPath in BDS state");
                    return;
                }
                if (arrayList2.size() != i4 || treeMap.size() > i3 - 1 || stack.size() > i2 || treeMap2.size() > i2) {
                    oq3.j("inconsistent collection size in BDS state");
                    return;
                }
                return;
            }
        }
        oq3.j("k in BDS state out of bounds");
    }

    /* JADX WARN: Code duplicated, block: B:75:0x012a  */
    public final void d(g4d g4dVar) {
        String str;
        int i;
        int i2;
        c();
        int i3 = g4dVar.b;
        int i4 = this.b;
        if (i4 == i3) {
            int i5 = g4dVar.c;
            int i6 = this.d;
            if (i6 == i5) {
                int i7 = g4dVar.g;
                e(this.e, i7, i4, i4);
                int i8 = 0;
                while (true) {
                    ArrayList arrayList = this.f;
                    if (i8 < arrayList.size()) {
                        e4d e4dVar = (e4d) arrayList.get(i8);
                        if (e4dVar == null) {
                            oq3.j("null XMSS node in BDS state");
                            return;
                        } else {
                            e(e4dVar, i7, i8, i8);
                            i8++;
                        }
                    } else {
                        TreeMap treeMap = this.g;
                        for (Integer num : treeMap.keySet()) {
                            if (num.intValue() < i4 - i6 || num.intValue() > i4 - 2) {
                                str = "retain height in BDS state out of bounds";
                                break;
                            }
                            List<e4d> list = (List) treeMap.get(num);
                            int iIntValue = (1 << ((i4 - num.intValue()) - 1)) - 1;
                            if (list == null || list.size() > iIntValue) {
                                str = "retain queue in BDS state out of bounds";
                                break;
                            }
                            int iIntValue2 = num.intValue();
                            int iIntValue3 = num.intValue();
                            for (e4d e4dVar2 : list) {
                                if (e4dVar2 == null) {
                                    oq3.j("null XMSS node in BDS state");
                                    return;
                                }
                                e(e4dVar2, i7, iIntValue2, iIntValue3);
                            }
                        }
                        for (e4d e4dVar3 : this.X) {
                            if (e4dVar3 == null) {
                                oq3.j("null XMSS node in BDS state");
                                return;
                            }
                            e(e4dVar3, i7, 0, i4);
                        }
                        int i9 = 0;
                        while (true) {
                            ArrayList arrayList2 = this.c;
                            if (i9 >= arrayList2.size()) {
                                TreeMap treeMap2 = this.Y;
                                for (Integer num2 : treeMap2.keySet()) {
                                    if (num2.intValue() < 0 || num2.intValue() > i4 - 2) {
                                        str = "keep height in BDS state out of bounds";
                                        break;
                                    }
                                    e4d e4dVar4 = (e4d) treeMap2.get(num2);
                                    int iIntValue4 = num2.intValue();
                                    int iIntValue5 = num2.intValue();
                                    if (e4dVar4 == null) {
                                        oq3.j("null XMSS node in BDS state");
                                        return;
                                    }
                                    e(e4dVar4, i7, iIntValue4, iIntValue5);
                                }
                                return;
                            }
                            ln0 ln0Var = (ln0) arrayList2.get(i9);
                            if (ln0Var == null || ln0Var.b != i9 || (i = ln0Var.c) < 0 || i > i9 || (i2 = ln0Var.d) < 0 || i2 > (1 << i4) - 1) {
                                str = "tree hash in BDS state out of bounds";
                                break;
                            } else {
                                e(ln0Var.a, i7, 0, i9);
                                i9++;
                            }
                        }
                    }
                }
            } else {
                str = "BDS state does not match XMSS parameters";
            }
        } else {
            str = "BDS state does not match XMSS parameters";
        }
        oq3.j(str);
    }

    public final void f(byte[] bArr) {
        e4d e4dVar = this.e;
        if (e4dVar == null || bArr == null || Arrays.equals(mmf.c(e4dVar.b), bArr)) {
            return;
        }
        oq3.j("BDS state root does not match the private key root");
    }

    public gn0(gn0 gn0Var) {
        this.a = new pvc((c62) gn0Var.a.d);
        this.b = gn0Var.b;
        this.d = gn0Var.d;
        this.e = gn0Var.e;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.addAll(gn0Var.f);
        this.g = new TreeMap();
        for (Integer num : gn0Var.g.keySet()) {
            this.g.put(num, (LinkedList) ((LinkedList) gn0Var.g.get(num)).clone());
        }
        Stack stack = new Stack();
        this.X = stack;
        stack.addAll(gn0Var.X);
        this.c = new ArrayList();
        Iterator it = gn0Var.c.iterator();
        while (it.hasNext()) {
            this.c.add(((ln0) it.next()).clone());
        }
        this.Y = new TreeMap((Map) gn0Var.Y);
        this.Z = gn0Var.Z;
        this.z1 = gn0Var.z1;
        this.y1 = gn0Var.y1;
    }

    public gn0(int i, int i2, int i3, int i4, boolean z, e4d e4dVar, ArrayList arrayList, TreeMap treeMap, Stack stack, ArrayList arrayList2, TreeMap treeMap2) {
        this.a = null;
        this.b = i;
        this.d = i2;
        this.z1 = i3;
        this.Z = i4;
        this.y1 = z;
        this.e = e4dVar;
        this.f = arrayList;
        this.g = new TreeMap();
        for (Integer num : treeMap.keySet()) {
            this.g.put(num, new LinkedList((Collection) treeMap.get(num)));
        }
        this.X = stack;
        this.c = arrayList2;
        this.Y = treeMap2;
        c();
    }

    public gn0(gn0 gn0Var, byte[] bArr, byte[] bArr2, tg8 tg8Var) {
        this.a = new pvc((c62) gn0Var.a.d);
        this.b = gn0Var.b;
        this.d = gn0Var.d;
        this.e = gn0Var.e;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.addAll(gn0Var.f);
        this.g = new TreeMap();
        for (Integer num : gn0Var.g.keySet()) {
            this.g.put(num, (LinkedList) ((LinkedList) gn0Var.g.get(num)).clone());
        }
        Stack stack = new Stack();
        this.X = stack;
        stack.addAll(gn0Var.X);
        this.c = new ArrayList();
        Iterator it = gn0Var.c.iterator();
        while (it.hasNext()) {
            this.c.add(((ln0) it.next()).clone());
        }
        this.Y = new TreeMap((Map) gn0Var.Y);
        this.Z = gn0Var.Z;
        this.z1 = gn0Var.z1;
        this.y1 = false;
        b(bArr, bArr2, tg8Var);
    }

    public gn0(pvc pvcVar, int i, int i2, int i3) {
        this.a = pvcVar;
        this.b = i;
        this.z1 = i3;
        this.d = i2;
        if (i2 <= i && i2 >= 2) {
            int i4 = i - i2;
            if (i4 % 2 == 0) {
                this.f = new ArrayList();
                this.g = new TreeMap();
                this.X = new Stack();
                this.c = new ArrayList();
                for (int i5 = 0; i5 < i4; i5++) {
                    this.c.add(new ln0(i5));
                }
                this.Y = new TreeMap();
                this.Z = 0;
                this.y1 = false;
                return;
            }
        }
        oq3.n("illegal value for BDS parameter k");
        throw null;
    }

    public gn0(g4d g4dVar, byte[] bArr, byte[] bArr2, tg8 tg8Var) {
        pvc pvcVar = new pvc(g4dVar.h);
        int i = g4dVar.b;
        this(pvcVar, i, g4dVar.c, (1 << i) - 1);
        a(bArr, bArr2, tg8Var);
    }
}

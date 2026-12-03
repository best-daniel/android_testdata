package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class hn0 implements Serializable {
    public final Stack X;
    public final TreeMap Y;
    public int Z;
    public final transient pvc a;
    public final int b;
    public final ArrayList c;
    public final int d;
    public f4d e;
    public final ArrayList f;
    public final TreeMap g;
    public boolean y1;
    public transient int z1;

    public hn0(hn0 hn0Var, pvc pvcVar, int i, boolean z) {
        this.a = pvcVar;
        this.b = hn0Var.b;
        this.d = hn0Var.d;
        this.e = hn0Var.e;
        ArrayList arrayList = hn0Var.f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        this.f = arrayList2;
        TreeMap treeMap = hn0Var.g;
        TreeMap treeMap2 = new TreeMap();
        for (Integer num : treeMap.keySet()) {
            treeMap2.put(num, new LinkedList((Collection) treeMap.get(num)));
        }
        this.g = treeMap2;
        Stack stack = hn0Var.X;
        Stack stack2 = new Stack();
        stack2.addAll(stack);
        this.X = stack2;
        ArrayList arrayList3 = hn0Var.c;
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            mn0 mn0Var = (mn0) obj;
            mn0 mn0Var2 = new mn0(mn0Var.b);
            mn0Var2.a = mn0Var.a;
            mn0Var2.c = mn0Var.c;
            mn0Var2.d = mn0Var.d;
            mn0Var2.e = mn0Var.e;
            mn0Var2.f = mn0Var.f;
            arrayList4.add(mn0Var2);
        }
        this.c = arrayList4;
        this.Y = new TreeMap((Map) hn0Var.Y);
        this.Z = hn0Var.Z;
        this.z1 = i;
        this.y1 = z;
    }

    public static void e(f4d f4dVar, int i, int i2, int i3) {
        byte[] bArr;
        if (f4dVar != null) {
            int i4 = f4dVar.a;
            if (i4 < i2 || i4 > i3 || (bArr = f4dVar.b) == null || bArr.length != i) {
                oq3.j("XMSS node in BDS state out of bounds");
            }
        }
    }

    public final void a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4;
        int i;
        int i2;
        byte[] bArrE = hrd.e(bArr3);
        int i3 = 1;
        byte[] bArrH = hmf.h(bArr3, 1);
        char c = 2;
        byte[] bArrH2 = hmf.h(bArr3, 2);
        pvc pvcVar = this.a;
        int i4 = ((wh8) pvcVar.d).b;
        byte[] bArr5 = new byte[i4];
        byte[] bArr6 = new byte[i4 * 2];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = this.b;
            int i8 = i3 << i7;
            Stack stack = this.X;
            if (i6 >= i8) {
                this.e = (f4d) stack.pop();
                return;
            }
            eof.b(bArrE, i6, 16);
            char c2 = c;
            pvcVar.h(pvcVar.g(bArr2, bArrE), bArr);
            w4c w4cVarE = pvcVar.e(bArrE);
            eof.b(bArrH, i6, 16);
            f4d f4dVarB = lmf.b(pvcVar, w4cVarE, bArrH, bArr5, bArr6);
            eof.b(bArrH2, i5, 20);
            eof.b(bArrH2, i6, 24);
            int i9 = i6;
            int i10 = 0;
            while (!stack.isEmpty()) {
                int i11 = ((f4d) stack.peek()).a;
                int i12 = f4dVarB.a;
                if (i11 != i12) {
                    break;
                }
                int i13 = i6 / (i3 << i12);
                if (i13 == i3) {
                    this.f.add(f4dVarB);
                }
                int i14 = this.d;
                pvc pvcVar2 = pvcVar;
                int i15 = 3;
                if (i13 == 3) {
                    if (i12 < i7 - i14) {
                        mn0 mn0Var = (mn0) this.c.get(i12);
                        mn0Var.a = f4dVarB;
                        mn0Var.c = i12;
                        bArr4 = bArrE;
                        if (i12 == mn0Var.b) {
                            i = 1;
                            mn0Var.f = true;
                        }
                        i15 = 3;
                    } else {
                        bArr4 = bArrE;
                    }
                    i = 1;
                    i15 = 3;
                } else {
                    bArr4 = bArrE;
                    i = 1;
                }
                if (i13 < i15 || (i13 & 1) != i) {
                    i2 = i;
                } else {
                    if (i12 >= i7 - i14 && i12 <= i7 - 2) {
                        Integer numValueOf = Integer.valueOf(i12);
                        TreeMap treeMap = this.g;
                        if (treeMap.get(numValueOf) == null) {
                            LinkedList linkedList = new LinkedList();
                            linkedList.add(f4dVarB);
                            treeMap.put(Integer.valueOf(i12), linkedList);
                        } else {
                            ((List) treeMap.get(Integer.valueOf(i12))).add(f4dVarB);
                        }
                    }
                    i2 = 1;
                }
                int i16 = (i9 - 1) / 2;
                eof.b(bArrH2, i16, 24);
                f4dVarB = lmf.c(this.a, (f4d) stack.pop(), f4dVarB, bArrH2, bArr5, bArr6).a();
                int i17 = i10 + 1;
                eof.b(bArrH2, i17, 20);
                i9 = i16;
                i10 = i17;
                i3 = i2;
                pvcVar = pvcVar2;
                bArrE = bArr4;
            }
            stack.push(f4dVarB);
            i6++;
            c = c2;
            i3 = i3;
            pvcVar = pvcVar;
            bArrE = bArrE;
            i5 = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [int] */
    /* JADX WARN: Type inference failed for: r9v15 */
    public final void b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i;
        int i2;
        int i3;
        boolean z;
        f4d f4dVar;
        pvc pvcVar;
        Stack stack;
        byte[] bArr4 = bArr;
        if (this.y1) {
            oq3.j("index already used");
            return;
        }
        int i4 = this.Z;
        if (i4 > this.z1 - 1) {
            oq3.j("index out of bounds");
            return;
        }
        int i5 = 0;
        while (true) {
            i = this.b;
            if (i5 >= i) {
                i5 = 0;
                break;
            } else if (((i4 >> i5) & 1) == 0) {
                break;
            } else {
                i5++;
            }
        }
        int i6 = (this.Z >> (i5 + 1)) & 1;
        TreeMap treeMap = this.Y;
        ArrayList arrayList = this.f;
        if (i6 == 0 && i5 < i - 1) {
            treeMap.put(Integer.valueOf(i5), (f4d) arrayList.get(i5));
        }
        byte[] bArrE = hrd.e(bArr3);
        byte[] bArrH = hmf.h(bArr3, 1);
        byte[] bArrH2 = hmf.h(bArr3, 2);
        pvc pvcVar2 = this.a;
        int i7 = ((wh8) pvcVar2.d).b;
        byte[] bArr5 = new byte[i7];
        byte[] bArr6 = new byte[i7 * 2];
        boolean z2 = true;
        ArrayList arrayList2 = this.c;
        int i8 = this.d;
        if (i5 == 0) {
            eof.b(bArrE, this.Z, 16);
            pvcVar2.h(pvcVar2.g(bArr2, bArrE), bArr4);
            w4c w4cVarE = pvcVar2.e(bArrE);
            eof.b(bArrH, this.Z, 16);
            arrayList.set(0, lmf.b(pvcVar2, w4cVarE, bArrH, bArr5, bArr6));
            i3 = 0;
            i2 = i;
        } else {
            int i9 = i5 - 1;
            eof.b(bArrH2, i9, 20);
            i2 = i;
            eof.b(bArrH2, this.Z >> i5, 24);
            pvcVar2.h(new byte[i7], bArr4);
            f4d f4dVar2 = (f4d) treeMap.get(Integer.valueOf(i9));
            if (f4dVar2 == null) {
                oq3.j("missing keep node in BDS state");
                return;
            }
            arrayList.set(i5, lmf.c(this.a, (f4d) arrayList.get(i9), f4dVar2, bArrH2, bArr5, bArr6).a());
            treeMap.remove(Integer.valueOf(i9));
            for (int i10 = 0; i10 < i5; i10++) {
                if (i10 < i2 - i8) {
                    f4dVar = ((mn0) arrayList2.get(i10)).a;
                } else {
                    List list = (List) this.g.get(Integer.valueOf(i10));
                    if (list == null || list.isEmpty()) {
                        oq3.j("missing retain node in BDS state");
                        return;
                    }
                    f4dVar = (f4d) list.remove(0);
                }
                arrayList.set(i10, f4dVar);
            }
            int iMin = Math.min(i5, i2 - i8);
            int i11 = 0;
            while (i11 < iMin) {
                int i12 = (((z2 ? 1 : 0) << i11) * 3) + this.Z + 1;
                if (i12 < ((z2 ? 1 : 0) << i2)) {
                    mn0 mn0Var = (mn0) arrayList2.get(i11);
                    mn0Var.a = null;
                    mn0Var.c = mn0Var.b;
                    mn0Var.d = i12;
                    z = z2 ? 1 : 0;
                    mn0Var.e = z;
                    mn0Var.f = false;
                } else {
                    z = z2 ? 1 : 0;
                }
                i11++;
                z2 = z;
            }
            i3 = 0;
        }
        ?? r9 = z2;
        mn0 mn0Var2 = null;
        int i13 = i3;
        while (i13 < ((i2 - i8) >> r9)) {
            int size = arrayList2.size();
            mn0 mn0Var3 = mn0Var2;
            int i14 = i3;
            while (i14 < size) {
                Object obj = arrayList2.get(i14);
                i14++;
                mn0 mn0Var4 = (mn0) obj;
                if (!mn0Var4.f && mn0Var4.e && (mn0Var3 == null || mn0Var4.b() < mn0Var3.b() || (mn0Var4.b() == mn0Var3.b() && mn0Var4.d < mn0Var3.d))) {
                    mn0Var3 = mn0Var4;
                }
            }
            if (mn0Var3 != null) {
                int i15 = mn0Var3.b;
                if (mn0Var3.f || !mn0Var3.e) {
                    oq3.j("finished or not initialized");
                    return;
                }
                eof.b(bArrE, mn0Var3.d, 16);
                byte[] bArrH3 = hmf.h(bArrE, 1);
                eof.b(bArrH3, mn0Var3.d, 16);
                byte[] bArrH4 = hmf.h(bArrE, 2);
                eof.b(bArrH4, mn0Var3.d, 24);
                int i16 = mn0Var3.d;
                int i17 = ((wh8) pvcVar2.d).b;
                byte[] bArr7 = new byte[i17];
                byte[] bArr8 = new byte[i17 * 2];
                pvcVar2.h(pvcVar2.g(bArr2, bArrE), bArr4);
                f4d f4dVarB = lmf.b(pvcVar2, pvcVar2.e(bArrE), bArrH3, bArr7, bArr8);
                int i18 = 0;
                while (true) {
                    stack = this.X;
                    if (stack.isEmpty() || ((f4d) stack.peek()).a != f4dVarB.a || ((f4d) stack.peek()).a == i15) {
                        break;
                    }
                    i16 = (i16 - 1) / 2;
                    eof.b(bArrH4, i16, 24);
                    f4d f4dVar3 = (f4d) stack.pop();
                    pvc pvcVar3 = pvcVar2;
                    byte[] bArr9 = bArr7;
                    byte[] bArr10 = bArrH4;
                    f4dVarB = lmf.c(pvcVar3, f4dVar3, f4dVarB, bArr10, bArr9, bArr8).a();
                    i18++;
                    eof.b(bArr10, i18, 20);
                    bArrH4 = bArr10;
                    pvcVar2 = pvcVar3;
                    bArr7 = bArr9;
                }
                byte[] bArr11 = bArr7;
                pvcVar = pvcVar2;
                byte[] bArr12 = bArrH4;
                f4d f4dVar4 = mn0Var3.a;
                if (f4dVar4 == null) {
                    mn0Var3.a = f4dVarB;
                } else if (f4dVar4.a == f4dVarB.a) {
                    eof.b(bArr12, (i16 - 1) / 2, 24);
                    f4dVarB = lmf.c(pvcVar, mn0Var3.a, f4dVarB, bArr12, bArr11, bArr8).a();
                    mn0Var3.a = f4dVarB;
                    eof.b(bArr12, i18 + 1, 20);
                } else {
                    stack.push(f4dVarB);
                }
                if (mn0Var3.a.a == i15) {
                    mn0Var3.f = true;
                } else {
                    mn0Var3.c = f4dVarB.a;
                    mn0Var3.d++;
                }
            } else {
                pvcVar = pvcVar2;
            }
            i13++;
            bArr4 = bArr;
            pvcVar2 = pvcVar;
            r9 = 1;
            mn0Var2 = null;
            i3 = 0;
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
                f4d f4dVar = this.e;
                if (f4dVar == null) {
                    if (!arrayList.isEmpty()) {
                        oq3.j("authenticationPath present without root");
                        return;
                    }
                } else if (f4dVar.a != i2 || arrayList.size() != i2) {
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

    /* JADX WARN: Code duplicated, block: B:75:0x010e  */
    public final void d(h4d h4dVar) {
        String str;
        int i;
        int i2;
        c();
        int i3 = h4dVar.b;
        int i4 = this.b;
        if (i4 == i3) {
            int i5 = h4dVar.c;
            int i6 = this.d;
            if (i6 == i5) {
                int i7 = h4dVar.f;
                e(this.e, i7, i4, i4);
                int i8 = 0;
                while (true) {
                    ArrayList arrayList = this.f;
                    if (i8 < arrayList.size()) {
                        f4d f4dVar = (f4d) arrayList.get(i8);
                        if (f4dVar == null) {
                            oq3.j("null XMSS node in BDS state");
                            return;
                        } else {
                            e(f4dVar, i7, i8, i8);
                            i8++;
                        }
                    } else {
                        TreeMap treeMap = this.g;
                        for (Integer num : treeMap.keySet()) {
                            int iIntValue = num.intValue();
                            if (iIntValue < i4 - i6 || iIntValue > i4 - 2) {
                                str = "retain height in BDS state out of bounds";
                                break;
                            }
                            List<f4d> list = (List) treeMap.get(num);
                            int i9 = (1 << ((i4 - iIntValue) - 1)) - 1;
                            if (list == null || list.size() > i9) {
                                str = "retain queue in BDS state out of bounds";
                                break;
                            }
                            for (f4d f4dVar2 : list) {
                                if (f4dVar2 == null) {
                                    oq3.j("null XMSS node in BDS state");
                                    return;
                                }
                                e(f4dVar2, i7, iIntValue, iIntValue);
                            }
                        }
                        for (f4d f4dVar3 : this.X) {
                            if (f4dVar3 == null) {
                                oq3.j("null XMSS node in BDS state");
                                return;
                            }
                            e(f4dVar3, i7, 0, i4);
                        }
                        int i10 = 0;
                        while (true) {
                            ArrayList arrayList2 = this.c;
                            if (i10 >= arrayList2.size()) {
                                TreeMap treeMap2 = this.Y;
                                for (Integer num2 : treeMap2.keySet()) {
                                    int iIntValue2 = num2.intValue();
                                    if (iIntValue2 < 0 || iIntValue2 > i4 - 2) {
                                        str = "keep height in BDS state out of bounds";
                                        break;
                                    }
                                    f4d f4dVar4 = (f4d) treeMap2.get(num2);
                                    if (f4dVar4 == null) {
                                        oq3.j("null XMSS node in BDS state");
                                        return;
                                    }
                                    e(f4dVar4, i7, iIntValue2, iIntValue2);
                                }
                                return;
                            }
                            mn0 mn0Var = (mn0) arrayList2.get(i10);
                            if (mn0Var == null || mn0Var.b != i10 || (i = mn0Var.c) < 0 || i > i10 || (i2 = mn0Var.d) < 0 || i2 > (1 << i4) - 1) {
                                str = "tree hash in BDS state out of bounds";
                                break;
                            } else {
                                e(mn0Var.a, i7, 0, i10);
                                i10++;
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
        f4d f4dVar = this.e;
        if (f4dVar == null || bArr == null || Arrays.equals(hrd.e(f4dVar.b), bArr)) {
            return;
        }
        oq3.j("BDS state root does not match the private key root");
    }

    public hn0(hn0 hn0Var, m0 m0Var, int i) {
        this(hn0Var, new pvc(i > 0 ? new wh8(m0Var, i) : new wh8(m0Var, c74.a(m0Var).f())), hn0Var.z1, hn0Var.y1);
        c();
    }

    public hn0(int i, int i2, int i3, int i4, boolean z, f4d f4dVar, ArrayList arrayList, TreeMap treeMap, Stack stack, ArrayList arrayList2, TreeMap treeMap2) {
        this.a = null;
        this.b = i;
        this.d = i2;
        this.z1 = i3;
        this.Z = i4;
        this.y1 = z;
        this.e = f4dVar;
        this.f = arrayList;
        this.g = treeMap;
        this.X = stack;
        this.c = arrayList2;
        this.Y = treeMap2;
        c();
    }

    public hn0(pvc pvcVar, int i, int i2, int i3) {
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
                    this.c.add(new mn0(i5));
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

    public hn0(h4d h4dVar, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        pvc pvcVar = new pvc(new wh8(h4dVar.d, h4dVar.f));
        int i = h4dVar.b;
        this(pvcVar, i, h4dVar.c, (1 << i) - 1);
        a(bArr, bArr2, bArr3);
    }
}

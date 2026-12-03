package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f9a implements e9a {
    public final Function1 a;
    public final q68 b;
    public q68 c;

    public f9a(Map map, Function1 function1) {
        q68 q68Var;
        this.a = function1;
        if (map == null || map.isEmpty()) {
            q68Var = null;
        } else {
            q68Var = new q68(map.size());
            for (Map.Entry entry : map.entrySet()) {
                q68Var.m(entry.getKey(), entry.getValue());
            }
        }
        this.b = q68Var;
    }

    @Override // defpackage.e9a
    public final d9a a(String str, ma5 ma5Var) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!g5f.d(str.charAt(i))) {
                q68 q68Var = this.c;
                if (q68Var == null) {
                    long[] jArr = qaa.a;
                    q68Var = new q68();
                    this.c = q68Var;
                }
                Object objG = q68Var.g(str);
                if (objG == null) {
                    objG = new ArrayList();
                    q68Var.m(str, objG);
                }
                ((List) objG).add(ma5Var);
                return new i46(29, q68Var, str, ma5Var);
            }
        }
        oq3.n("Registered key is empty or blank");
        return null;
    }

    @Override // defpackage.e9a
    public final boolean b(Object obj) {
        return ((Boolean) this.a.invoke(obj)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    @Override // defpackage.e9a
    public final Map c() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        q68 q68Var = this.b;
        if (q68Var == null && this.c == null) {
            return cn4.a;
        }
        int i3 = 0;
        int i4 = q68Var != null ? q68Var.e : 0;
        q68 q68Var2 = this.c;
        HashMap map = new HashMap(i4 + (q68Var2 != null ? q68Var2.e : 0));
        char c2 = 7;
        long j4 = -9187201950435737472L;
        int i5 = 8;
        if (q68Var != null) {
            Object[] objArr = q68Var.b;
            Object[] objArr2 = q68Var.c;
            long[] jArr3 = q68Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                j2 = 128;
                while (true) {
                    long j5 = jArr3[i6];
                    j3 = 255;
                    if ((((~j5) << c2) & j5 & j4) != j4) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j5 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                map.put((String) objArr[i9], (List) objArr2[i9]);
                            }
                            j5 >>= 8;
                            i8++;
                            c2 = c2;
                            j4 = j4;
                        }
                        c = c2;
                        j = j4;
                        if (i7 != 8) {
                            break;
                        }
                    } else {
                        c = c2;
                        j = j4;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c2 = c;
                    j4 = j;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 128;
                j3 = 255;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 128;
            j3 = 255;
        }
        q68 q68Var3 = this.c;
        if (q68Var3 != null) {
            Object[] objArr3 = q68Var3.b;
            Object[] objArr4 = q68Var3.c;
            long[] jArr4 = q68Var3.a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i10 = 0;
                while (true) {
                    long j6 = jArr4[i10];
                    if ((((~j6) << c) & j6 & j) != j) {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = i3;
                        while (i12 < i11) {
                            if ((j6 & j3) < j2) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr3[i13];
                                List list = (List) objArr4[i13];
                                String str = (String) obj;
                                i2 = i5;
                                if (list.size() == 1) {
                                    Object objInvoke = ((ma5) list.get(i3)).invoke();
                                    if (objInvoke != null) {
                                        if (!b(objInvoke)) {
                                            lb8.h(qr7.e(objInvoke));
                                            return null;
                                        }
                                        map.put(str, kv2.a(objInvoke));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i3 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objInvoke2 = ((ma5) list.get(i3)).invoke();
                                        if (objInvoke2 != null && !b(objInvoke2)) {
                                            lb8.h(qr7.e(objInvoke2));
                                            return null;
                                        }
                                        arrayList.add(objInvoke2);
                                        i3++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i2 = i5;
                            }
                            j6 >>= i2;
                            i12++;
                            i5 = i2;
                            jArr4 = jArr2;
                            i3 = 0;
                        }
                        jArr = jArr4;
                        i = i5;
                        if (i11 != i) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i = i5;
                    }
                    if (i10 == length2) {
                        break;
                    }
                    i10++;
                    i5 = i;
                    jArr4 = jArr;
                    i3 = 0;
                }
            }
        }
        return map;
    }

    @Override // defpackage.e9a
    public final Object d(String str) {
        q68 q68Var = this.b;
        List list = q68Var != null ? (List) q68Var.k(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && q68Var != null) {
            List listSubList = list.subList(1, list.size());
            int iF = q68Var.f(str);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = q68Var.c;
            Object obj = objArr[iF];
            q68Var.b[iF] = str;
            objArr[iF] = listSubList;
        }
        return list.get(0);
    }
}

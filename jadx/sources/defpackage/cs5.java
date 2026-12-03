package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.view.textclassifier.TextClassification;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cs5 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cs5(cj5 cj5Var, y30 y30Var) {
        this.a = 3;
        this.b = y30Var;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x027a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x027c A[LOOP:6: B:101:0x0246->B:114:0x027c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x049c  */
    /* JADX WARN: Code duplicated, block: B:177:0x04b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:20:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:283:0x070b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x070d A[Catch: all -> 0x0744, LOOP:12: B:274:0x06e1->B:284:0x070d, LOOP_END, TryCatch #0 {all -> 0x0744, blocks: (B:271:0x06cb, B:274:0x06e1, B:276:0x06ed, B:278:0x06f7, B:280:0x06fd, B:281:0x0705, B:284:0x070d, B:285:0x0710, B:288:0x071b, B:290:0x0727, B:292:0x0731, B:294:0x0737, B:297:0x0746, B:300:0x074e, B:301:0x0751), top: B:372:0x06cb }] */
    /* JADX WARN: Code duplicated, block: B:299:0x074c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x074e A[Catch: all -> 0x0744, LOOP:14: B:288:0x071b->B:300:0x074e, LOOP_END, TryCatch #0 {all -> 0x0744, blocks: (B:271:0x06cb, B:274:0x06e1, B:276:0x06ed, B:278:0x06f7, B:280:0x06fd, B:281:0x0705, B:284:0x070d, B:285:0x0710, B:288:0x071b, B:290:0x0727, B:292:0x0731, B:294:0x0737, B:297:0x0746, B:300:0x074e, B:301:0x0751), top: B:372:0x06cb }] */
    /* JADX WARN: Code duplicated, block: B:332:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:377:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:383:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:421:0x0710 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:0x0751 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x013e A[LOOP:0: B:31:0x010e->B:42:0x013e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0178 A[LOOP:2: B:48:0x0149->B:59:0x0178, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:180:0x04b8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        char c;
        char c2;
        lz2 lz2Var;
        long j;
        long jI;
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        Object objE0;
        Object next;
        String str;
        lr8 lr8Var;
        String str2;
        Object next2;
        String str3;
        String str4;
        char c3 = 7;
        nuaVar = null;
        nuaVar = null;
        nuaVar = null;
        nua nuaVar = null;
        dm6 dm6Var = null;
        ii1 ii1VarY = null;
        int i = 0;
        z = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((Integer) obj2).getClass();
                ds5.a((a06) this.b, (Composer) obj, bc3.h(7));
                return iic.a;
            case 1:
                ((Integer) obj2).getClass();
                ((d86) this.b).a((Composer) obj, bc3.h(1));
                return iic.a;
            case 2:
                uc6 uc6Var = (uc6) this.b;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object obj3 = uc6Var.b;
                    d98 d98Var = obj3 instanceof d98 ? (d98) obj3 : null;
                    if (d98Var == null) {
                        qc5Var.e0(-977601131);
                    } else {
                        qc5Var.e0(384106476);
                        d98Var.a(qc5Var, 0);
                    }
                    qc5Var.q(false);
                } else {
                    qc5Var.Y();
                }
                return iic.a;
            case 3:
                y30 y30Var = (y30) this.b;
                p24 p24Var = (p24) obj;
                bd3 bd3Var = (bd3) obj2;
                if (bd3.h(bd3Var.a) == Integer.MAX_VALUE) {
                    r86.a("LazyVerticalGrid's width should be bound by parent.");
                }
                int iH = bd3.h(bd3Var.a);
                int iZ0 = iH - p24Var.z0(y30Var.d());
                int i2 = iZ0 / 2;
                int i3 = iZ0 % 2;
                ArrayList arrayList = new ArrayList(2);
                int i4 = 0;
                while (i4 < 2) {
                    arrayList.add(Integer.valueOf((i4 < i3 ? 1 : 0) + i2));
                    i4++;
                }
                int[] iArrU0 = jv2.u0(arrayList);
                int[] iArr = new int[iArrU0.length];
                y30Var.i(p24Var, iH, iArrU0, vv6.a, iArr);
                return new gi4(iArrU0, iArr);
            case 4:
                ((j2c) this.b).d(((nh8) obj2).a);
                return iic.a;
            case 5:
                ((Integer) obj2).getClass();
                ((lz7) this.b).a((Composer) obj, bc3.h(1));
                return iic.a;
            case 6:
                y4b y4bVar = y4b.c;
                y4b y4bVar2 = y4b.b;
                w4b w4bVar = (w4b) this.b;
                xa6 xa6Var = (xa6) obj;
                float fG = bd3.g(((bd3) obj2).a);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                y4b y4bVar3 = y4b.a;
                linkedHashMap.put(y4bVar3, Float.valueOf(fG));
                float f = fG / 2.0f;
                if (((int) (xa6Var.a & 4294967295L)) > f && !w4bVar.a) {
                    linkedHashMap.put(y4bVar, Float.valueOf(f));
                }
                int i5 = (int) (xa6Var.a & 4294967295L);
                if (i5 != 0) {
                    linkedHashMap.put(y4bVar2, Float.valueOf(Math.max(0.0f, fG - i5)));
                }
                zo7 zo7Var = new zo7(linkedHashMap);
                int iOrdinal = ((y4b) ((c34) w4bVar.d.j).getValue()).ordinal();
                if (iOrdinal == 0) {
                    y4bVar2 = y4bVar3;
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        x21.d();
                        return null;
                    }
                    if (!linkedHashMap.containsKey(y4bVar)) {
                        y4bVar = linkedHashMap.containsKey(y4bVar2) ? y4bVar2 : y4bVar3;
                    }
                    y4bVar2 = y4bVar;
                } else if (!linkedHashMap.containsKey(y4bVar2)) {
                    y4bVar2 = y4bVar3;
                }
                return new lr8(zo7Var, y4bVar2);
            case 7:
                v48 v48Var = (v48) this.b;
                Set set = (Set) obj;
                synchronized (v48Var.a) {
                    try {
                        q68 q68Var = v48Var.b;
                        e86 e86Var = new e86(23, set, v48Var);
                        gfc.d(1, e86Var);
                        Object[] objArr = q68Var.b;
                        long[] jArr = q68Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j2 = jArr[i6];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        if ((j2 & 255) < 128) {
                                            e86Var.invoke(objArr[(i6 << 3) + i8]);
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i7 == 8) {
                                        if (i6 != length) {
                                            i6++;
                                        }
                                    }
                                } else if (i6 != length) {
                                    i6++;
                                }
                            }
                        }
                        r68 r68Var = v48Var.d;
                        Object[] objArr2 = r68Var.b;
                        long[] jArr2 = r68Var.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i9 = 0;
                            while (true) {
                                long j3 = jArr2[i9];
                                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                    for (int i11 = 0; i11 < i10; i11++) {
                                        if ((j3 & 255) < 128) {
                                            ((nua) objArr2[(i9 << 3) + i11]).m(iic.a);
                                        }
                                        j3 >>= 8;
                                    }
                                    if (i10 == 8) {
                                        if (i9 != length2) {
                                            i9++;
                                        }
                                    }
                                } else if (i9 != length2) {
                                    i9++;
                                }
                            }
                        }
                        v48Var.d.b();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return iic.a;
            case 8:
                return Integer.valueOf(((Collator) this.b).compare(((hy8) obj).b, ((hy8) obj2).b));
            case 9:
                ((Integer) obj2).getClass();
                gdf.b((Modifier) this.b, (Composer) obj, bc3.h(7));
                return iic.a;
            case 10:
                int i12 = 1;
                ym9 ym9Var = (ym9) this.b;
                Set set2 = (Set) obj;
                synchronized (ym9Var.c) {
                    try {
                        if (((vm9) ym9Var.u.getValue()).compareTo(vm9.e) >= 0) {
                            r68 r68Var2 = ym9Var.h;
                            if (set2 instanceof uaa) {
                                r68 r68Var3 = ((uaa) set2).a;
                                Object[] objArr3 = r68Var3.b;
                                long[] jArr3 = r68Var3.a;
                                int length3 = jArr3.length - 2;
                                if (length3 >= 0) {
                                    int i13 = 0;
                                    while (true) {
                                        long j4 = jArr3[i13];
                                        if ((((~j4) << c3) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                            int i15 = 0;
                                            while (i15 < i14) {
                                                if ((j4 & 255) < 128) {
                                                    Object obj4 = objArr3[(i13 << 3) + i15];
                                                    if (obj4 instanceof plb) {
                                                        c2 = c3;
                                                        if (!((plb) obj4).g(i12)) {
                                                        }
                                                    } else {
                                                        c2 = c3;
                                                    }
                                                    r68Var2.a(obj4);
                                                } else {
                                                    c2 = c3;
                                                }
                                                j4 >>= 8;
                                                i15++;
                                                c3 = c2;
                                                i12 = 1;
                                            }
                                            c = c3;
                                            if (i14 == 8) {
                                            }
                                        } else {
                                            c = c3;
                                        }
                                        if (i13 != length3) {
                                            i13++;
                                            c3 = c;
                                            i12 = 1;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj5 : set2) {
                                    if (!(obj5 instanceof plb) || ((plb) obj5).g(1)) {
                                        r68Var2.a(obj5);
                                    }
                                }
                            }
                            ii1VarY = ym9Var.y();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (ii1VarY != null) {
                    ((ji1) ii1VarY).resumeWith(iic.a);
                }
                return iic.a;
            case 11:
                mz9 mz9Var = (mz9) this.b;
                a9 a9Var = (a9) obj;
                String str5 = (String) obj2;
                a9Var.getClass();
                str5.getClass();
                ek8 ek8VarG = mz9Var.g();
                if (ek8VarG != null) {
                    LinkedHashMap linkedHashMap2 = ek8VarG.g;
                    z8 z8Var = a9Var.a;
                    linkedHashMap2.put(z8Var, new qj8(a9Var.b, str5));
                    nk8 nk8VarY = ek8.y(z8Var);
                    if (nk8VarY != null && ek8VarG.e != null && ek8VarG.b != nk8.SUSPENDED && nk8VarY.ordinal() < ek8VarG.b.ordinal()) {
                        ek8VarG.d = nk8VarY;
                        ek8VarG.b(nk8VarY);
                        mz2 mz2Var = (mz2) ek8VarG.a.v.invoke(nk8VarY);
                        if (mz2Var != null && (lz2Var = mz2Var.b) != null) {
                            LinkedHashMap linkedHashMap3 = ek8VarG.i;
                            String str6 = lz2Var.a;
                            Integer num = (Integer) linkedHashMap3.get(str6);
                            linkedHashMap3.put(str6, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                        }
                    }
                    ek8VarG.p();
                }
                return iic.a;
            case 12:
                i00 i00Var = (i00) this.b;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    c5c.d(i00Var.a, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var2, 0, 0, 262142);
                } else {
                    qc5Var2.Y();
                }
                return iic.a;
            case 13:
                h8a h8aVar = (h8a) this.b;
                int iIntValue3 = ((Integer) obj).intValue();
                jh3 jh3Var = (jh3) obj2;
                kh3 key = jh3Var.getKey();
                jh3 jh3Var2 = h8aVar.b.get(key);
                if (key == pt2.f) {
                    dm6 dm6Var2 = (dm6) jh3Var2;
                    dm6 parent = (dm6) jh3Var;
                    while (parent != null) {
                        if (parent != dm6Var2 && (parent instanceof fba)) {
                            xq2 xq2Var = (xq2) b50.a.getObjectVolatile((fba) parent, qm6.a);
                            parent = xq2Var != null ? xq2Var.getParent() : null;
                        } else {
                            dm6Var = parent;
                            if (dm6Var == dm6Var2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + dm6Var + ", expected child of " + dm6Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (dm6Var2 != null) {
                                iIntValue3++;
                            }
                        }
                    }
                    if (dm6Var == dm6Var2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + dm6Var + ", expected child of " + dm6Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (dm6Var2 != null) {
                        iIntValue3++;
                    }
                } else if (jh3Var != jh3Var2) {
                    iIntValue3 = Integer.MIN_VALUE;
                } else {
                    iIntValue3++;
                }
                return Integer.valueOf(iIntValue3);
            case 14:
                zf6 zf6Var = (zf6) this.b;
                int iIntValue4 = ((Integer) obj).intValue();
                int iIntValue5 = ((Integer) obj2).intValue();
                zf6Var.q = iIntValue4;
                zf6Var.r = iIntValue5;
                return iic.a;
            case 15:
                sja sjaVar = (sja) this.b;
                wye.e(sjaVar.O0(), null, null, new rja(sjaVar, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null), 3);
                return Boolean.TRUE;
            case 16:
                no9 no9Var = (no9) this.b;
                ((b59) obj).a();
                no9Var.a = ((nh8) obj2).a;
                return iic.a;
            case 17:
                ita itaVar = (ita) this.b;
                o1c o1cVar = (o1c) obj;
                Context context = (Context) obj2;
                lr8 lr8VarD = itaVar.d();
                q19.a(o1cVar, context, false, lr8VarD != null ? (su) lr8VarD.a : null, lr8VarD != null ? (p5c) lr8VarD.b : null, itaVar.w, new lta(i, itaVar, context));
                return iic.a;
            case 18:
                uv6 uv6Var = (uv6) this.b;
                uv6 uv6VarC = ((x48) obj).c();
                uv6 uv6VarC2 = ((x48) obj2).c();
                long jI2 = 0;
                if (uv6VarC != null) {
                    jI = uv6Var.I(uv6VarC, 0L);
                    j = 4294967295L;
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jI & 4294967295L)) + ((int) (uv6VarC.m() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jI >> 32)) + ((int) (uv6VarC.m() >> 32)))) << 32);
                } else {
                    j = 4294967295L;
                    jI = 0;
                    jFloatToRawIntBits = 0;
                }
                if (uv6VarC2 != null) {
                    jI2 = uv6Var.I(uv6VarC2, 0L);
                    jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jI2 & j)) + ((int) (uv6VarC2.m() & j)))) & j) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jI2 >> 32)) + ((int) (uv6VarC2.m() >> 32)))) << 32);
                } else {
                    jFloatToRawIntBits2 = 0;
                }
                int i16 = (int) (jFloatToRawIntBits & j);
                int i17 = (int) (jI & j);
                float fIntBitsToFloat = Float.intBitsToFloat(i16) - Float.intBitsToFloat(i17);
                int i18 = (int) (jFloatToRawIntBits >> 32);
                int i19 = (int) (jI >> 32);
                float fIntBitsToFloat2 = Float.intBitsToFloat(i18) - Float.intBitsToFloat(i19);
                int i20 = (int) (jFloatToRawIntBits2 & j);
                int i21 = (int) (jI2 & j);
                float fIntBitsToFloat3 = Float.intBitsToFloat(i20) - Float.intBitsToFloat(i21);
                int i22 = (int) (jFloatToRawIntBits2 >> 32);
                int i23 = (int) (jI2 >> 32);
                float fIntBitsToFloat4 = Float.intBitsToFloat(i22) - Float.intBitsToFloat(i23);
                float fMax = Math.max(0.0f, Math.min(Float.intBitsToFloat(i16), Float.intBitsToFloat(i20)) - Math.max(Float.intBitsToFloat(i17), Float.intBitsToFloat(i21)));
                float fMax2 = Math.max(0.0f, Math.min(Float.intBitsToFloat(i18), Float.intBitsToFloat(i22)) - Math.max(Float.intBitsToFloat(i19), Float.intBitsToFloat(i23)));
                boolean z2 = fMax >= fIntBitsToFloat * 0.5f || fMax >= fIntBitsToFloat3 * 0.5f;
                if (fMax2 < fIntBitsToFloat2 * 0.5f && fMax2 < fIntBitsToFloat4 * 0.5f) {
                    z = true;
                }
                return Integer.valueOf((z2 && z) ? Float.valueOf(Float.intBitsToFloat(i19)).compareTo(Float.valueOf(Float.intBitsToFloat(i23))) : Float.valueOf(Float.intBitsToFloat(i17)).compareTo(Float.valueOf(Float.intBitsToFloat(i21))));
            case 19:
                ((Integer) obj2).getClass();
                ((t1b) this.b).a((Composer) obj, bc3.h(1));
                return iic.a;
            case 20:
                p7b p7bVar = (p7b) this.b;
                Set set3 = (Set) obj;
                synchronized (p7bVar.a) {
                    try {
                        r68 r68Var4 = p7bVar.d;
                        if (r68Var4 != null) {
                            Object[] objArr4 = r68Var4.b;
                            long[] jArr4 = r68Var4.a;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                int i24 = 0;
                                while (true) {
                                    long j5 = jArr4[i24];
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i25 = 8 - ((~(i24 - length4)) >>> 31);
                                        int i26 = 0;
                                        while (true) {
                                            if (i26 < i25) {
                                                if ((j5 & 255) >= 128 || !set3.contains(objArr4[(i24 << 3) + i26])) {
                                                    j5 >>= 8;
                                                    i26++;
                                                } else {
                                                    nuaVar = p7bVar.f;
                                                }
                                            } else if (i25 == 8) {
                                                if (i24 != length4) {
                                                    i24++;
                                                }
                                            }
                                        }
                                    } else if (i24 != length4) {
                                        i24++;
                                    }
                                }
                            }
                        } else if (jv2.I(set3, p7bVar.b)) {
                            nuaVar = p7bVar.f;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (nuaVar != null) {
                    nuaVar.m(iic.a);
                }
                return iic.a;
            case 21:
                bcb bcbVar = (bcb) this.b;
                Set set4 = (Set) obj;
                AtomicReference atomicReference = bcbVar.b;
                while (true) {
                    Object obj6 = atomicReference.get();
                    if (obj6 == null) {
                        objE0 = set4;
                    } else if (obj6 instanceof Set) {
                        objE0 = kv2.n(obj6, set4);
                    } else {
                        if (!(obj6 instanceof List)) {
                            a53.b("Unexpected notification");
                            rr3.d();
                            return null;
                        }
                        objE0 = jv2.e0((Collection) obj6, kv2.m(set4));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj6, objE0)) {
                            if (bcbVar.c()) {
                                bcbVar.a.invoke(new eda(bcbVar, 11));
                            }
                            return iic.a;
                        }
                    } while (atomicReference.get() == obj6);
                }
                break;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                char[] cArr = (char[]) this.b;
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                charSequence.getClass();
                int iJ = sob.J(charSequence, cArr, iIntValue6, false);
                if (iJ < 0) {
                    return null;
                }
                return new lr8(Integer.valueOf(iJ), 1);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                List list = (List) this.b;
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                charSequence2.getClass();
                if (list.size() == 1) {
                    String str7 = (String) jv2.j0(list);
                    int I = sob.I(charSequence2, str7, iIntValue7, false, 4);
                    if (I < 0) {
                        lr8Var = null;
                    } else {
                        lr8Var = new lr8(Integer.valueOf(I), str7);
                    }
                } else {
                    if (iIntValue7 < 0) {
                        iIntValue7 = 0;
                    }
                    sa6 sa6Var = new sa6(iIntValue7, charSequence2.length(), 1);
                    int i27 = sa6Var.c;
                    int i28 = sa6Var.b;
                    if (charSequence2 instanceof String) {
                        if ((i27 <= 0 || iIntValue7 > i28) && (i27 >= 0 || i28 > iIntValue7)) {
                            lr8Var = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        lr8Var = new lr8(Integer.valueOf(iIntValue7), str3);
                                    } else if (iIntValue7 != i28) {
                                        iIntValue7 += i27;
                                    } else {
                                        lr8Var = null;
                                    }
                                } while (!str4.regionMatches(0, (String) charSequence2, iIntValue7, str4.length()));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    lr8Var = new lr8(Integer.valueOf(iIntValue7), str3);
                                } else if (iIntValue7 != i28) {
                                    iIntValue7 += i27;
                                } else {
                                    lr8Var = null;
                                }
                            }
                        }
                    } else if ((i27 <= 0 || iIntValue7 > i28) && (i27 >= 0 || i28 > iIntValue7)) {
                        lr8Var = null;
                    } else {
                        int i29 = iIntValue7;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    lr8Var = new lr8(Integer.valueOf(i29), str);
                                } else if (i29 != i28) {
                                    i29 += i27;
                                } else {
                                    lr8Var = null;
                                }
                            } while (!sob.R(str2, 0, charSequence2, i29, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                lr8Var = new lr8(Integer.valueOf(i29), str);
                            } else if (i29 != i28) {
                                i29 += i27;
                            } else {
                                lr8Var = null;
                            }
                        }
                    }
                }
                if (lr8Var != null) {
                    return new lr8(lr8Var.a, Integer.valueOf(((String) lr8Var.b).length()));
                }
                return null;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return (f05) this.b;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                TextClassification textClassification = (TextClassification) this.b;
                ((Integer) obj2).getClass();
                qc5 qc5Var3 = (qc5) ((Composer) obj);
                qc5Var3.e0(950061013);
                String strValueOf = String.valueOf(textClassification.getLabel());
                qc5Var3.q(false);
                return strValueOf;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                RemoteAction remoteAction = (RemoteAction) this.b;
                ((Integer) obj2).intValue();
                qc5 qc5Var4 = (qc5) ((Composer) obj);
                qc5Var4.e0(-1376593684);
                String string = remoteAction.getTitle().toString();
                qc5Var4.q(false);
                return string;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                ((j5c) this.b).a((Composer) obj, bc3.h(1));
                return iic.a;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new pa6(((long) ((ds0) this.b).a(0, (int) (((xa6) obj).a >> 32), (vv6) obj2)) << 32);
            default:
                return new pa6(((long) ((es0) this.b).a(0, (int) (((xa6) obj).a & 4294967295L))) & 4294967295L);
        }
    }

    public /* synthetic */ cs5(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public /* synthetic */ cs5(Object obj, int i, int i2) {
        this.a = i2;
        this.b = obj;
    }
}

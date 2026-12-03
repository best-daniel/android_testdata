package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import defpackage.bq9;
import defpackage.e66;
import defpackage.ead;
import defpackage.fad;
import defpackage.gad;
import defpackage.had;
import defpackage.hh3;
import defpackage.i66;
import defpackage.jm4;
import defpackage.jn;
import defpackage.oic;
import defpackage.qq6;
import defpackage.r4;
import defpackage.x7b;
import defpackage.y9d;
import defpackage.zp9;
import io.jsonwebtoken.JwtParser;
import java.io.Closeable;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements Closeable {
    public final UUID a;
    public final String b;
    public final String c;

    public c(String str, UUID uuid, String str2, had hadVar) {
        this.c = str;
        this.a = uuid;
        this.b = str2;
        hadVar.getClass();
        Thread.currentThread();
    }

    public abstract ead a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        had hadVarC = y9d.c();
        c cVar = hadVarC.b;
        String str = this.c;
        if (cVar == null) {
            throw new zzzy(hh3.k(new StringBuilder(str.length() + 101), "Tried to end [", str, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."));
        }
        if (this == cVar) {
            y9d.b(hadVarC, null);
            return;
        }
        String str2 = cVar.c;
        StringBuilder sb = new StringBuilder(str.length() + 79 + str2.length() + 1);
        qq6.o(sb, "Tried to end span ", str, ", but that span is not the current span. The current span is ", str2);
        sb.append(JwtParser.SEPARATOR_CHAR);
        throw new zzzz(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fe  */
    public final String toString() {
        int i;
        int i2;
        r4 r4Var;
        gad gadVar;
        fad fadVar;
        gad gadVar2;
        AtomicReference atomicReference = y9d.a;
        int i3 = 0;
        int length = 0;
        for (c cVar = this; cVar != null; cVar = null) {
            length += cVar.c.length();
            i3++;
        }
        if (i3 > 250) {
            int i4 = i3 - 1;
            String[] strArr = new String[i3];
            c cVar2 = this;
            while (i4 >= 0) {
                strArr[i4] = cVar2.c;
                i4--;
                cVar2 = null;
            }
            jn jnVarA = e66.a();
            int i5 = 1;
            oic oicVarL = (i3 != 0 ? i3 != 1 ? i66.o(i3, (Object[]) strArr.clone()) : new x7b(strArr[0]) : bq9.Z).iterator();
            int i6 = 0;
            while (oicVarL.hasNext()) {
                jnVarA.B(oicVarL.next(), Integer.valueOf(i6));
                i6++;
            }
            zp9 zp9VarG = jnVarA.g(true);
            int i7 = zp9VarG.f;
            int i8 = i3 >> 2;
            if (i7 > i8) {
                r4Var = null;
            } else {
                int i9 = i3 + 1;
                int[] iArr = new int[i9];
                for (int i10 = 0; i10 < i3; i10++) {
                    iArr[i10] = ((Integer) zp9VarG.get(strArr[i10])).intValue();
                }
                iArr[i3] = i7;
                jm4 jm4Var = new jm4(iArr);
                int i11 = 0;
                while (true) {
                    int i12 = -1;
                    if (i11 >= i9) {
                        break;
                    }
                    jm4Var.d += i5;
                    int i13 = iArr[i11];
                    while (true) {
                        gad gadVar3 = null;
                        while (true) {
                            if (jm4Var.d <= 0) {
                                break;
                            }
                            int i14 = jm4Var.c;
                            gadVar2 = (gad) jm4Var.g;
                            if (i14 == 0) {
                                break;
                            }
                            int i15 = ((gad) gadVar2.d.get(Integer.valueOf(iArr[jm4Var.b]))).a;
                            int i16 = jm4Var.c;
                            if (iArr[i15 + i16] == i13) {
                                if (gadVar3 != null) {
                                    gadVar3.c = (gad) jm4Var.g;
                                }
                                jm4Var.c = i16 + 1;
                                jm4Var.d();
                                break;
                            }
                            gad gadVar4 = (gad) ((gad) jm4Var.g).d.get(Integer.valueOf(iArr[jm4Var.b]));
                            int i17 = i5;
                            int i18 = gadVar4.a;
                            gad gadVar5 = new gad(i18, jm4Var.c + i18 + i12);
                            ((gad) jm4Var.g).d.put(Integer.valueOf(iArr[jm4Var.b]), gadVar5);
                            int i19 = gadVar5.b + 1;
                            Integer numValueOf = Integer.valueOf(iArr[i19]);
                            int i20 = i12;
                            HashMap map = gadVar5.d;
                            map.put(numValueOf, gadVar4);
                            gadVar4.a = i19;
                            if (gadVar3 != null) {
                                gadVar3.c = gadVar5;
                            }
                            map.put(Integer.valueOf(i13), new gad(i11, 1073741824));
                            jm4Var.d--;
                            jm4Var.e();
                            gadVar3 = gadVar5;
                            i5 = i17;
                            i12 = i20;
                        }
                        HashMap map2 = gadVar2.d;
                        Integer numValueOf2 = Integer.valueOf(i13);
                        if (map2.containsKey(numValueOf2)) {
                            if (gadVar3 != null) {
                                gadVar3.c = (gad) jm4Var.g;
                            }
                            jm4Var.b = i11;
                            jm4Var.c += i5;
                            jm4Var.d();
                            break;
                        }
                        ((gad) jm4Var.g).d.put(numValueOf2, new gad(i11, 1073741824));
                        if (gadVar3 != null) {
                            gadVar3.c = (gad) jm4Var.g;
                        }
                        jm4Var.d += i12;
                        jm4Var.e();
                    }
                    i11++;
                    i5 = i5;
                }
                int i21 = i5;
                ArrayDeque arrayDeque = new ArrayDeque();
                gad gadVar6 = (gad) jm4Var.f;
                fad fadVar2 = new fad(gadVar6, 0, -1, -1);
                arrayDeque.push(fadVar2);
                while (!arrayDeque.isEmpty()) {
                    fad fadVar3 = (fad) arrayDeque.pop();
                    for (gad gadVar7 : fadVar3.d.d.values()) {
                        int i22 = fadVar3.b;
                        int i23 = fadVar3.c;
                        int i24 = gadVar7.a;
                        int i25 = gadVar7.b;
                        if (jm4Var.g(i22, i23, i24, i25)) {
                            gadVar = gadVar6;
                        } else {
                            if (gadVar7.d.isEmpty()) {
                                int i26 = gadVar7.a;
                                gadVar = gadVar6;
                                if (jm4Var.g(i22, i23, i26, (i26 + i23) - i22)) {
                                }
                                if (fadVar2.a < fadVar.a) {
                                    fadVar2 = fadVar;
                                }
                                arrayDeque.push(fadVar);
                                gadVar6 = gadVar;
                                i21 = 1;
                            } else {
                                gadVar = gadVar6;
                            }
                            fadVar = new fad(gadVar7, i21, gadVar7.a, i25);
                            if (fadVar2.a < fadVar.a) {
                                fadVar2 = fadVar;
                            }
                            arrayDeque.push(fadVar);
                            gadVar6 = gadVar;
                            i21 = 1;
                        }
                        fadVar = new fad(gadVar7, fadVar3.a + i21, i22, i23);
                        if (fadVar2.a < fadVar.a) {
                            fadVar2 = fadVar;
                        }
                        arrayDeque.push(fadVar);
                        gadVar6 = gadVar;
                        i21 = 1;
                    }
                    i21 = 1;
                }
                int iMin = Math.min(iArr.length, fadVar2.c + 1);
                int i27 = 0;
                loop9: while (true) {
                    i = fadVar2.b;
                    i2 = iMin - i;
                    gadVar6 = (gad) gadVar6.d.get(Integer.valueOf(iArr[(i27 % i2) + i]));
                    if (gadVar6 == null) {
                        break;
                    }
                    for (int i28 = gadVar6.a; i28 < gadVar6.b + 1 && i28 < iArr.length; i28++) {
                        if (iArr[(i27 % i2) + i] != iArr[i28]) {
                            break loop9;
                        }
                        i27++;
                    }
                }
                int i29 = i27 / i2;
                r4Var = new r4(i, iMin, i29);
                if (i2 * i29 < i8) {
                    r4Var = null;
                }
            }
            String strConcat = "";
            if (r4Var != null) {
                int i30 = r4Var.a;
                String strConcat2 = i30 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i30))).concat(" -> ") : "";
                int i31 = r4Var.b;
                int i32 = r4Var.c;
                int i33 = ((i31 - i30) * i32) + i30;
                strConcat = i33 < i3 ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i33, i3)))) : "";
                String strJoin = TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i30, i31));
                Locale locale = Locale.US;
                strConcat = strConcat2 + "{" + strJoin + "}x" + i32 + strConcat;
            }
            if (!strConcat.isEmpty()) {
                return strConcat;
            }
        }
        char[] cArr = new char[length];
        for (c cVar3 = this; cVar3 != null; cVar3 = null) {
            String str = cVar3.c;
            length -= str.length();
            str.getChars(0, str.length(), cArr, length);
        }
        return new String(cArr);
    }
}

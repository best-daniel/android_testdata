package defpackage;

import android.graphics.drawable.AnimatedImageDrawable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e21 implements Function3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e21(n78 n78Var, m78 m78Var) {
        this.a = 16;
        this.b = n78Var;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x052a  */
    /* JADX WARN: Code duplicated, block: B:266:0x0740 A[Catch: all -> 0x072f, TryCatch #2 {all -> 0x072f, blocks: (B:247:0x070b, B:249:0x0711, B:252:0x071b, B:255:0x0723, B:257:0x0729, B:258:0x072c, B:266:0x0740, B:268:0x0746, B:270:0x074c, B:273:0x0754, B:279:0x0772, B:300:0x07c6, B:274:0x075d, B:276:0x0761, B:278:0x0770, B:280:0x077a, B:282:0x077e, B:284:0x0782, B:289:0x078d, B:291:0x0797, B:293:0x079d, B:295:0x07a9, B:297:0x07b8, B:299:0x07c3, B:294:0x07a7, B:262:0x0734, B:301:0x07cb, B:302:0x07d0), top: B:357:0x070b }] */
    /* JADX WARN: Code duplicated, block: B:271:0x0751  */
    /* JADX WARN: Code duplicated, block: B:273:0x0754 A[Catch: all -> 0x072f, TryCatch #2 {all -> 0x072f, blocks: (B:247:0x070b, B:249:0x0711, B:252:0x071b, B:255:0x0723, B:257:0x0729, B:258:0x072c, B:266:0x0740, B:268:0x0746, B:270:0x074c, B:273:0x0754, B:279:0x0772, B:300:0x07c6, B:274:0x075d, B:276:0x0761, B:278:0x0770, B:280:0x077a, B:282:0x077e, B:284:0x0782, B:289:0x078d, B:291:0x0797, B:293:0x079d, B:295:0x07a9, B:297:0x07b8, B:299:0x07c3, B:294:0x07a7, B:262:0x0734, B:301:0x07cb, B:302:0x07d0), top: B:357:0x070b }] */
    /* JADX WARN: Code duplicated, block: B:274:0x075d A[Catch: all -> 0x072f, TryCatch #2 {all -> 0x072f, blocks: (B:247:0x070b, B:249:0x0711, B:252:0x071b, B:255:0x0723, B:257:0x0729, B:258:0x072c, B:266:0x0740, B:268:0x0746, B:270:0x074c, B:273:0x0754, B:279:0x0772, B:300:0x07c6, B:274:0x075d, B:276:0x0761, B:278:0x0770, B:280:0x077a, B:282:0x077e, B:284:0x0782, B:289:0x078d, B:291:0x0797, B:293:0x079d, B:295:0x07a9, B:297:0x07b8, B:299:0x07c3, B:294:0x07a7, B:262:0x0734, B:301:0x07cb, B:302:0x07d0), top: B:357:0x070b }] */
    /* JADX WARN: Code duplicated, block: B:276:0x0761 A[Catch: all -> 0x072f, TryCatch #2 {all -> 0x072f, blocks: (B:247:0x070b, B:249:0x0711, B:252:0x071b, B:255:0x0723, B:257:0x0729, B:258:0x072c, B:266:0x0740, B:268:0x0746, B:270:0x074c, B:273:0x0754, B:279:0x0772, B:300:0x07c6, B:274:0x075d, B:276:0x0761, B:278:0x0770, B:280:0x077a, B:282:0x077e, B:284:0x0782, B:289:0x078d, B:291:0x0797, B:293:0x079d, B:295:0x07a9, B:297:0x07b8, B:299:0x07c3, B:294:0x07a7, B:262:0x0734, B:301:0x07cb, B:302:0x07d0), top: B:357:0x070b }] */
    /* JADX WARN: Code duplicated, block: B:277:0x076f  */
    /* JADX WARN: Code duplicated, block: B:280:0x077a A[Catch: all -> 0x072f, TryCatch #2 {all -> 0x072f, blocks: (B:247:0x070b, B:249:0x0711, B:252:0x071b, B:255:0x0723, B:257:0x0729, B:258:0x072c, B:266:0x0740, B:268:0x0746, B:270:0x074c, B:273:0x0754, B:279:0x0772, B:300:0x07c6, B:274:0x075d, B:276:0x0761, B:278:0x0770, B:280:0x077a, B:282:0x077e, B:284:0x0782, B:289:0x078d, B:291:0x0797, B:293:0x079d, B:295:0x07a9, B:297:0x07b8, B:299:0x07c3, B:294:0x07a7, B:262:0x0734, B:301:0x07cb, B:302:0x07d0), top: B:357:0x070b }] */
    /* JADX WARN: Code duplicated, block: B:282:0x077e A[Catch: all -> 0x072f, TryCatch #2 {all -> 0x072f, blocks: (B:247:0x070b, B:249:0x0711, B:252:0x071b, B:255:0x0723, B:257:0x0729, B:258:0x072c, B:266:0x0740, B:268:0x0746, B:270:0x074c, B:273:0x0754, B:279:0x0772, B:300:0x07c6, B:274:0x075d, B:276:0x0761, B:278:0x0770, B:280:0x077a, B:282:0x077e, B:284:0x0782, B:289:0x078d, B:291:0x0797, B:293:0x079d, B:295:0x07a9, B:297:0x07b8, B:299:0x07c3, B:294:0x07a7, B:262:0x0734, B:301:0x07cb, B:302:0x07d0), top: B:357:0x070b }] */
    /* JADX WARN: Code duplicated, block: B:287:0x078a  */
    /* JADX WARN: Code duplicated, block: B:289:0x078d A[Catch: all -> 0x072f, TryCatch #2 {all -> 0x072f, blocks: (B:247:0x070b, B:249:0x0711, B:252:0x071b, B:255:0x0723, B:257:0x0729, B:258:0x072c, B:266:0x0740, B:268:0x0746, B:270:0x074c, B:273:0x0754, B:279:0x0772, B:300:0x07c6, B:274:0x075d, B:276:0x0761, B:278:0x0770, B:280:0x077a, B:282:0x077e, B:284:0x0782, B:289:0x078d, B:291:0x0797, B:293:0x079d, B:295:0x07a9, B:297:0x07b8, B:299:0x07c3, B:294:0x07a7, B:262:0x0734, B:301:0x07cb, B:302:0x07d0), top: B:357:0x070b }] */
    /* JADX WARN: Code duplicated, block: B:291:0x0797 A[Catch: all -> 0x072f, TryCatch #2 {all -> 0x072f, blocks: (B:247:0x070b, B:249:0x0711, B:252:0x071b, B:255:0x0723, B:257:0x0729, B:258:0x072c, B:266:0x0740, B:268:0x0746, B:270:0x074c, B:273:0x0754, B:279:0x0772, B:300:0x07c6, B:274:0x075d, B:276:0x0761, B:278:0x0770, B:280:0x077a, B:282:0x077e, B:284:0x0782, B:289:0x078d, B:291:0x0797, B:293:0x079d, B:295:0x07a9, B:297:0x07b8, B:299:0x07c3, B:294:0x07a7, B:262:0x0734, B:301:0x07cb, B:302:0x07d0), top: B:357:0x070b }] */
    /* JADX WARN: Code duplicated, block: B:292:0x079c  */
    /* JADX WARN: Code duplicated, block: B:294:0x07a7 A[Catch: all -> 0x072f, TryCatch #2 {all -> 0x072f, blocks: (B:247:0x070b, B:249:0x0711, B:252:0x071b, B:255:0x0723, B:257:0x0729, B:258:0x072c, B:266:0x0740, B:268:0x0746, B:270:0x074c, B:273:0x0754, B:279:0x0772, B:300:0x07c6, B:274:0x075d, B:276:0x0761, B:278:0x0770, B:280:0x077a, B:282:0x077e, B:284:0x0782, B:289:0x078d, B:291:0x0797, B:293:0x079d, B:295:0x07a9, B:297:0x07b8, B:299:0x07c3, B:294:0x07a7, B:262:0x0734, B:301:0x07cb, B:302:0x07d0), top: B:357:0x070b }] */
    /* JADX WARN: Code duplicated, block: B:297:0x07b8 A[Catch: all -> 0x072f, TryCatch #2 {all -> 0x072f, blocks: (B:247:0x070b, B:249:0x0711, B:252:0x071b, B:255:0x0723, B:257:0x0729, B:258:0x072c, B:266:0x0740, B:268:0x0746, B:270:0x074c, B:273:0x0754, B:279:0x0772, B:300:0x07c6, B:274:0x075d, B:276:0x0761, B:278:0x0770, B:280:0x077a, B:282:0x077e, B:284:0x0782, B:289:0x078d, B:291:0x0797, B:293:0x079d, B:295:0x07a9, B:297:0x07b8, B:299:0x07c3, B:294:0x07a7, B:262:0x0734, B:301:0x07cb, B:302:0x07d0), top: B:357:0x070b }] */
    /* JADX WARN: Code duplicated, block: B:298:0x07c2  */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iMax;
        int iMin;
        Integer num;
        Integer numValueOf;
        int iIntValue;
        s32 s32Var;
        boolean z;
        Float fG;
        float fFloatValue;
        Integer numE;
        Integer num2;
        Integer numValueOf2;
        long j;
        nca ncaVar;
        int i = 12;
        int i2 = 8;
        int i3 = 15;
        int i4 = 3;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                return new f21(false ? 1 : 0, obj3, (l21) this.b, (zra) obj);
            case 1:
                String str = (String) this.b;
                Composer composer = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((a2a) obj).getClass();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    c5c.d(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var, 0, 0, 262142);
                } else {
                    qc5Var.Y();
                }
                return iic.a;
            case 2:
                wyb wybVar = (wyb) this.b;
                String str2 = wybVar.c;
                Composer composer2 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((a2a) obj).getClass();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    qc5Var2.Y();
                } else if (wybVar.e) {
                    qc5Var2.e0(91995937);
                    c5c.d(str2, null, ((yv2) qc5Var2.k(aw2.a)).w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var2, 0, 0, 262138);
                    qc5Var2.q(false);
                } else {
                    qc5Var2.e0(92111722);
                    c5c.d(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var2, 0, 0, 262142);
                    qc5Var2.q(false);
                }
                return iic.a;
            case 3:
                ((Function1) this.b).invoke((Throwable) obj);
                return iic.a;
            case 4:
                nl1 nl1Var = (nl1) this.b;
                ls7 ls7Var = (ls7) obj;
                fs7 fs7Var = (fs7) obj2;
                bd3 bd3Var = (bd3) obj3;
                ls7Var.getClass();
                fs7Var.getClass();
                p09 p09VarZ = fs7Var.z(bd3.a(bd3Var.a, 0, Integer.MAX_VALUE, 0, 0, 12));
                long j2 = bd3Var.a;
                int iH = bd3.d(j2) ? bd3.h(j2) : p09VarZ.a;
                nl1Var.c = iH;
                nl1Var.b = Math.max(0, p09VarZ.a - iH);
                return ls7Var.w(iH, p09VarZ.b, cn4.a, new o1(20, p09VarZ, nl1Var));
            case 5:
                eq8 eq8Var = (eq8) this.b;
                ls7 ls7Var2 = (ls7) obj;
                fs7 fs7Var2 = (fs7) obj2;
                ls7Var2.getClass();
                fs7Var2.getClass();
                int iZ0 = ls7Var2.z0(xbf.d(eq8Var, ls7Var2.getLayoutDirection()));
                int iZ1 = ls7Var2.z0(xbf.c(eq8Var, ls7Var2.getLayoutDirection()));
                int iZ2 = ls7Var2.z0(eq8Var.d());
                int iZ3 = ls7Var2.z0(eq8Var.a());
                p09 p09VarZ2 = fs7Var2.z(dd3.i(iZ0 + iZ1, ((bd3) obj3).a, iZ2 + iZ3));
                return ls7Var2.w((p09VarZ2.a - iZ0) - iZ1, (p09VarZ2.b - iZ2) - iZ3, cn4.a, new vs1(p09VarZ2, iZ0, iZ2, false ? 1 : 0));
            case 6:
                z43 z43Var = (z43) this.b;
                ls7 ls7Var3 = (ls7) obj;
                fs7 fs7Var3 = (fs7) obj2;
                bd3 bd3Var2 = (bd3) obj3;
                ls7Var3.getClass();
                fs7Var3.getClass();
                int i5 = z43Var.i;
                if (i5 < 0) {
                    i5 = 0;
                }
                return ls7Var3.w(bd3.h(bd3Var2.a), bd3.g(bd3Var2.a), cn4.a, new e2(fs7Var3.z(dd3.b(i5, i5, 0, 0, 12)), i2));
            case 7:
                f82 f82Var = (f82) this.b;
                p07 p07Var = f82Var.a;
                ls7 ls7Var4 = (ls7) obj;
                fs7 fs7Var4 = (fs7) obj2;
                bd3 bd3Var3 = (bd3) obj3;
                ls7Var4.getClass();
                fs7Var4.getClass();
                int iIntValue4 = ((Number) f82Var.f.invoke()).intValue();
                Integer num3 = f82Var.D;
                f82Var.D = Integer.valueOf(iIntValue4);
                if (num3 != null && num3.intValue() != iIntValue4 && f82Var.s) {
                    int iIntValue5 = iIntValue4 - num3.intValue();
                    abb abbVarP = xze.p();
                    Function1 function1E = abbVarP != null ? abbVarP.e() : null;
                    abb abbVarT = xze.t(abbVarP);
                    try {
                        b82 b82Var = f82Var.y;
                        if (!(b82Var instanceof a82)) {
                            z72 z72Var = z72.a;
                            if (!rg6.d(b82Var, z72Var)) {
                                if (b82Var != null) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (!p07Var.i.a()) {
                                    if (iIntValue5 > 0) {
                                        numE = f82Var.e(iIntValue4);
                                        if (numE != null) {
                                            iIntValue = iIntValue5;
                                        } else {
                                            iIntValue = iIntValue5;
                                        }
                                        if (iIntValue < iIntValue5) {
                                            f82Var.G = true;
                                            f82Var.F = 0;
                                        } else {
                                            num2 = f82Var.F;
                                            if (num2 != null) {
                                                numValueOf2 = Integer.valueOf(Math.max(0, num2.intValue() - iIntValue));
                                            } else {
                                                numValueOf2 = null;
                                            }
                                            f82Var.F = numValueOf2;
                                        }
                                        f82Var.E = (iIntValue5 - iIntValue) + f82Var.E;
                                    } else {
                                        if (f82Var.G) {
                                            iMax = f82Var.E;
                                        } else {
                                            s32Var = f82Var.j;
                                            if (s32Var == null) {
                                                z = false;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                fG = f82Var.g(p07Var.g(), z72Var, false);
                                                if (fG != null) {
                                                    fFloatValue = fG.floatValue();
                                                } else {
                                                    fFloatValue = 0.0f;
                                                }
                                                iMax = Math.max(0, -qr7.o(fFloatValue));
                                            } else {
                                                iMax = f82Var.E;
                                            }
                                        }
                                        int i6 = iMax + iIntValue5;
                                        iMin = Math.min(0, i6);
                                        f82Var.E = Math.max(0, i6);
                                        num = f82Var.F;
                                        if (num != null) {
                                            numValueOf = Integer.valueOf(num.intValue() - iMin);
                                        } else {
                                            numValueOf = null;
                                        }
                                        f82Var.F = numValueOf;
                                        iIntValue = iMin;
                                    }
                                    f82Var.m(iIntValue5 - iIntValue);
                                }
                            } else if (iIntValue5 > 0 && f82Var.e(iIntValue4) != null) {
                                f82Var.y = null;
                                ekb ekbVar = f82Var.x;
                                if (ekbVar != null) {
                                    ekbVar.cancel(null);
                                }
                                f82Var.x = null;
                                if (iIntValue5 > 0) {
                                    numE = f82Var.e(iIntValue4);
                                    if (numE != null || numE.intValue() >= iIntValue5) {
                                        iIntValue = iIntValue5;
                                    } else {
                                        iIntValue = numE.intValue();
                                    }
                                    if (iIntValue < iIntValue5) {
                                        f82Var.G = true;
                                        f82Var.F = 0;
                                    } else {
                                        num2 = f82Var.F;
                                        if (num2 != null) {
                                            numValueOf2 = Integer.valueOf(Math.max(0, num2.intValue() - iIntValue));
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        f82Var.F = numValueOf2;
                                    }
                                    f82Var.E = (iIntValue5 - iIntValue) + f82Var.E;
                                } else {
                                    if (f82Var.G) {
                                        s32Var = f82Var.j;
                                        if (s32Var == null && s32Var.a()) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            iMax = f82Var.E;
                                        } else {
                                            fG = f82Var.g(p07Var.g(), z72Var, false);
                                            if (fG != null) {
                                                fFloatValue = fG.floatValue();
                                            } else {
                                                fFloatValue = 0.0f;
                                            }
                                            iMax = Math.max(0, -qr7.o(fFloatValue));
                                        }
                                    } else {
                                        iMax = f82Var.E;
                                    }
                                    int i7 = iMax + iIntValue5;
                                    iMin = Math.min(0, i7);
                                    f82Var.E = Math.max(0, i7);
                                    num = f82Var.F;
                                    if (num != null) {
                                        numValueOf = Integer.valueOf(num.intValue() - iMin);
                                    } else {
                                        numValueOf = null;
                                    }
                                    f82Var.F = numValueOf;
                                    iIntValue = iMin;
                                }
                                f82Var.m(iIntValue5 - iIntValue);
                            }
                        }
                        xze.v(abbVarP, abbVarT, function1E);
                    } catch (Throwable th) {
                        xze.v(abbVarP, abbVarT, function1E);
                        throw th;
                    }
                }
                p09 p09VarZ3 = fs7Var4.z(bd3Var3.a);
                int i8 = p09VarZ3.b;
                f82Var.I = null;
                HashSet hashSet = f82Var.u;
                if (!hashSet.isEmpty()) {
                    hashSet.clear();
                }
                if (i8 != f82Var.B) {
                    f82Var.B = i8;
                    f82Var.C = true;
                }
                return ls7Var4.w(p09VarZ3.a, p09VarZ3.b, cn4.a, new e2(p09VarZ3, 10));
            case 8:
                int[] iArr = (int[]) this.b;
                ls7 ls7Var5 = (ls7) obj;
                fs7 fs7Var5 = (fs7) obj2;
                ls7Var5.getClass();
                fs7Var5.getClass();
                p09 p09VarZ4 = fs7Var5.z(((bd3) obj3).a);
                int i9 = p09VarZ4.a;
                iArr[0] = i9;
                return ls7Var5.w(i9, p09VarZ4.b, cn4.a, new e2(p09VarZ4, 11));
            case 9:
                k90 k90Var = (k90) this.b;
                Composer composer3 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((yt) obj).getClass();
                qc5 qc5Var3 = (qc5) composer3;
                if (qc5Var3.V(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    Object objS = qc5Var3.S();
                    if (objS == s43.a) {
                        objS = new k90[1];
                        qc5Var3.o0(objS);
                    }
                    k90[] k90VarArr = (k90[]) objS;
                    if (k90Var != null) {
                        k90VarArr[0] = k90Var;
                    }
                    k90 k90Var2 = k90VarArr[0];
                    if (k90Var2 == null) {
                        qc5Var3.e0(-662009986);
                    } else {
                        qc5Var3.e0(-662009985);
                        zve.b(k90Var2, null, qc5Var3, 0, 2);
                    }
                    qc5Var3.q(false);
                } else {
                    qc5Var3.Y();
                }
                return iic.a;
            case 10:
                p73 p73Var = (p73) this.b;
                String str3 = (String) obj;
                String str4 = (String) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                str3.getClass();
                str4.getClass();
                wye.e(p73Var.a.c, null, null, new di2(p73Var, str3, str4, zBooleanValue, (jf3) null), 3);
                return iic.a;
            case 11:
                m54 m54Var = (m54) this.b;
                short[] sArr = (short[]) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                int iIntValue8 = ((Integer) obj3).intValue();
                sArr.getClass();
                synchronized (m54Var.l) {
                    try {
                        g54 g54Var = m54Var.m;
                        if (g54Var != g54.a) {
                            m54Var.n = true;
                            if (g54Var == g54.b && m54Var.r < 10.0d) {
                                m54Var.q.add(new h54(Arrays.copyOf(sArr, iIntValue7), iIntValue7, iIntValue8));
                                m54Var.r = (((double) iIntValue7) / ((double) iIntValue8)) + m54Var.r;
                            }
                            g54 g54Var2 = m54Var.m;
                            i13 i13Var = m54Var.o;
                            m54Var.o = null;
                            if (i13Var != null) {
                                i13Var.S(iic.a);
                            }
                            int iOrdinal = g54Var2.ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal == 1) {
                                    m54Var.d.b(sArr, iIntValue7, iIntValue8);
                                } else if (iOrdinal != 2) {
                                    if (iOrdinal != 3) {
                                        x21.d();
                                        return null;
                                    }
                                    m54Var.d.b(sArr, iIntValue7, iIntValue8);
                                    m54Var.c.a(sArr, iIntValue7, iIntValue8);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return iic.a;
            case 12:
                wk5 wk5Var = wk5.a;
                dh3 dh3Var = (dh3) this.b;
                int iIntValue9 = ((Integer) obj).intValue();
                int iIntValue10 = ((Integer) obj2).intValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                if (!zBooleanValue2) {
                    iIntValue9 = dh3Var.K1.transformedToOriginal(iIntValue9);
                }
                if (!zBooleanValue2) {
                    iIntValue10 = dh3Var.K1.transformedToOriginal(iIntValue10);
                }
                if (dh3Var.I1) {
                    long j3 = dh3Var.F1.b;
                    int i10 = p5c.c;
                    if (iIntValue9 == ((int) (j3 >> 32)) && iIntValue10 == ((int) (j3 & 4294967295L))) {
                        z2 = false;
                    } else if (Math.min(iIntValue9, iIntValue10) < 0 || Math.max(iIntValue9, iIntValue10) > dh3Var.F1.a.b.length()) {
                        l3c l3cVar = dh3Var.L1;
                        l3cVar.u(false);
                        l3cVar.r(wk5Var);
                        z2 = false;
                    } else {
                        if (zBooleanValue2 || iIntValue9 == iIntValue10) {
                            l3c l3cVar2 = dh3Var.L1;
                            l3cVar2.u(false);
                            l3cVar2.r(wk5Var);
                        } else {
                            dh3Var.L1.e(true);
                        }
                        dh3Var.G1.v.invoke(new t3c(dh3Var.F1.a, faf.d(iIntValue9, iIntValue10), (p5c) null));
                    }
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 13:
                ((el7) this.b).b.a(((b59) obj2).c, uue.Y);
                return iic.a;
            case 14:
                df8 df8Var = (df8) this.b;
                Modifier modifier = (Modifier) obj;
                Composer composer4 = (Composer) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                modifier.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= ((qc5) composer4).g(modifier) ? 4 : 2;
                }
                qc5 qc5Var4 = (qc5) composer4;
                if (qc5Var4.V(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    df8Var.a(null, df8Var.f.e(modifier), qc5Var4, 0, 1);
                } else {
                    qc5Var4.Y();
                }
                return iic.a;
            case 15:
                q96 q96Var = (q96) this.b;
                ls7 ls7Var6 = (ls7) obj;
                fs7 fs7Var6 = (fs7) obj2;
                bd3 bd3Var4 = (bd3) obj3;
                ls7Var6.getClass();
                fs7Var6.getClass();
                vv6 layoutDirection = ls7Var6.getLayoutDirection();
                q96Var.getClass();
                mzc mzcVar = q96Var.a;
                layoutDirection.getClass();
                Set set = q96Var.b;
                int iD = (!set.contains(p96.a) || mzcVar == null) ? 0 : mzcVar.d(ls7Var6, layoutDirection);
                int iA = (!set.contains(p96.b) || mzcVar == null) ? 0 : mzcVar.a(ls7Var6);
                vv6 layoutDirection2 = ls7Var6.getLayoutDirection();
                layoutDirection2.getClass();
                int iB = (!set.contains(p96.c) || mzcVar == null) ? 0 : mzcVar.b(ls7Var6, layoutDirection2);
                int iA2 = q96Var.a(ls7Var6);
                p09 p09VarZ5 = fs7Var6.z(dd3.i(iD + iB, bd3Var4.a, iA + iA2));
                int iMax2 = Math.max((p09VarZ5.Y() - iD) - iB, 0);
                long j4 = bd3Var4.a;
                int iJ = bd3.j(j4);
                if (iMax2 < iJ) {
                    iMax2 = iJ;
                }
                int iMax3 = Math.max((p09VarZ5.U() - iA) - iA2, 0);
                int i11 = bd3.i(j4);
                if (iMax3 < i11) {
                    iMax3 = i11;
                }
                return ls7Var6.w(iMax2, iMax3, cn4.a, new vs1(p09VarZ5, iD, iA, i4));
            case 16:
                n78 n78Var = (n78) this.b;
                n78.i.set(n78Var, null);
                n78Var.h(null);
                return iic.a;
            case 17:
                String str5 = (String) obj;
                String str6 = (String) obj2;
                str5.getClass();
                str6.getClass();
                ((Function3) this.b).invoke(str5, str6, (String) obj3);
                return iic.a;
            case 18:
                s7b s7bVar = (s7b) this.b;
                Composer composer5 = (Composer) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((a2a) obj).getClass();
                qc5 qc5Var5 = (qc5) composer5;
                if (qc5Var5.V(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    String str7 = (String) s7bVar.c;
                    if (s7bVar.b) {
                        qc5Var5.e0(-1015184537);
                        j = ((yv2) qc5Var5.k(aw2.a)).w;
                        qc5Var5.q(false);
                    } else {
                        qc5Var5.e0(-1015183987);
                        qc5Var5.q(false);
                        j = qv2.j;
                    }
                    c5c.d(str7, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var5, 0, 0, 262138);
                } else {
                    qc5Var5.Y();
                }
                return iic.a;
            case 19:
                k20 k20Var = (k20) this.b;
                Composer composer6 = (Composer) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((yt) obj).getClass();
                qc5 qc5Var6 = (qc5) composer6;
                if (qc5Var6.V(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    y68 y68Var = azc.a;
                    re7.a(azc.b(k20Var.f, k20Var.g), (oe7) ((tbb) k20Var.d).getValue(), (AnimatedImageDrawable) ((tbb) k20Var.e).getValue(), ((Boolean) ((tbb) k20Var.h).getValue()).booleanValue(), qc5Var6, 0);
                } else {
                    qc5Var6.Y();
                }
                return iic.a;
            case 20:
                rca rcaVar = (rca) this.b;
                ls7 ls7Var7 = (ls7) obj;
                fs7 fs7Var7 = (fs7) obj2;
                bd3 bd3Var5 = (bd3) obj3;
                ls7Var7.getClass();
                fs7Var7.getClass();
                int iK = (!rcaVar.e || (ncaVar = rcaVar.b) == null) ? 0 : ((obb) ncaVar.a).k();
                int iA3 = rcaVar.f ? rcaVar.d.a(ls7Var7) : 0;
                p09 p09VarZ6 = fs7Var7.z(dd3.j(0, iK + iA3, 1, bd3Var5.a));
                int i12 = p09VarZ6.a;
                int i13 = (p09VarZ6.b - iK) - iA3;
                long j5 = bd3Var5.a;
                return ls7Var7.w(i12, pj1.d(i13, bd3.i(j5), bd3.g(j5)), cn4.a, new xr1(iK, 6, p09VarZ6));
            case 21:
                o1 o1Var = (o1) this.b;
                ls7 ls7Var8 = (ls7) obj;
                fs7 fs7Var8 = (fs7) obj2;
                bd3 bd3Var6 = (bd3) obj3;
                ls7Var8.getClass();
                fs7Var8.getClass();
                int iIntValue14 = ((Number) o1Var.invoke(ls7Var8)).intValue();
                p09 p09VarZ7 = fs7Var8.z(dd3.j(0, iIntValue14, 1, bd3Var6.a));
                int i14 = p09VarZ7.a;
                int i15 = p09VarZ7.b - iIntValue14;
                long j6 = bd3Var6.a;
                return ls7Var8.w(i14, pj1.d(i15, bd3.i(j6), bd3.g(j6)), cn4.a, new e2(p09VarZ7, 23));
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                hia hiaVar = (hia) this.b;
                ls7 ls7Var9 = (ls7) obj;
                fs7 fs7Var9 = (fs7) obj2;
                ls7Var9.getClass();
                fs7Var9.getClass();
                p09 p09VarZ8 = fs7Var9.z(((bd3) obj3).a);
                abb abbVarP2 = xze.p();
                Function1 function1E2 = abbVarP2 != null ? abbVarP2.e() : null;
                abb abbVarT2 = xze.t(abbVarP2);
                try {
                    gja gjaVar = hiaVar.a;
                    if (hiaVar.b && gjaVar.g() != gjaVar.f()) {
                        gjaVar.e(gjaVar.f() - gjaVar.g());
                        break;
                    }
                    return ls7Var9.w(p09VarZ8.a, p09VarZ8.b, cn4.a, new e2(p09VarZ8, 24));
                } finally {
                    xze.v(abbVarP2, abbVarT2, function1E2);
                }
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ita itaVar = (ita) this.b;
                Modifier modifier2 = (Modifier) obj;
                ((Integer) obj3).getClass();
                qc5 qc5Var7 = (qc5) ((Composer) obj2);
                qc5Var7.e0(-1914520728);
                p24 p24Var = (p24) qc5Var7.k(h63.h);
                Object objS2 = qc5Var7.S();
                j48 j48Var = s43.a;
                Object obj4 = objS2;
                if (objS2 == j48Var) {
                    y68 y68VarF = j.f(new xa6(0L));
                    qc5Var7.o0(y68VarF);
                    obj4 = y68VarF;
                }
                y68 y68Var2 = (y68) obj4;
                boolean zI = qc5Var7.i(itaVar);
                Object objS3 = qc5Var7.S();
                Object obj5 = objS3;
                if (zI || objS3 == j48Var) {
                    wr9 wr9Var = new wr9(i, itaVar, y68Var2);
                    qc5Var7.o0(wr9Var);
                    obj5 = wr9Var;
                }
                ma5 ma5Var = (ma5) obj5;
                boolean zG = qc5Var7.g(p24Var);
                Object objS4 = qc5Var7.S();
                Object obj6 = objS4;
                if (zG || objS4 == j48Var) {
                    gk2 gk2Var = new gk2(p24Var, y68Var2, true ? 1 : 0);
                    qc5Var7.o0(gk2Var);
                    obj6 = gk2Var;
                }
                ju juVar = gta.a;
                Modifier modifierC = gjf.c(modifier2, new sq2(i3, ma5Var, (Function1) obj6));
                qc5Var7.q(false);
                return modifierC;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                ((iua) this.b).d();
                return iic.a;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                v1b v1bVar = (v1b) this.b;
                String str8 = (String) obj;
                String str9 = (String) obj2;
                str8.getClass();
                str9.getClass();
                eb3.O(v1bVar.d, str8, str9, (String) obj3, null);
                return iic.a;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                cn4 cn4Var = cn4.a;
                i5c i5cVar = (i5c) this.b;
                ls7 ls7Var10 = (ls7) obj;
                fs7 fs7Var10 = (fs7) obj2;
                bd3 bd3Var7 = (bd3) obj3;
                ls7Var10.getClass();
                fs7Var10.getClass();
                p09 p09VarZ9 = fs7Var10.z(bd3Var7.a);
                f5c f5cVar = i5cVar.a;
                float fMin = Float.POSITIVE_INFINITY;
                float fMax = Float.NEGATIVE_INFINITY;
                if (f5cVar != null) {
                    int i16 = f5cVar.b.f;
                    for (int i17 = 0; i17 < i16; i17++) {
                        fMin = Math.min(fMin, f5cVar.f(i17));
                        fMax = Math.max(fMax, f5cVar.g(i17));
                    }
                }
                int iD2 = Math.abs(fMin) <= Float.MAX_VALUE ? pj1.d((int) Math.floor(fMin), 0, p09VarZ9.a) : 0;
                int iD3 = (Math.abs(fMax) <= Float.MAX_VALUE ? pj1.d((int) Math.ceil(fMax), iD2, p09VarZ9.a) : p09VarZ9.a) - iD2;
                return iD3 < bd3.j(bd3Var7.a) ? ls7Var10.w(p09VarZ9.a, p09VarZ9.b, cn4Var, new k1c(p09VarZ9, false ? 1 : 0)) : ls7Var10.w(iD3, p09VarZ9.b, cn4Var, new xr1(iD2, i2, p09VarZ9));
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                l3c l3cVar3 = (l3c) this.b;
                Modifier modifier3 = (Modifier) obj;
                ((Integer) obj3).getClass();
                qc5 qc5Var8 = (qc5) ((Composer) obj2);
                qc5Var8.e0(1980580247);
                p24 p24Var2 = (p24) qc5Var8.k(h63.h);
                Object objS5 = qc5Var8.S();
                j48 j48Var2 = s43.a;
                Object obj7 = objS5;
                if (objS5 == j48Var2) {
                    y68 y68VarF2 = j.f(new xa6(0L));
                    qc5Var8.o0(y68VarF2);
                    obj7 = y68VarF2;
                }
                y68 y68Var3 = (y68) obj7;
                boolean zI2 = qc5Var8.i(l3cVar3);
                Object objS6 = qc5Var8.S();
                Object obj8 = objS6;
                if (zI2 || objS6 == j48Var2) {
                    wr9 wr9Var2 = new wr9(21, l3cVar3, y68Var3);
                    qc5Var8.o0(wr9Var2);
                    obj8 = wr9Var2;
                }
                ma5 ma5Var2 = (ma5) obj8;
                boolean zG2 = qc5Var8.g(p24Var2);
                Object objS7 = qc5Var8.S();
                Object obj9 = objS7;
                if (zG2 || objS7 == j48Var2) {
                    gk2 gk2Var2 = new gk2(p24Var2, y68Var3, i4);
                    qc5Var8.o0(gk2Var2);
                    obj9 = gk2Var2;
                }
                ju juVar2 = gta.a;
                Modifier modifierC2 = gjf.c(modifier3, new sq2(i3, ma5Var2, (Function1) obj9));
                qc5Var8.q(false);
                return modifierC2;
            default:
                ryc rycVar = (ryc) this.b;
                String str10 = (String) obj;
                String str11 = (String) obj2;
                String str12 = (String) obj3;
                str10.getClass();
                str11.getClass();
                if (!rycVar.n) {
                    ((w93) rycVar.c.e).invoke(rycVar.a, str10, str11, str12);
                }
                return iic.a;
        }
    }

    public /* synthetic */ e21(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}

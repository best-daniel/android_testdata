package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class er9 {
    public static final List n = kv2.n(144, 216, 324, 486, 729);
    public final o26 a;
    public final OkHttpClient b;
    public final cf3 c;
    public final clb d;
    public final y52 e;
    public final LinkedHashMap f;
    public final z46 g;
    public final LinkedHashMap h;
    public Set i;
    public final LinkedHashMap j;
    public int k;
    public double l;
    public boolean m;

    public er9(o26 o26Var, OkHttpClient okHttpClient, cf3 cf3Var) {
        okHttpClient.getClass();
        this.a = o26Var;
        this.b = okHttpClient;
        this.c = cf3Var;
        this.d = anf.a(0L);
        this.e = new y52(1);
        this.f = new LinkedHashMap();
        z46 z46Var = new z46(50331648);
        this.g = z46Var;
        this.h = new LinkedHashMap();
        this.i = fn4.a;
        this.j = new LinkedHashMap();
        z46Var.b = new c08(this, 26);
    }

    public static boolean b(Long l) {
        return l == null || SystemClock.elapsedRealtime() - l.longValue() >= 60000;
    }

    public static Bitmap f(er9 er9Var, String str, Double d) {
        er9Var.getClass();
        str.getClass();
        return er9Var.e(ju7.b(str), str, d);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00db  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8 A[DONT_INVERT, PHI: r12 r13 r14 r15
      0x00f8: PHI (r12v7 sq9) = (r12v1 sq9), (r12v10 sq9) binds: [B:27:0x00a6, B:43:0x00f3] A[DONT_GENERATE, DONT_INLINE]
      0x00f8: PHI (r13v6 java.lang.String) = (r13v1 java.lang.String), (r13v9 java.lang.String) binds: [B:27:0x00a6, B:43:0x00f3] A[DONT_GENERATE, DONT_INLINE]
      0x00f8: PHI (r14v6 boolean) = (r14v1 boolean), (r14v9 boolean) binds: [B:27:0x00a6, B:43:0x00f3] A[DONT_GENERATE, DONT_INLINE]
      0x00f8: PHI (r15v21 int) = (r15v8 int), (r15v24 int) binds: [B:27:0x00a6, B:43:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:49:0x0110  */
    /* JADX WARN: Code duplicated, block: B:53:0x011c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0135 A[PHI: r1 r12 r13 r14 r15
      0x0135: PHI (r1v19 sq9) = (r1v17 sq9), (r1v20 sq9) binds: [B:54:0x0132, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r12v14 int) = (r12v12 int), (r12v16 int) binds: [B:54:0x0132, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r13v13 boolean) = (r13v11 boolean), (r13v14 boolean) binds: [B:54:0x0132, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r14v13 java.lang.String) = (r14v11 java.lang.String), (r14v14 java.lang.String) binds: [B:54:0x0132, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r15v29 java.lang.Object) = (r15v28 java.lang.Object), (r15v1 java.lang.Object) binds: [B:54:0x0132, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x013a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0152  */
    /* JADX WARN: Code duplicated, block: B:63:0x0156  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ef, code lost:
    
        if (r3.J(r15, r0) == r7) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.sq9 r12, java.lang.String r13, boolean r14, defpackage.kf3 r15) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er9.a(sq9, java.lang.String, boolean, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:56:0x0106 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object c(String str, String str2, boolean z, kf3 kf3Var) {
        wq9 wq9Var;
        int i;
        String str3;
        boolean z2;
        Object objH;
        pq9 pq9Var;
        boolean z3;
        String str4;
        qq9 qq9Var;
        int i2;
        Serializable serializableH;
        String str5 = str;
        if (kf3Var instanceof wq9) {
            wq9Var = (wq9) kf3Var;
            int i3 = wq9Var.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wq9Var.X = i3 - Integer.MIN_VALUE;
            } else {
                wq9Var = new wq9(this, kf3Var);
            }
        } else {
            wq9Var = new wq9(this, kf3Var);
        }
        wq9 wq9Var2 = wq9Var;
        Object obj = wq9Var2.f;
        int i4 = wq9Var2.X;
        LinkedHashMap linkedHashMap = this.j;
        Serializable serializable = zh3.a;
        if (i4 == 0) {
            mwc.g(obj);
            i = this.k;
            pq9 pq9Var2 = (pq9) linkedHashMap.get(str5);
            if (pq9Var2 != null) {
                wq9Var2.a = str5;
                str3 = str2;
                wq9Var2.b = str3;
                wq9Var2.c = pq9Var2;
                wq9Var2.d = z;
                wq9Var2.e = i;
                wq9Var2.X = 1;
                objH = h(pq9Var2, str5, wq9Var2);
                if (objH != serializable) {
                    pq9Var = pq9Var2;
                    z3 = z;
                }
            } else {
                str3 = str2;
                z2 = z;
                String str6 = str5;
                int i5 = i;
                str4 = str3;
                if (z2 && !b((Long) this.h.get(str4))) {
                    return null;
                }
                qq9Var = (qq9) this.f.get(str6);
                if (qq9Var != null) {
                    i2 = qq9Var.b;
                } else {
                    i2 = 0;
                }
                int i6 = i2;
                pq9 pq9Var3 = new pq9(zif.b(), str4);
                linkedHashMap.put(str6, pq9Var3);
                fv3 fv3Var = q84.a;
                wye.e(this.c, in7.a, null, new fd1(this, str4, i5, pq9Var3, str6, i6, null), 2);
                wq9Var2.a = null;
                wq9Var2.b = null;
                wq9Var2.c = null;
                wq9Var2.d = z2;
                wq9Var2.e = i5;
                wq9Var2.X = 3;
                serializableH = h(pq9Var3, str6, wq9Var2);
                if (serializableH == serializable) {
                    return serializableH;
                }
            }
            return serializable;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                mwc.g(obj);
                return obj;
            }
            if (i4 == 3) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i7 = wq9Var2.e;
        z3 = wq9Var2.d;
        pq9 pq9Var4 = wq9Var2.c;
        str3 = wq9Var2.b;
        String str7 = wq9Var2.a;
        mwc.g(obj);
        i = i7;
        str5 = str7;
        pq9Var = pq9Var4;
        objH = obj;
        byte[] bArr = (byte[]) objH;
        if (bArr != null || rg6.d(str3, pq9Var.a) || i != this.k) {
            return bArr;
        }
        pq9 pq9Var5 = (pq9) linkedHashMap.get(str5);
        if (pq9Var5 != null) {
            wq9Var2.a = null;
            wq9Var2.b = null;
            wq9Var2.c = null;
            wq9Var2.d = z3;
            wq9Var2.e = i;
            wq9Var2.X = 2;
            Serializable serializableH2 = h(pq9Var5, str5, wq9Var2);
            if (serializableH2 != serializable) {
                return serializableH2;
            }
        } else {
            z2 = z3;
            String str8 = str5;
            int i8 = i;
            str4 = str3;
            if (z2) {
            }
            qq9Var = (qq9) this.f.get(str8);
            if (qq9Var != null) {
                i2 = qq9Var.b;
            } else {
                i2 = 0;
            }
            int i9 = i2;
            pq9 pq9Var6 = new pq9(zif.b(), str4);
            linkedHashMap.put(str8, pq9Var6);
            fv3 fv3Var2 = q84.a;
            wye.e(this.c, in7.a, null, new fd1(this, str4, i8, pq9Var6, str8, i9, null), 2);
            wq9Var2.a = null;
            wq9Var2.b = null;
            wq9Var2.c = null;
            wq9Var2.d = z2;
            wq9Var2.e = i8;
            wq9Var2.X = 3;
            serializableH = h(pq9Var6, str8, wq9Var2);
            if (serializableH == serializable) {
                return serializableH;
            }
        }
        return serializable;
    }

    public final qq9 d(String str) {
        LinkedHashMap linkedHashMap = this.f;
        Object qq9Var = linkedHashMap.get(str);
        if (qq9Var == null) {
            qq9Var = new qq9();
            linkedHashMap.put(str, qq9Var);
        }
        return (qq9) qq9Var;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:58:0x0106  */
    /* JADX WARN: Code duplicated, block: B:64:0x011e  */
    /* JADX WARN: Code duplicated, block: B:66:0x012f  */
    /* JADX WARN: Code duplicated, block: B:67:0x013c A[Catch: all -> 0x01b8, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x01b8, blocks: (B:62:0x0118, B:67:0x013c), top: B:88:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x015f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0171  */
    /* JADX WARN: Code duplicated, block: B:73:0x0176 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x0177  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:88:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14, types: [bi3, jf3] */
    /* JADX WARN: Type inference failed for: r4v3, types: [jf3] */
    /* JADX WARN: Type inference failed for: r4v4, types: [bi3, jf3] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Bitmap e(String str, String str2, Double d) throws Throwable {
        boolean z;
        long jElapsedRealtimeNanos;
        byte[] bArrH;
        jf3 jf3Var;
        yk5 yk5Var;
        vf9 vf9Var;
        bi3 bi3Var;
        int iF = ju7.f(d);
        sq9 sq9Var = new sq9(str, iF);
        LinkedHashMap linkedHashMap = d(str).a;
        this.e.f(str);
        z46 z46Var = this.g;
        Bitmap bitmapB = z46Var.b(sq9Var);
        ?? r4 = 0;
        bitmap = 0;
        bitmap = 0;
        bitmap = 0;
        Bitmap bitmap = 0;
        Bitmap bitmapC = null;
        if (bitmapB == null) {
            if (iF == 0) {
                bitmapB = null;
                break;
            }
            Set setKeySet = linkedHashMap.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue == 0 || iIntValue > iF) {
                    arrayList.add(obj);
                }
            }
            Iterator it = jv2.m0(arrayList, new qx7(7)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    bitmapB = null;
                    break;
                }
                Bitmap bitmapB2 = z46Var.b(new sq9(str, ((Number) it.next()).intValue()));
                if (bitmapB2 != null) {
                    bitmapB = bitmapB2;
                    break;
                }
            }
        }
        if (bitmapB != null) {
            return bitmapB;
        }
        rq9 rq9Var = (rq9) linkedHashMap.get(Integer.valueOf(iF));
        int i = rq9Var == null ? -1 : tq9.a[rq9Var.ordinal()];
        cf3 cf3Var = this.c;
        int i2 = 1;
        if (i == -1) {
            if (iF != 0 || iF > 216 || this.l >= 32.0d) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (z) {
                    try {
                        bArrH = this.a.H(str);
                    } catch (Throwable th) {
                        th = th;
                        this.l = ((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000000.0d) + this.l;
                        if (!this.m) {
                            this.m = true;
                            fv3 fv3Var = q84.a;
                            wye.e(cf3Var, in7.a, r4, new vf9(this, r4, i2), 2);
                        }
                        throw th;
                    }
                } else {
                    bArrH = null;
                }
                if (bArrH == null) {
                    this.l = ((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000000.0d) + this.l;
                    if (!this.m) {
                        this.m = true;
                        fv3 fv3Var2 = q84.a;
                        yk5Var = in7.a;
                        bi3Var = null;
                        vf9Var = new vf9(this, false ? 1 : 0, i2);
                        wye.e(cf3Var, yk5Var, bi3Var, vf9Var, 2);
                    }
                    bitmapC = null;
                    jf3Var = null;
                } else {
                    try {
                        bitmapC = ju7.c(bArrH, iF);
                        if (bitmapC == null) {
                            this.l = ((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000000.0d) + this.l;
                            if (!this.m) {
                                this.m = true;
                                fv3 fv3Var3 = q84.a;
                                yk5Var = in7.a;
                                bi3Var = null;
                                vf9Var = new vf9(this, false ? 1 : 0, i2);
                                wye.e(cf3Var, yk5Var, bi3Var, vf9Var, 2);
                            }
                            bitmapC = null;
                            jf3Var = null;
                        } else {
                            z46Var.c(bitmapC, sq9Var, bitmapC.getAllocationByteCount());
                            linkedHashMap.put(Integer.valueOf(iF), rq9.b);
                            this.l = ((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000000.0d) + this.l;
                            if (this.m) {
                                cf3Var = cf3Var;
                                jf3Var = null;
                            } else {
                                this.m = true;
                                fv3 fv3Var4 = q84.a;
                                jf3Var = null;
                                wye.e(cf3Var, in7.a, null, new vf9(this, jf3Var, i2), 2);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r4 = 0;
                        this.l = ((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000000.0d) + this.l;
                        if (!this.m) {
                            this.m = true;
                            fv3 fv3Var5 = q84.a;
                            wye.e(cf3Var, in7.a, r4, new vf9(this, r4, i2), 2);
                        }
                        throw th;
                    }
                }
            } else {
                jf3Var = null;
            }
            if (bitmapC != null) {
                cf3Var = cf3Var;
                return bitmapC;
            }
            cf3Var = cf3Var;
            fv3 fv3Var6 = q84.a;
            ?? r5 = jf3Var;
            wye.e(cf3Var, in7.a, r5, new yq9(this, sq9Var, str2, r5, 1), 2);
            bitmap = r5;
        } else if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    x21.d();
                    return null;
                }
                if (iF != 0) {
                    z = false;
                } else {
                    z = false;
                }
                if (z) {
                    jf3Var = null;
                } else {
                    jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    if (z) {
                        bArrH = this.a.H(str);
                    } else {
                        bArrH = null;
                    }
                    if (bArrH == null) {
                        this.l = ((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000000.0d) + this.l;
                        if (!this.m) {
                            this.m = true;
                            fv3 fv3Var7 = q84.a;
                            yk5Var = in7.a;
                            bi3Var = null;
                            vf9Var = new vf9(this, false ? 1 : 0, i2);
                            wye.e(cf3Var, yk5Var, bi3Var, vf9Var, 2);
                        }
                        bitmapC = null;
                        jf3Var = null;
                    } else {
                        bitmapC = ju7.c(bArrH, iF);
                        if (bitmapC == null) {
                            this.l = ((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000000.0d) + this.l;
                            if (!this.m) {
                                this.m = true;
                                fv3 fv3Var8 = q84.a;
                                yk5Var = in7.a;
                                bi3Var = null;
                                vf9Var = new vf9(this, false ? 1 : 0, i2);
                                wye.e(cf3Var, yk5Var, bi3Var, vf9Var, 2);
                            }
                            bitmapC = null;
                            jf3Var = null;
                        } else {
                            z46Var.c(bitmapC, sq9Var, bitmapC.getAllocationByteCount());
                            linkedHashMap.put(Integer.valueOf(iF), rq9.b);
                            this.l = ((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000000.0d) + this.l;
                            if (this.m) {
                                this.m = true;
                                fv3 fv3Var9 = q84.a;
                                jf3Var = null;
                                wye.e(cf3Var, in7.a, null, new vf9(this, jf3Var, i2), 2);
                            } else {
                                cf3Var = cf3Var;
                                jf3Var = null;
                            }
                        }
                    }
                }
                if (bitmapC != null) {
                    cf3Var = cf3Var;
                    return bitmapC;
                }
                cf3Var = cf3Var;
                fv3 fv3Var10 = q84.a;
                ?? r6 = jf3Var;
                wye.e(cf3Var, in7.a, r6, new yq9(this, sq9Var, str2, r6, 1), 2);
                bitmap = r6;
            } else if (str2 != null && b((Long) this.h.get(str2))) {
                fv3 fv3Var11 = q84.a;
                wye.e(cf3Var, in7.a, null, new yq9(this, sq9Var, str2, r4, 0), 2);
            }
        }
        Iterator it2 = jv2.m0(linkedHashMap.keySet(), new qx7(6)).iterator();
        while (it2.hasNext()) {
            Bitmap bitmapB3 = z46Var.b(new sq9(str, ((Number) it2.next()).intValue()));
            if (bitmapB3 != null) {
                return bitmapB3;
            }
        }
        return bitmap;
    }

    public final boolean g(String str, Double d) {
        this.e.f(str);
        qq9 qq9Var = (qq9) this.f.get(str);
        return (qq9Var != null ? (rq9) qq9Var.a.get(Integer.valueOf(ju7.f(d))) : null) == rq9.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final Serializable h(pq9 pq9Var, String str, kf3 kf3Var) {
        zq9 zq9Var;
        if (kf3Var instanceof zq9) {
            zq9Var = (zq9) kf3Var;
            int i = zq9Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                zq9Var.e = i - Integer.MIN_VALUE;
            } else {
                zq9Var = new zq9(this, kf3Var);
            }
        } else {
            zq9Var = new zq9(this, kf3Var);
        }
        Object objW = zq9Var.c;
        int i2 = zq9Var.e;
        ?? r2 = 0;
        try {
            if (i2 == 0) {
                mwc.g(objW);
                i13 i13Var = pq9Var.b;
                zq9Var.a = pq9Var;
                zq9Var.b = str;
                zq9Var.e = 1;
                objW = i13Var.w(zq9Var);
                zh3 zh3Var = zh3.a;
                if (objW == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = zq9Var.b;
                pq9Var = zq9Var.a;
                mwc.g(objW);
            }
            r2 = (byte[]) objW;
        } catch (CancellationException unused) {
            xze.o(zq9Var.getContext());
        }
        LinkedHashMap linkedHashMap = this.j;
        if (linkedHashMap.get(str) == pq9Var) {
            linkedHashMap.remove(str);
        }
        return r2;
    }

    public final void i(sq9 sq9Var, String str) {
        String str2 = sq9Var.a;
        qq9 qq9VarD = d(str2);
        LinkedHashMap linkedHashMap = qq9VarD.a;
        int i = sq9Var.b;
        rq9 rq9Var = (rq9) linkedHashMap.get(Integer.valueOf(i));
        int i2 = rq9Var == null ? -1 : tq9.a[rq9Var.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                return;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    x21.d();
                    return;
                } else if (this.g.d(sq9Var)) {
                    j(str2);
                    return;
                }
            } else if (str == null || !b((Long) this.h.get(str))) {
                return;
            }
        }
        linkedHashMap.put(Integer.valueOf(i), rq9.a);
        int i3 = qq9VarD.b;
        fv3 fv3Var = q84.a;
        wye.e(this.c, in7.a, null, new rr5(this, sq9Var, str, qq9VarD, i3, null), 2);
    }

    public final void j(String str) {
        clb clbVar;
        Object value;
        do {
            clbVar = this.d;
            value = clbVar.getValue();
        } while (!clbVar.a(value, Long.valueOf(((Number) value).longValue() + 1)));
        y52 y52Var = this.e;
        if (str == null) {
            y52Var.g();
        } else {
            y52Var.e(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, kf3 kf3Var) {
        ar9 ar9Var;
        qq9 qq9VarD;
        sq9 sq9Var;
        int i;
        if (kf3Var instanceof ar9) {
            ar9Var = (ar9) kf3Var;
            int i2 = ar9Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ar9Var.f = i2 - Integer.MIN_VALUE;
            } else {
                ar9Var = new ar9(this, kf3Var);
            }
        } else {
            ar9Var = new ar9(this, kf3Var);
        }
        Object obj = ar9Var.d;
        int i3 = ar9Var.f;
        iic iicVar = iic.a;
        if (i3 == 0) {
            mwc.g(obj);
            String strB = ju7.b(str);
            sq9 sq9Var2 = new sq9(strB, 0);
            if (!this.g.d(sq9Var2)) {
                qq9VarD = d(strB);
                int i4 = qq9VarD.b;
                ar9Var.a = sq9Var2;
                ar9Var.b = qq9VarD;
                ar9Var.c = i4;
                ar9Var.f = 1;
                Object objA = a(sq9Var2, str, true, ar9Var);
                Object obj2 = zh3.a;
                if (objA == obj2) {
                    return obj2;
                }
                sq9Var = sq9Var2;
                obj = objA;
                i = i4;
            }
            return iicVar;
        }
        if (i3 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = ar9Var.c;
        qq9VarD = ar9Var.b;
        sq9Var = ar9Var.a;
        mwc.g(obj);
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && this.f.get(sq9Var.a) == qq9VarD && qq9VarD.b == i) {
            l(sq9Var, bitmap);
        }
        return iicVar;
    }

    public final void l(sq9 sq9Var, Bitmap bitmap) {
        this.g.c(bitmap, sq9Var, bitmap.getAllocationByteCount());
        String str = sq9Var.a;
        d(str).a.put(Integer.valueOf(sq9Var.b), rq9.b);
        j(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(kf3 kf3Var, String str, byte[] bArr) {
        br9 br9Var;
        int i;
        String str2;
        if (kf3Var instanceof br9) {
            br9Var = (br9) kf3Var;
            int i2 = br9Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                br9Var.f = i2 - Integer.MIN_VALUE;
            } else {
                br9Var = new br9(this, kf3Var);
            }
        } else {
            br9Var = new br9(this, kf3Var);
        }
        Object obj = br9Var.d;
        int i3 = br9Var.f;
        jf3 jf3Var = null;
        zh3 zh3Var = zh3.a;
        if (i3 == 0) {
            mwc.g(obj);
            int i4 = this.k;
            fv3 fv3Var = q84.a;
            sc0 sc0Var = new sc0(bArr, jf3Var, 5);
            br9Var.a = str;
            br9Var.b = bArr;
            br9Var.c = i4;
            br9Var.f = 1;
            Object objG = wye.g(fv3Var, sc0Var, br9Var);
            if (objG != zh3Var) {
                i = i4;
                obj = objG;
                str2 = str;
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = br9Var.c;
        bArr = br9Var.b;
        str2 = br9Var.a;
        mwc.g(obj);
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null || i != this.k) {
            return iic.a;
        }
        String strB = ju7.b(str2);
        qq9 qq9VarD = d(strB);
        LinkedHashMap linkedHashMap = qq9VarD.a;
        Iterator it = jv2.v0(linkedHashMap.keySet()).iterator();
        while (it.hasNext()) {
            this.g.e(new sq9(strB, ((Number) it.next()).intValue()));
        }
        linkedHashMap.clear();
        qq9VarD.b++;
        l(new sq9(strB, 0), bitmap);
        br9Var.a = null;
        br9Var.b = null;
        br9Var.c = i;
        br9Var.f = 2;
        Object objR = this.a.R(br9Var, strB, bArr);
        return objR == zh3Var ? zh3Var : objR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(kf3 kf3Var) {
        dr9 dr9Var;
        if (kf3Var instanceof dr9) {
            dr9Var = (dr9) kf3Var;
            int i = dr9Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dr9Var.c = i - Integer.MIN_VALUE;
            } else {
                dr9Var = new dr9(this, kf3Var);
            }
        } else {
            dr9Var = new dr9(this, kf3Var);
        }
        Object obj = dr9Var.a;
        int i2 = dr9Var.c;
        if (i2 == 0) {
            mwc.g(obj);
            this.f.clear();
            this.g.f();
            this.h.clear();
            this.i = fn4.a;
            this.k++;
            LinkedHashMap linkedHashMap = this.j;
            List listV0 = jv2.v0(linkedHashMap.values());
            linkedHashMap.clear();
            Iterator it = listV0.iterator();
            while (it.hasNext()) {
                ((pq9) it.next()).b.cancel(null);
            }
            dr9Var.c = 1;
            Object objQ = this.a.Q(dr9Var);
            zh3 zh3Var = zh3.a;
            if (objQ == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        j(null);
        return iic.a;
    }
}

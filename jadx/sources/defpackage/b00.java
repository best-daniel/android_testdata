package defpackage;

import android.app.Application;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b00 {
    public final /* synthetic */ w10 a;

    public /* synthetic */ b00(w10 w10Var) {
        this.a = w10Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object a(String str, kf3 kf3Var) {
        m10 m10Var;
        Object objI;
        mw4 mw4Var;
        Application application = this.a.a;
        if (kf3Var instanceof m10) {
            m10Var = (m10) kf3Var;
            int i = m10Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                m10Var.c = i - Integer.MIN_VALUE;
            } else {
                m10Var = new m10(this, kf3Var);
            }
        } else {
            m10Var = new m10(this, kf3Var);
        }
        Object objB = m10Var.a;
        int i2 = m10Var.c;
        if (i2 == 0) {
            mwc.g(objB);
            w50 w50Var = w50.a;
            m50 m50VarE = w50.e(str);
            if (m50VarE != null) {
                String str2 = m50VarE.c;
                int iOrdinal = m50VarE.b.ordinal();
                if (iOrdinal == 0) {
                    objI = ch0.i("file:///android_asset/", str2);
                } else {
                    if (iOrdinal != 1) {
                        x21.d();
                        return null;
                    }
                    String str3 = m50VarE.e;
                    if (str3 != null) {
                        if (!azc.a()) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            str2 = str3;
                        }
                    }
                    Integer num = new Integer(application.getResources().getIdentifier(str2, "drawable", application.getPackageName()));
                    if (num.intValue() == 0) {
                        num = null;
                    }
                    if (num != null) {
                        objI = new Integer(num.intValue());
                    }
                }
                q46 q46Var = new q46(application);
                q46Var.c = objI;
                i74.a(128);
                i74 i74Var = new i74(128);
                i74.a(128);
                q46Var.i = new lm9(new b8b(i74Var, new i74(128)));
                pm7 pm7Var = w46.a;
                Object obj = q46Var.l;
                if (obj instanceof mw4) {
                    mw4Var = (mw4) obj;
                } else {
                    if (!(obj instanceof nw4)) {
                        lb8.q();
                        return null;
                    }
                    mw4 mw4Var2 = new mw4((nw4) obj);
                    q46Var.l = mw4Var2;
                    mw4Var = mw4Var2;
                }
                mw4Var.a.put(w46.f, Boolean.FALSE);
                t46 t46VarA = q46Var.a();
                im9 im9VarF = w50Var.f(application);
                m10Var.c = 1;
                objB = im9VarF.b(t46VarA, m10Var);
                zh3 zh3Var = zh3.a;
                if (objB == zh3Var) {
                    return zh3Var;
                }
            }
            return null;
        }
        if (i2 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(objB);
        vrb vrbVar = objB instanceof vrb ? (vrb) objB : null;
        if (vrbVar != null) {
            return lue.e(vrbVar.a);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(tb2 tb2Var, kh9 kh9Var, kf3 kf3Var) {
        o10 o10Var;
        final String str;
        final long jLongValue;
        e92 e92Var;
        e92 e92Var2;
        if (kf3Var instanceof o10) {
            o10Var = (o10) kf3Var;
            int i = o10Var.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                o10Var.X = i - Integer.MIN_VALUE;
            } else {
                o10Var = new o10(this, kf3Var);
            }
        } else {
            o10Var = new o10(this, kf3Var);
        }
        Object objW = o10Var.f;
        int i2 = o10Var.X;
        int i3 = 2;
        zh3 zh3Var = zh3.a;
        if (i2 != 0) {
            if (i2 == 1) {
                long j = o10Var.e;
                str = o10Var.c;
                kh9 kh9Var2 = o10Var.b;
                tb2 tb2Var2 = o10Var.a;
                mwc.g(objW);
                kh9Var = kh9Var2;
                tb2Var = tb2Var2;
                jLongValue = j;
            } else {
                if (i2 != 2) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e92Var2 = o10Var.d;
                mwc.g(objW);
            }
            e92Var = e92Var2;
            return Boolean.valueOf(e92Var != e92.a);
        }
        mwc.g(objW);
        str = kh9Var.c;
        if (str == null) {
            return Boolean.TRUE;
        }
        Long l = kh9Var.d;
        if (l == null) {
            return Boolean.TRUE;
        }
        jLongValue = l.longValue();
        if (tb2Var == null) {
            return Boolean.TRUE;
        }
        o10Var.a = tb2Var;
        o10Var.b = kh9Var;
        o10Var.c = str;
        o10Var.e = jLongValue;
        o10Var.X = 1;
        objW = tb2Var.w(new dv0(str, jLongValue, i3), o10Var);
        if (objW != zh3Var) {
        }
        return zh3Var;
        e92Var = (e92) objW;
        Integer num = kh9Var.e;
        if (e92Var == e92.c && num != null) {
            final int iIntValue = num.intValue();
            o10Var.a = null;
            o10Var.b = null;
            o10Var.c = null;
            o10Var.d = e92Var;
            o10Var.e = jLongValue;
            o10Var.X = 2;
            tb2Var.getClass();
            Object objR = tb2Var.R(new Function1() { // from class: ma2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ybc ybcVar = (ybc) obj;
                    ybcVar.getClass();
                    Set set = f92.a;
                    j5a j5aVar = ybcVar.a;
                    j5aVar.getClass();
                    String str2 = str;
                    str2.getClass();
                    if (vb2.k(j5aVar, "INSERT INTO pushed_messages (room_id, seq, bubbles) VALUES (?, ?, ?)\nON CONFLICT (room_id, seq) DO UPDATE SET bubbles = excluded.bubbles", str2, Long.valueOf(jLongValue), Integer.valueOf(iIntValue)) > 0) {
                        ybcVar.b("pushed_messages", str2);
                    }
                    return iic.a;
                }
            }, o10Var);
            if (objR != zh3Var) {
                objR = iic.a;
            }
            if (objR != zh3Var) {
                e92Var2 = e92Var;
                e92Var = e92Var2;
            }
            return zh3Var;
        }
        return Boolean.valueOf(e92Var != e92.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if (r10 == r5) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
    
        if (r10 == r5) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(defpackage.qi0 r9, defpackage.kf3 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.p10
            if (r0 == 0) goto L13
            r0 = r10
            p10 r0 = (defpackage.p10) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            p10 r0 = new p10
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.b
            int r1 = r0.d
            r2 = 2
            r3 = 1
            r4 = 0
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L37
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.mwc.g(r10)
            goto L69
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r8)
            return r4
        L31:
            qi0 r9 = r0.a
            defpackage.mwc.g(r10)
            goto L55
        L37:
            defpackage.mwc.g(r10)
            if (r9 != 0) goto L3d
            goto L6c
        L3d:
            java.lang.String r10 = r9.d
            if (r10 == 0) goto L5a
            t00 r1 = new t00
            w10 r6 = r8.a
            r1.<init>(r6, r10, r4, r2)
            r0.a = r9
            r0.d = r3
            r6 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r10 = defpackage.sbf.g(r6, r1, r0)
            if (r10 != r5) goto L55
            goto L68
        L55:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            if (r10 == 0) goto L5a
            return r10
        L5a:
            java.lang.String r9 = r9.c
            if (r9 == 0) goto L6c
            r0.a = r4
            r0.d = r2
            java.lang.Object r10 = r8.a(r9, r0)
            if (r10 != r5) goto L69
        L68:
            return r5
        L69:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            return r10
        L6c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b00.c(qi0, kf3):java.lang.Object");
    }
}

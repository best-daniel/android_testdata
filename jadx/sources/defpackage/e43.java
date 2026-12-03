package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.Date;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.modules.a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e43 extends mv6 implements Function1 {
    public static final e43 A1;
    public static final e43 B1;
    public static final e43 C1;
    public static final e43 D1;
    public static final e43 E1;
    public static final e43 F1;
    public static final e43 G1;
    public static final e43 H1;
    public static final e43 I1;
    public static final e43 J1;
    public static final e43 K1;
    public static final e43 L1;
    public static final e43 M1;
    public static final e43 N1;
    public static final e43 O1;
    public static final e43 P1;
    public static final e43 Q1;
    public static final e43 R1;
    public static final e43 S1;
    public static final e43 X;
    public static final e43 Y;
    public static final e43 Z;
    public static final e43 b;
    public static final e43 c;
    public static final e43 d;
    public static final e43 e;
    public static final e43 f;
    public static final e43 g;
    public static final e43 y1;
    public static final e43 z1;
    public final /* synthetic */ int a;

    static {
        int i = 1;
        b = new e43(i, 0);
        c = new e43(i, 1);
        d = new e43(i, 2);
        e = new e43(i, 3);
        f = new e43(i, 4);
        g = new e43(i, 5);
        X = new e43(i, 6);
        Y = new e43(i, 7);
        Z = new e43(i, 8);
        y1 = new e43(i, 9);
        z1 = new e43(i, 10);
        A1 = new e43(i, 11);
        B1 = new e43(i, 12);
        C1 = new e43(i, 13);
        D1 = new e43(i, 14);
        E1 = new e43(i, 15);
        F1 = new e43(i, 16);
        G1 = new e43(i, 17);
        H1 = new e43(i, 18);
        I1 = new e43(i, 19);
        J1 = new e43(i, 20);
        K1 = new e43(i, 21);
        L1 = new e43(i, 22);
        M1 = new e43(i, 23);
        N1 = new e43(i, 24);
        O1 = new e43(i, 25);
        P1 = new e43(i, 26);
        Q1 = new e43(i, 27);
        R1 = new e43(i, 28);
        S1 = new e43(i, 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e43(int i, int i2) {
        super(i);
        this.a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0137 A[LOOP:0: B:67:0x0101->B:77:0x0137, LOOP_END] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                ((Number) obj).longValue();
                return iicVar;
            case 1:
                m43 m43Var = (m43) obj;
                lw6 lw6Var = m43Var instanceof lw6 ? (lw6) m43Var : null;
                if (lw6Var != null && lw6Var.e2) {
                    o86.b("Apply is called on deactivated node " + m43Var);
                }
                return iicVar;
            case 2:
                return Boolean.valueOf(!(((s08) obj) instanceof r43));
            case 3:
                return obj;
            case 4:
                float[] fArr = ((rr7) obj).a;
                return iicVar;
            case 5:
                float[] fArr2 = ((rr7) obj).a;
                return iicVar;
            case 6:
                return Boolean.valueOf(m17.b(obj));
            case 7:
                long j = ((icc) obj).a;
                return new ju(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            case 8:
                ju juVar = (ju) obj;
                return new icc(icf.a(juVar.a, juVar.b));
            case 9:
                return uhd.g(0.0f, 0.0f, null, 7);
            case 10:
                return cq4.c;
            case 11:
                return iicVar;
            case 12:
                return iicVar;
            case 13:
                return iicVar;
            case 14:
                hn6 hn6Var = (hn6) obj;
                hn6Var.getClass();
                hn6Var.c = true;
                return iicVar;
            case 15:
                hn6 hn6Var2 = (hn6) obj;
                hn6Var2.getClass();
                hn6Var2.c = true;
                hn6Var2.d = true;
                hn6Var2.e = true;
                hn6Var2.b = false;
                hn6Var2.f = true;
                a aVar = new a();
                a.a(aVar, yo9.a(Date.class), new ff3(new iq3()));
                hn6Var2.g = new z71(aVar.a, aVar.b, aVar.c, aVar.d, aVar.e, aVar.f);
                return iicVar;
            case 16:
                r09 r09Var = (r09) obj;
                if (r09Var.v()) {
                    nl7 nl7Var = r09Var.b;
                    if (!nl7Var.y1) {
                        Function1 function1C = r09Var.a.c();
                        q68 q68Var = nl7Var.B1;
                        if (function1C != null) {
                            nl7Var.s0(r09Var, 9223372034707292159L, 0L);
                            nl7Var.g = function1C;
                        } else if (q68Var != null) {
                            Object[] objArr = q68Var.c;
                            long[] jArr = q68Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i2 = 0;
                                while (true) {
                                    long j2 = jArr[i2];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                                        for (int i4 = 0; i4 < i3; i4++) {
                                            if ((255 & j2) < 128) {
                                                nl7Var.P0((r68) objArr[(i2 << 3) + i4]);
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i3 == 8) {
                                            if (i2 != length) {
                                                i2++;
                                            }
                                        }
                                    } else if (i2 != length) {
                                        i2++;
                                    }
                                }
                            }
                            q68Var.a();
                        }
                    }
                }
                return iicVar;
            case 17:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 18:
                ba8 ba8Var = (ba8) obj;
                ba8Var.getClass();
                ea8 ea8Var = ba8Var.b;
                if (ea8Var == null || ea8Var.y1 != ba8Var.f) {
                    return null;
                }
                return ea8Var;
            case 19:
                ba8 ba8Var2 = (ba8) obj;
                ba8Var2.getClass();
                ea8 ea8Var2 = ba8Var2.b;
                if (ea8Var2 == null || ea8Var2.y1 != ba8Var2.f) {
                    return null;
                }
                return ea8Var2;
            case 20:
                ba8 ba8Var3 = (ba8) obj;
                ba8Var3.getClass();
                return Integer.valueOf(ba8Var3.f);
            case 21:
                ba8 ba8Var4 = (ba8) obj;
                ba8Var4.getClass();
                return ba8Var4.b;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ba8 ba8Var5 = (ba8) obj;
                ba8Var5.getClass();
                if (!(ba8Var5 instanceof ea8)) {
                    return null;
                }
                ea8 ea8Var3 = (ea8) ba8Var5;
                return ea8Var3.i(ea8Var3.y1, ea8Var3, false, null);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return cq4.b(uhd.h(700, 0, null, 6), 2);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return cq4.c(uhd.h(700, 0, null, 6), 2);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((n98) obj).f;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                lp8 lp8Var = ((we8) obj).Z1;
                if (lp8Var != null) {
                    ((ri5) lp8Var).c();
                }
                return iicVar;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                we8 we8Var = (we8) obj;
                lw6 lw6Var2 = we8Var.C1;
                try {
                    if (we8Var.v()) {
                        we8Var.C1(true);
                        break;
                    }
                    return iicVar;
                } catch (Throwable th) {
                    lw6Var2.Z(th);
                    throw null;
                }
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                jh8 jh8Var = (jh8) obj;
                if (jh8Var.v()) {
                    jh8Var.a.r0();
                }
                return iicVar;
            default:
                lw6 lw6Var3 = (lw6) obj;
                if (lw6Var3.I()) {
                    lw6Var3.V(false);
                }
                return iicVar;
        }
    }
}

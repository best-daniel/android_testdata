package defpackage;

import androidx.compose.runtime.Composer;
import java.util.List;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c33 implements Function3 {
    public final /* synthetic */ int a;

    public /* synthetic */ c33(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        i30 i30Var = on7.d;
        i30 i30Var2 = on7.r;
        boolean z = true;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                fn fnVar = (fn) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((qc5) composer).g(fnVar) : ((qc5) composer).i(fnVar) ? 4 : 2;
                }
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                    qc5Var.Y();
                } else if (fnVar != null) {
                    qc5Var.e0(430066429);
                    xse.b(fnVar, null, m8b.c, re3.a, null, qc5Var, (iIntValue & 14) | 25008, 232);
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(430199729);
                    y68 y68Var = azc.a;
                    yv0.n(azc.b(qv2.c(0.06f, qv2.b), qv2.c(0.09f, qv2.e)), m8b.c, qc5Var, 48);
                    qc5Var.q(false);
                }
                return iicVar;
            case 1:
                ls7 ls7Var = (ls7) obj;
                fs7 fs7Var = (fs7) obj2;
                ls7Var.getClass();
                fs7Var.getClass();
                int iZ0 = ls7Var.z0(12.0f);
                int i2 = iZ0 * 2;
                p09 p09VarZ = fs7Var.z(dd3.i(i2, ((bd3) obj3).a, i2));
                return ls7Var.w(Math.max(0, p09VarZ.a - i2), Math.max(0, p09VarZ.b - i2), cn4.a, new xr1(iZ0, z ? 1 : 0, p09VarZ));
            case 2:
                ((Integer) obj3).intValue();
                ((String) obj).getClass();
                ((List) obj2).getClass();
                return iicVar;
            case 3:
                z80 z80Var = (z80) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                z80Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((qc5) composer2).g(z80Var) : ((qc5) composer2).i(z80Var) ? 4 : 2;
                }
                qc5 qc5Var2 = (qc5) composer2;
                if (qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    nf5.a(z80Var, qc5Var2, (iIntValue2 & 14) | 8);
                } else {
                    qc5Var2.Y();
                }
                return iicVar;
            case 4:
                z80 z80Var2 = (z80) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                z80Var2.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? ((qc5) composer3).g(z80Var2) : ((qc5) composer3).i(z80Var2) ? 4 : 2;
                }
                qc5 qc5Var3 = (qc5) composer3;
                if (qc5Var3.V(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    qye.a(z80Var2, qc5Var3, (iIntValue3 & 14) | 8);
                } else {
                    qc5Var3.Y();
                }
                return iicVar;
            case 5:
                z80 z80Var3 = (z80) obj;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                z80Var3.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= (iIntValue4 & 8) == 0 ? ((qc5) composer4).g(z80Var3) : ((qc5) composer4).i(z80Var3) ? 4 : 2;
                }
                qc5 qc5Var4 = (qc5) composer4;
                if (qc5Var4.V(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    cqf.a(z80Var3, qc5Var4, (iIntValue4 & 14) | 8);
                } else {
                    qc5Var4.Y();
                }
                return iicVar;
            case 6:
                z80 z80Var4 = (z80) obj;
                Composer composer5 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                z80Var4.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= (iIntValue5 & 8) == 0 ? ((qc5) composer5).g(z80Var4) : ((qc5) composer5).i(z80Var4) ? 4 : 2;
                }
                qc5 qc5Var5 = (qc5) composer5;
                if (qc5Var5.V(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    m2f.a(z80Var4, qc5Var5, (iIntValue5 & 14) | 8);
                } else {
                    qc5Var5.Y();
                }
                return iicVar;
            case 7:
                z80 z80Var5 = (z80) obj;
                Composer composer6 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                z80Var5.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= (iIntValue6 & 8) == 0 ? ((qc5) composer6).g(z80Var5) : ((qc5) composer6).i(z80Var5) ? 4 : 2;
                }
                qc5 qc5Var6 = (qc5) composer6;
                if (qc5Var6.V(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    bjf.b(z80Var5, qc5Var6, (iIntValue6 & 14) | 8);
                } else {
                    qc5Var6.Y();
                }
                return iicVar;
            case 8:
                z80 z80Var6 = (z80) obj;
                Composer composer7 = (Composer) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                z80Var6.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= (iIntValue7 & 8) == 0 ? ((qc5) composer7).g(z80Var6) : ((qc5) composer7).i(z80Var6) ? 4 : 2;
                }
                qc5 qc5Var7 = (qc5) composer7;
                if (qc5Var7.V(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    qpf.b(z80Var6, qc5Var7, (iIntValue7 & 14) | 8);
                } else {
                    qc5Var7.Y();
                }
                return iicVar;
            case 9:
                z80 z80Var7 = (z80) obj;
                Composer composer8 = (Composer) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                z80Var7.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= (iIntValue8 & 8) == 0 ? ((qc5) composer8).g(z80Var7) : ((qc5) composer8).i(z80Var7) ? 4 : 2;
                }
                qc5 qc5Var8 = (qc5) composer8;
                if (qc5Var8.V(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    nlf.a(z80Var7, qc5Var8, (iIntValue8 & 14) | 8);
                } else {
                    qc5Var8.Y();
                }
                return iicVar;
            case 10:
                z80 z80Var8 = (z80) obj;
                Composer composer9 = (Composer) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                z80Var8.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= (iIntValue9 & 8) == 0 ? ((qc5) composer9).g(z80Var8) : ((qc5) composer9).i(z80Var8) ? 4 : 2;
                }
                qc5 qc5Var9 = (qc5) composer9;
                if (qc5Var9.V(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    oye.a(z80Var8, qc5Var9, (iIntValue9 & 14) | 8);
                } else {
                    qc5Var9.Y();
                }
                return iicVar;
            case 11:
                z80 z80Var9 = (z80) obj;
                Composer composer10 = (Composer) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                z80Var9.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= (iIntValue10 & 8) == 0 ? ((qc5) composer10).g(z80Var9) : ((qc5) composer10).i(z80Var9) ? 4 : 2;
                }
                qc5 qc5Var10 = (qc5) composer10;
                if (qc5Var10.V(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    hrd.b(z80Var9, qc5Var10, (iIntValue10 & 14) | 8);
                } else {
                    qc5Var10.Y();
                }
                return iicVar;
            case 12:
                Composer composer11 = (Composer) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((wy0) obj).getClass();
                qc5 qc5Var11 = (qc5) composer11;
                if (!qc5Var11.V(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    qc5Var11.Y();
                }
                return iicVar;
            case 13:
                bb5 bb5Var = (bb5) obj;
                Composer composer12 = (Composer) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= ((qc5) composer12).i(bb5Var) ? 4 : 2;
                }
                qc5 qc5Var12 = (qc5) composer12;
                if (qc5Var12.V(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    bb5Var.invoke(qc5Var12, Integer.valueOf(iIntValue12 & 14));
                } else {
                    qc5Var12.Y();
                }
                return iicVar;
            case 14:
                bb5 bb5Var2 = (bb5) obj;
                Composer composer13 = (Composer) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= ((qc5) composer13).i(bb5Var2) ? 4 : 2;
                }
                qc5 qc5Var13 = (qc5) composer13;
                if (qc5Var13.V(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    bb5Var2.invoke(qc5Var13, Integer.valueOf(iIntValue13 & 14));
                } else {
                    qc5Var13.Y();
                }
                return iicVar;
            case 15:
                Composer composer14 = (Composer) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((a2a) obj).getClass();
                qc5 qc5Var14 = (qc5) composer14;
                if (qc5Var14.V(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    c5c.d(on7.s.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var14, 0, 0, 262142);
                } else {
                    qc5Var14.Y();
                }
                return iicVar;
            case 16:
                Composer composer15 = (Composer) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((a2a) obj).getClass();
                qc5 qc5Var15 = (qc5) composer15;
                if (qc5Var15.V(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    c5c.d(i30Var2.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var15, 0, 0, 262142);
                } else {
                    qc5Var15.Y();
                }
                return iicVar;
            case 17:
                Composer composer16 = (Composer) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((a2a) obj).getClass();
                qc5 qc5Var16 = (qc5) composer16;
                if (qc5Var16.V(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    c5c.d(i30Var.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var16, 0, 0, 262142);
                } else {
                    qc5Var16.Y();
                }
                return iicVar;
            case 18:
                z80 z80Var10 = (z80) obj;
                Composer composer17 = (Composer) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                z80Var10.getClass();
                if ((iIntValue17 & 6) == 0) {
                    iIntValue17 |= (iIntValue17 & 8) == 0 ? ((qc5) composer17).g(z80Var10) : ((qc5) composer17).i(z80Var10) ? 4 : 2;
                }
                qc5 qc5Var17 = (qc5) composer17;
                if (qc5Var17.V(iIntValue17 & 1, (iIntValue17 & 19) != 18)) {
                    vh2.a(z80Var10, qc5Var17, (iIntValue17 & 14) | 8);
                } else {
                    qc5Var17.Y();
                }
                return iicVar;
            case 19:
                z80 z80Var11 = (z80) obj;
                Composer composer18 = (Composer) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                z80Var11.getClass();
                if ((iIntValue18 & 6) == 0) {
                    iIntValue18 |= (iIntValue18 & 8) == 0 ? ((qc5) composer18).g(z80Var11) : ((qc5) composer18).i(z80Var11) ? 4 : 2;
                }
                qc5 qc5Var18 = (qc5) composer18;
                if (qc5Var18.V(iIntValue18 & 1, (iIntValue18 & 19) != 18)) {
                    x9f.a(z80Var11, qc5Var18, (iIntValue18 & 14) | 8);
                } else {
                    qc5Var18.Y();
                }
                return iicVar;
            case 20:
                z80 z80Var12 = (z80) obj;
                Composer composer19 = (Composer) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                z80Var12.getClass();
                if ((iIntValue19 & 6) == 0) {
                    iIntValue19 |= (iIntValue19 & 8) == 0 ? ((qc5) composer19).g(z80Var12) : ((qc5) composer19).i(z80Var12) ? 4 : 2;
                }
                qc5 qc5Var19 = (qc5) composer19;
                if (qc5Var19.V(iIntValue19 & 1, (iIntValue19 & 19) != 18)) {
                    tob.a(z80Var12, qc5Var19, (iIntValue19 & 14) | 8);
                } else {
                    qc5Var19.Y();
                }
                return iicVar;
            case 21:
                Composer composer20 = (Composer) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((a2a) obj).getClass();
                qc5 qc5Var20 = (qc5) composer20;
                if (qc5Var20.V(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    c5c.d(i30Var2.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var20, 0, 0, 262142);
                } else {
                    qc5Var20.Y();
                }
                return iicVar;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                Composer composer21 = (Composer) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((a2a) obj).getClass();
                qc5 qc5Var21 = (qc5) composer21;
                if (qc5Var21.V(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    c5c.d(i30Var2.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var21, 0, 0, 262142);
                } else {
                    qc5Var21.Y();
                }
                return iicVar;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                Composer composer22 = (Composer) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((a2a) obj).getClass();
                qc5 qc5Var22 = (qc5) composer22;
                if (qc5Var22.V(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    c5c.d(i30Var2.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var22, 0, 0, 262142);
                } else {
                    qc5Var22.Y();
                }
                return iicVar;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                Composer composer23 = (Composer) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                ((a2a) obj).getClass();
                qc5 qc5Var23 = (qc5) composer23;
                if (qc5Var23.V(iIntValue23 & 1, (iIntValue23 & 17) != 16)) {
                    c5c.d(ou6.X.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var23, 0, 0, 262142);
                } else {
                    qc5Var23.Y();
                }
                return iicVar;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                Composer composer24 = (Composer) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                ((a2a) obj).getClass();
                qc5 qc5Var24 = (qc5) composer24;
                if (qc5Var24.V(iIntValue24 & 1, (iIntValue24 & 17) != 16)) {
                    c5c.d(i30Var.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var24, 0, 0, 262142);
                } else {
                    qc5Var24.Y();
                }
                return iicVar;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                ye3 ye3Var = (ye3) obj;
                Composer composer25 = (Composer) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                if ((iIntValue25 & 6) == 0) {
                    iIntValue25 |= ((qc5) composer25).g(ye3Var) ? 4 : 2;
                }
                qc5 qc5Var25 = (qc5) composer25;
                if (qc5Var25.V(iIntValue25 & 1, (iIntValue25 & 19) != 18)) {
                    my0.a(dmd.b(m8b.f(m8b.d(xbf.j(r08.b, 0.0f, af3.g, 1), 1.0f), af3.f), ye3Var.c, cjf.a), qc5Var25, 0);
                } else {
                    qc5Var25.Y();
                }
                return iicVar;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                z80 z80Var13 = (z80) obj;
                int iIntValue26 = ((Integer) obj3).intValue();
                z80Var13.getClass();
                oba.a(z80Var13, (Composer) obj2, iIntValue26 & 14);
                return iicVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                z80 z80Var14 = (z80) obj;
                int iIntValue27 = ((Integer) obj3).intValue();
                z80Var14.getClass();
                rsf.a(z80Var14, (Composer) obj2, iIntValue27 & 14);
                return iicVar;
            default:
                z80 z80Var15 = (z80) obj;
                int iIntValue28 = ((Integer) obj3).intValue();
                z80Var15.getClass();
                ljb.b(z80Var15, (Composer) obj2, iIntValue28 & 14);
                return iicVar;
        }
    }
}

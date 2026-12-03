package defpackage;

import android.graphics.RectF;
import android.view.Window;
import android.view.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eo implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eo(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        boolean zI;
        w28 w28Var;
        int i = this.a;
        CancellationException cancellationExceptionA = null;
        iic iicVar = iic.a;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                fn9 fn9VarF = to3.f((RectF) obj);
                fn9 fn9VarF2 = to3.f((RectF) obj2);
                switch (((g8a) obj3).a) {
                    case 12:
                        zI = fn9VarF.i(fn9VarF2);
                        break;
                    default:
                        zI = fn9VarF2.a(fn9VarF.d());
                        break;
                }
                return Boolean.valueOf(zI);
            case 1:
                ea0 ea0Var = (ea0) obj3;
                String str = (String) obj;
                File file = (File) obj2;
                str.getClass();
                file.getClass();
                long length = file.length();
                if (length > 0) {
                    ea0Var.d.put(str, Long.valueOf(length));
                }
                o26 o26Var = ea0Var.a;
                ((File) o26Var.b).mkdirs();
                File fileL = o26Var.l(str);
                fileL.delete();
                try {
                    sz4.g(file, fileL);
                    break;
                } catch (Throwable unused) {
                }
                ea0Var.a();
                return iicVar;
            case 2:
                ((Integer) obj2).getClass();
                da6.a((ma5) obj3, (Composer) obj, bc3.h(1));
                return iicVar;
            case 3:
                ((Integer) obj2).getClass();
                da6.b((Window) obj3, (Composer) obj, bc3.h(1));
                return iicVar;
            case 4:
                i70 i70Var = (i70) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wsd.a(i70Var.d, (WindowInsets) ((tbb) i70Var.a).getValue(), qc5Var, 8);
                } else {
                    qc5Var.Y();
                }
                return iicVar;
            case 5:
                Long l = (Long) obj2;
                if (nta.a((mta) obj3, l.longValue())) {
                    return l;
                }
                return null;
            case 6:
                wyb wybVar = (wyb) obj3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    c5c.d(wybVar.a, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var2, 0, 0, 262142);
                } else {
                    qc5Var2.Y();
                }
                return iicVar;
            case 7:
                ll1 ll1Var = (ll1) obj3;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                qc5 qc5Var3 = (qc5) composer3;
                if (qc5Var3.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    pd6.f(ll1Var.b, null, null, qc5Var3, 0, 6);
                } else {
                    qc5Var3.Y();
                }
                return iicVar;
            case 8:
                r28 r28Var = (r28) ((y28) obj3).a.get("chat-card-answer");
                if (r28Var == null || (w28Var = (w28) r28Var.b.get("morph")) == null) {
                    return uhd.h(420, 0, new uk3(0.4f, 0.0f, 0.2f, 1.0f), 2);
                }
                uk3 uk3Var = t18.a;
                return t18.b(w28Var, null, 3);
            case 9:
                ((Integer) obj2).getClass();
                ((ou1) obj3).a((Composer) obj, bc3.h(1));
                return iicVar;
            case 10:
                g9c g9cVar = (g9c) obj3;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                qc5 qc5Var4 = (qc5) composer4;
                if (qc5Var4.V(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    Modifier modifierL = m8b.l(r08.b, 36.0f);
                    y68 y68Var = azc.a;
                    sv1.c("", g9cVar, modifierL, new qv2(azc.b(tcf.d(4290361785L), tcf.d(4285297278L))), qc5Var4, 390, 0);
                } else {
                    qc5Var4.Y();
                }
                return iicVar;
            case 11:
                return q8f.m((w28) obj3);
            case 12:
                id0 id0Var = (id0) obj3;
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                qc5 qc5Var5 = (qc5) composer5;
                if (qc5Var5.V(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    sxd.e(id0Var.e(), qc5Var5, 0);
                } else {
                    qc5Var5.Y();
                }
                return iicVar;
            case 13:
                yg2 yg2Var = (yg2) obj3;
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                qc5 qc5Var6 = (qc5) composer6;
                if (qc5Var6.V(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    c5c.d(d7f.g(yg2Var.a, yg2Var.b), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, qc5Var6, 0, 0, 262142);
                } else {
                    qc5Var6.Y();
                }
                return iicVar;
            case 14:
                ((Integer) obj2).getClass();
                ((sk2) obj3).a((Composer) obj, bc3.h(1));
                return iicVar;
            case 15:
                ((Integer) obj2).getClass();
                ((tk2) obj3).a((Composer) obj, bc3.h(1));
                return iicVar;
            case 16:
                ((Integer) obj2).getClass();
                ((uk2) obj3).a((Composer) obj, bc3.h(1));
                return iicVar;
            case 17:
                dm2 dm2Var = (dm2) obj3;
                String str2 = (String) obj;
                str2.getClass();
                dm2Var.d.b();
                return (wx3) dm2Var.a.q.invoke(str2, (zn2) obj2);
            case 18:
                String str3 = (String) obj;
                List list = (List) obj2;
                str3.getClass();
                list.getClass();
                ((dt0) obj3).h(str3, tn6.c(jv2.V(list, ", ", null, null, null, 62)), null);
                return iicVar;
            case 19:
                bn1 bn1Var = (bn1) obj3;
                ((Integer) obj).getClass();
                if (obj2 instanceof a43) {
                    a43 a43Var = (a43) obj2;
                    r68 r68Var = (r68) bn1Var.h;
                    if (r68Var == null) {
                        r68 r68Var2 = taa.a;
                        r68Var = new r68();
                        bn1Var.h = r68Var;
                    }
                    r68Var.k(a43Var);
                    ((d78) bn1Var.f).b(a43Var);
                }
                if (obj2 instanceof uc5) {
                    bn1Var.f((uc5) obj2);
                }
                if (obj2 instanceof sm9) {
                    ((sm9) obj2).c();
                }
                return iicVar;
            case 20:
                ((Integer) obj2).getClass();
                zve.a((o90) obj3, (Composer) obj, bc3.h(1));
                return iicVar;
            case 21:
                ((Integer) obj2).getClass();
                xjf.d((l3c) obj3, (Composer) obj, bc3.h(1));
                return iicVar;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ((Integer) obj2).getClass();
                qc5 qc5Var7 = (qc5) ((Composer) obj);
                qc5Var7.e0(666084174);
                String str4 = ((x1c) obj3).b;
                qc5Var7.q(false);
                return str4;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                mz3 mz3Var = (mz3) obj3;
                String str5 = (String) obj;
                String str6 = (String) obj2;
                str5.getClass();
                str6.getClass();
                wye.e(mz3Var.c, null, null, new s8(mz3Var, str5, str6, (jf3) null, 18), 3);
                return iicVar;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                String str7 = (String) obj;
                String str8 = (String) obj2;
                str7.getClass();
                str8.getClass();
                ((r04) obj3).f.k("ui_definitions_fallback", jq7.g(new lr8("reason", tn6.c("entry_compile_failed")), new lr8("entry", tn6.c(str7)), new lr8("error", tn6.c(str8))));
                return iicVar;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ((zd4) obj3).e.m(fFloatValue);
                return iicVar;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                xx3 xx3Var = (xx3) obj3;
                Throwable th = (Throwable) obj2;
                if (th != null) {
                    cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
                    if (cancellationExceptionA == null) {
                        cancellationExceptionA = mqf.a("CompletableFuture was completed exceptionally", th);
                    }
                }
                xx3Var.cancel(cancellationExceptionA);
                return iicVar;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                qc5 qc5Var8 = (qc5) composer7;
                if (qc5Var8.V(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    throw null;
                }
                qc5Var8.Y();
                return iicVar;
            default:
                ((Integer) obj2).getClass();
                fld.e((ma) obj3, (Composer) obj, bc3.h(1));
                return iicVar;
        }
    }

    public /* synthetic */ eo(Object obj, int i, int i2) {
        this.a = i2;
        this.b = obj;
    }
}

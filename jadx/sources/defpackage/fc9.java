package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.Log;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesSave.RecoveryCodesSaveScreenKt;
import com.stytch.sdk.ui.b2b.screens.ssoDiscoveryFallback.SSODiscoveryFallbackScreenKt;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.b2c.screens.SetPasswordScreen;
import com.stytch.sdk.ui.b2c.screens.SetPasswordScreenViewModel;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fc9 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fc9(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    @Override // defpackage.ma5
    public final Object invoke() {
        ma5 ma5Var;
        RectF rectF;
        String strG;
        b bVarA;
        String str;
        int i;
        Double dH;
        int i2 = this.a;
        int i3 = 10;
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        byteArray = null;
        byteArray = null;
        iic iicVar = iic.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                Bitmap bitmap = (Bitmap) obj3;
                yb9 yb9Var = (yb9) obj2;
                Function1 function1 = (Function1) obj;
                if (bitmap != null && (ma5Var = yb9Var.a) != null && (rectF = (RectF) ma5Var.invoke()) != null) {
                    if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                        float fMin = Math.min(1.0f, 1024.0f / Math.max(rectF.width(), rectF.height()));
                        int iO = qr7.o(rectF.width() * fMin);
                        int iO2 = qr7.o(rectF.height() * fMin);
                        if (iO > 0 && iO2 > 0) {
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iO, iO2, Bitmap.Config.ARGB_8888);
                            bitmapCreateBitmap.getClass();
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            canvas.drawColor(-16777216);
                            canvas.translate((-rectF.left) * fMin, (-rectF.top) * fMin);
                            canvas.scale(fMin, fMin);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(2));
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            boolean zCompress = bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream);
                            bitmapCreateBitmap.recycle();
                            if (zCompress) {
                                byteArray = byteArrayOutputStream.toByteArray();
                            }
                        }
                    }
                    if (byteArray != null) {
                        function1.invoke(byteArray);
                    }
                }
                return iicVar;
            case 1:
                return RecoveryCodesSaveScreenKt.RecoveryCodesSaveScreenComposable$lambda$16$lambda$13$lambda$10$lambda$9((Context) obj3, (Intent) obj2, (y68) obj);
            case 2:
                bs9 bs9Var = (bs9) obj3;
                bs9Var.f = ((mo9) obj2).a;
                ((tbb) bs9Var.e).setValue((ArrayList) obj);
                return iicVar;
            case 3:
                Set set = (Set) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = new ArrayList(kv2.d(arrayList, 10));
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj4 = arrayList.get(i4);
                    i4++;
                    arrayList2.add(((c5b) obj4).a);
                }
                set.retainAll(jv2.A0(arrayList2));
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj5 = arrayList.get(i5);
                        i5++;
                        if (((c5b) obj5).a.equals(str2)) {
                            set.add(str2);
                        }
                    }
                }
                return iicVar;
            case 4:
                yk1 yk1Var = (yk1) obj3;
                String str3 = ((fha) obj2).a;
                yk1Var.getClass();
                str3.getClass();
                ov2.C(yk1Var.a, new ty(str3, i3));
                yk1Var.b.remove(str3);
                oe9.q((obb) ((q58) obj), 1);
                return iicVar;
            case 5:
                return SSODiscoveryFallbackScreenKt.SSODiscoveryFallbackScreenComposable$lambda$12$lambda$9$lambda$8((Function1) obj, (Activity) obj3, (String) obj2);
            case 6:
                exa exaVar = (exa) obj2;
                j5a j5aVar = (j5a) obj;
                for (ewa ewaVar : (List) obj3) {
                    List list = exa.k;
                    exaVar.getClass();
                    if (ewaVar instanceof dwa) {
                        p5a p5aVarT0 = j5aVar.t0("INSERT OR REPLACE INTO documents (key, kind, etag, validated_at, shown_until, stale, bytes) VALUES (?, ?, ?, ?, ?, ?, ?)");
                        try {
                            p5aVarT0.v(1, ((dwa) ewaVar).a);
                            p5aVarT0.v(2, ((dwa) ewaVar).b);
                            p5aVarT0.v(3, ((dwa) ewaVar).c);
                            p5aVarT0.m(4, ((dwa) ewaVar).e);
                            Double d = ((dwa) ewaVar).f;
                            if (d == null) {
                                p5aVarT0.X(5);
                            } else {
                                p5aVarT0.m(5, d.doubleValue());
                            }
                            p5aVarT0.y(6, ((dwa) ewaVar).g ? 1L : 0L);
                            p5aVarT0.y(7, ((dwa) ewaVar).d.length);
                            p5aVarT0.p0();
                            u0e.i(p5aVarT0, null);
                            p5a p5aVarT1 = j5aVar.t0("INSERT OR REPLACE INTO bodies (key, body) VALUES (?, ?)");
                            try {
                                p5aVarT1.v(1, ((dwa) ewaVar).a);
                                p5aVarT1.Q(((dwa) ewaVar).d, 2);
                                p5aVarT1.p0();
                                u0e.i(p5aVarT1, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    u0e.i(p5aVarT1, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                u0e.i(p5aVarT0, th3);
                                throw th4;
                            }
                        }
                    } else if (ewaVar instanceof bwa) {
                        p5a p5aVarT2 = j5aVar.t0("UPDATE documents SET validated_at = ?, shown_until = ?, stale = ? WHERE key = ?");
                        try {
                            p5aVarT2.m(1, ((bwa) ewaVar).b);
                            Double d2 = ((bwa) ewaVar).c;
                            if (d2 == null) {
                                p5aVarT2.X(2);
                            } else {
                                p5aVarT2.m(2, d2.doubleValue());
                            }
                            p5aVarT2.y(3, ((bwa) ewaVar).d ? 1L : 0L);
                            p5aVarT2.v(4, ((bwa) ewaVar).a);
                            p5aVarT2.p0();
                            u0e.i(p5aVarT2, null);
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                u0e.i(p5aVarT2, th5);
                                throw th6;
                            }
                        }
                    } else if (ewaVar instanceof awa) {
                        Iterator it = kv2.n("documents", "bodies").iterator();
                        while (it.hasNext()) {
                            p5a p5aVarT3 = j5aVar.t0("DELETE FROM " + ((String) it.next()) + " WHERE key = ?");
                            try {
                                p5aVarT3.v(1, ((awa) ewaVar).a);
                                p5aVarT3.p0();
                                u0e.i(p5aVarT3, null);
                            } catch (Throwable th7) {
                                try {
                                    throw th7;
                                } catch (Throwable th8) {
                                    u0e.i(p5aVarT3, th7);
                                    throw th8;
                                }
                            }
                        }
                    } else {
                        if (!(ewaVar instanceof cwa)) {
                            x21.d();
                            return null;
                        }
                        p5a p5aVarT4 = j5aVar.t0("UPDATE documents SET stale = 1 WHERE kind IN (" + jv2.V(((cwa) ewaVar).a, ", ", null, null, new foa(13), 30) + ")");
                        try {
                            int i6 = 0;
                            for (Object obj6 : ((cwa) ewaVar).a) {
                                int i7 = i6 + 1;
                                if (i6 < 0) {
                                    kv2.s();
                                    throw null;
                                }
                                p5aVarT4.v(i7, (String) obj6);
                                i6 = i7;
                            }
                            p5aVarT4.p0();
                            u0e.i(p5aVarT4, null);
                        } catch (Throwable th9) {
                            try {
                                throw th9;
                            } catch (Throwable th10) {
                                u0e.i(p5aVarT4, th9);
                                throw th10;
                            }
                        }
                    }
                }
                return iicVar;
            case 7:
                return SetPasswordScreen.Content$lambda$5$lambda$4((SetPasswordScreenViewModel) obj3, (SetPasswordScreen) obj2, (StytchProductConfig) obj);
            case 8:
                by4 by4Var = (by4) obj3;
                iz2 iz2Var = (iz2) obj2;
                v45 v45Var = (v45) obj;
                by4Var.u.invoke();
                if (iz2Var == null || by4Var.n) {
                    ((z45) v45Var).b(false);
                }
                return iicVar;
            case 9:
                Function1 function2 = (Function1) obj;
                cg7 cg7Var = (cg7) obj3;
                y68 y68Var = (y68) obj2;
                if (cg7Var == null || (bVarA = cg7Var.a()) == null || (strG = sd6.g(bVarA)) == null) {
                    strG = "";
                }
                String str4 = (String) ((lr8) function2.invoke(strG)).a;
                int length = str4.length();
                y68Var.setValue(new t3c(str4, faf.d(length, length), 4));
                return iicVar;
            case 10:
                r28 r28Var = (r28) obj2;
                ol5 ol5Var = (ol5) obj;
                if (!rg6.d((Boolean) ((x23) obj3).a, Boolean.FALSE) && r28Var != null && (str = r28Var.d) != null) {
                    ol5Var.b(str);
                }
                return iicVar;
            case 11:
                vxa vxaVar = (vxa) obj3;
                le1 le1Var = (le1) obj2;
                mi5 mi5Var = (mi5) obj;
                txa txaVar = ((sxa) vxaVar.e.getValue()).c() ? (txa) vxaVar.f.getValue() : null;
                if (txaVar != null) {
                    int i8 = txaVar.h;
                    if (i8 == 1) {
                        i = 1;
                    } else if (i8 == 0) {
                        i = 0;
                    } else {
                        if (i8 == 0 || i8 == 1) {
                            Log.e("CXCP", "Custom operating mode " + i8 + " conflicts with standard modes");
                            oq3.n("kotlin.Unit");
                            return null;
                        }
                        i = i8;
                    }
                } else {
                    i = 0;
                }
                return le1Var.a(i, txaVar, false, mi5Var, null, (Map) vxaVar.c.getValue(), (Map) vxaVar.d.getValue());
            case 12:
                x23 x23Var = (x23) obj3;
                dt0 dt0Var = (dt0) obj;
                fpd.c(dt0Var, (String) x23Var.d, ((String) obj2) == null);
                fpd.c(dt0Var, (String) x23Var.c, false);
                return iicVar;
            case 13:
                x23 x23Var2 = (x23) obj3;
                dt0 dt0Var2 = (dt0) obj;
                if (((Boolean) ((y68) obj2).getValue()).booleanValue()) {
                    fpd.c(dt0Var2, (String) x23Var2.c, true);
                }
                return iicVar;
            default:
                ma5 ma5Var2 = (ma5) obj;
                double dDoubleValue = ((Number) ((ma5) obj3).invoke()).doubleValue();
                snc sncVar = (snc) ((tbb) ((tnc) obj2).c).getValue();
                if (sncVar != null) {
                    double dDoubleValue2 = ((Number) ma5Var2.invoke()).doubleValue();
                    double dDoubleValue3 = dDoubleValue + dDoubleValue2;
                    b bVarA2 = sncVar.a(tn6.b(Double.valueOf(dDoubleValue3)));
                    d dVar = bVarA2 instanceof d ? (d) bVarA2 : null;
                    if (dVar != null && (dH = yob.h(dVar.a())) != null) {
                        dDoubleValue3 = dH.doubleValue();
                    }
                    dDoubleValue = dDoubleValue3 - dDoubleValue2;
                }
                return Double.valueOf(dDoubleValue);
        }
    }

    public /* synthetic */ fc9(Function1 function1, Object obj, Object obj2, int i) {
        this.a = i;
        this.d = function1;
        this.b = obj;
        this.c = obj2;
    }
}

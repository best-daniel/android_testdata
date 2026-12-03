package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.stytch.sdk.ui.shared.utils.StringResourceStyler;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gdf {
    public static final void a(boolean z, ma5 ma5Var, z23 z23Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-777370983);
        if ((i & 6) == 0) {
            i2 = (qc5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(ma5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(z23Var) ? 256 : 128;
        }
        int i3 = i2;
        if (qc5Var.V(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objS = qc5Var.S();
            if (z2 || objS == s43.a) {
                objS = new ho0(z, ma5Var, 12);
                qc5Var.o0(objS);
            }
            Modifier modifierF = ppb.f(sta.b(r08.b, true, (Function1) objS), pn5.b, z, true, null, 0.0d, null, null, false, ma5Var, 480);
            js7 js7VarC = my0.c(mm5.e, false);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, modifierF);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, js7VarC);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF2);
            hh3.u((i3 >> 6) & 14, z23Var, qc5Var, true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new qp(z, ma5Var, z23Var, i);
        }
    }

    public static final void b(Modifier modifier, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1175168124);
        if (qc5Var.V(i & 1, (i & 3) != 2)) {
            p24 p24Var = (p24) qc5Var.k(h63.h);
            Modifier modifierG = w2f.g(modifier, 0.0f, 0.0f, null, 458751);
            boolean zG = qc5Var.g(p24Var);
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                objS = new c08(p24Var, 17);
                qc5Var.o0(objS);
            }
            u2f.a(modifierG, (Function1) objS, qc5Var, 0);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new cs5(modifier, i, 9);
        }
    }

    public static final void c(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1276923866);
        if (qc5Var.V(i & 1, i != 0)) {
            tc9.a(m8b.l(r08.b, 20.0f), qv2.e, 2.5f, qv2.i, 0, 0.0f, qc5Var, 3510, 48);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new uj3(i, 25);
        }
    }

    public static final void d(final Bitmap bitmap, final yb9 yb9Var, final long j, final float f, final float f2, Composer composer, final int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1538293720);
        int i2 = 16;
        int i3 = i | (qc5Var.i(bitmap) ? 4 : 2) | (qc5Var.i(yb9Var) ? 32 : 16) | (qc5Var.f(j) ? 256 : 128) | (qc5Var.d(f) ? 2048 : 1024) | (qc5Var.d(f2) ? 16384 : 8192);
        if (qc5Var.V(i3 & 1, (i3 & 9363) != 9362)) {
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = xze.n(qc5Var);
                qc5Var.o0(objS);
            }
            xh3 xh3Var = (xh3) objS;
            boolean zG = ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | qc5Var.g(bitmap) | ((i3 & 57344) == 16384);
            Object objS2 = qc5Var.S();
            if (zG || objS2 == j48Var) {
                ec9 ec9Var = new ec9(bitmap, j, f, f2);
                qc5Var.o0(ec9Var);
                objS2 = ec9Var;
            }
            ec9 ec9Var2 = (ec9) objS2;
            boolean zG2 = qc5Var.g(ec9Var2);
            Object objS3 = qc5Var.S();
            if (zG2 || objS3 == j48Var) {
                objS3 = new nd6(ec9Var2, i2);
                qc5Var.o0(objS3);
            }
            yb9Var.a = (ma5) objS3;
            Object objS4 = qc5Var.S();
            if (objS4 == j48Var) {
                objS4 = new Paint(2);
                qc5Var.o0(objS4);
            }
            Paint paint = (Paint) objS4;
            uz4 uz4Var = m8b.c;
            boolean zG3 = qc5Var.g(ec9Var2) | qc5Var.i(xh3Var);
            Object objS5 = qc5Var.S();
            if (zG3 || objS5 == j48Var) {
                objS5 = new ry1(5, ec9Var2, xh3Var);
                qc5Var.o0(objS5);
            }
            Modifier modifierA = wtb.a(uz4Var, ec9Var2, (PointerInputEventHandler) objS5);
            boolean zG4 = qc5Var.g(ec9Var2) | qc5Var.i(bitmap) | qc5Var.i(paint);
            Object objS6 = qc5Var.S();
            if (zG4 || objS6 == j48Var) {
                objS6 = new fc4(14, ec9Var2, bitmap, paint);
                qc5Var.o0(objS6);
            }
            u2f.a(modifierA, (Function1) objS6, qc5Var, 0);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5(bitmap, yb9Var, j, f, f2, i) { // from class: gc9
                public final /* synthetic */ Bitmap a;
                public final /* synthetic */ yb9 b;
                public final /* synthetic */ long c;
                public final /* synthetic */ float d;
                public final /* synthetic */ float e;

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(1);
                    gdf.d(this.a, this.b, this.c, this.d, this.e, (Composer) obj, iH);
                    return iic.a;
                }
            };
        }
    }

    public static final void e(Bitmap bitmap, boolean z, ma5 ma5Var, Function1 function1, Composer composer, int i) {
        ma5 ma5Var2;
        f63 f63Var;
        yb9 yb9Var;
        uz4 uz4Var;
        ma5Var.getClass();
        function1.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1702979792);
        int i2 = i | (qc5Var.i(bitmap) ? 4 : 2) | (qc5Var.h(z) ? 32 : 16) | (qc5Var.i(ma5Var) ? 256 : 128) | (qc5Var.i(function1) ? 2048 : 1024);
        if (qc5Var.V(i2 & 1, (i2 & 1171) != 1170)) {
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new yb9();
                qc5Var.o0(objS);
            }
            yb9 yb9Var2 = (yb9) objS;
            uz4 uz4Var2 = m8b.c;
            Modifier modifierE = xof.e(dmd.b(uz4Var2, qv2.b, cjf.a), xof.a);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierE);
            m43.r.getClass();
            f63 f63Var2 = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var2);
            } else {
                qc5Var.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var, iw2VarA);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var, e43Var);
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var, modifierF);
            r08 r08Var = r08.b;
            Modifier modifierF2 = m8b.f(m8b.d(r08Var, 1.0f), 72.0f);
            fs0 fs0Var = mm5.e;
            js7 js7VarC = my0.c(fs0Var, false);
            int iHashCode2 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF3 = gjf.f(qc5Var, modifierF2);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var2);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, js7VarC);
            bjf.j(nrVar2, qc5Var, gx8VarM2);
            ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF3);
            yue.b("Move and scale", null, g(18.0d, 500.0d, qc5Var), null, 0, false, 0, 0, null, qc5Var, 6, 1018);
            qc5Var.q(true);
            Modifier modifierE2 = m8b.d(r08Var, 1.0f).e(new bx6(1.0f, true));
            js7 js7VarC2 = my0.c(fs0Var, false);
            int iHashCode3 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM3 = qc5Var.m();
            Modifier modifierF4 = gjf.f(qc5Var, modifierE2);
            qc5Var.i0();
            if (qc5Var.S) {
                f63Var = f63Var2;
                qc5Var.l(f63Var);
            } else {
                f63Var = f63Var2;
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, js7VarC2);
            bjf.j(nrVar2, qc5Var, gx8VarM3);
            ih1.o(iHashCode3, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF4);
            if (bitmap != null) {
                qc5Var.e0(-316404309);
                yb9Var = yb9Var2;
                uz4Var = uz4Var2;
                f(bitmap, yb9Var, uz4Var, qc5Var, (i2 & 14) | 384);
                qc5Var.q(false);
            } else {
                yb9Var = yb9Var2;
                uz4Var = uz4Var2;
                qc5Var.e0(-316285114);
                c(qc5Var, 0);
                qc5Var.q(false);
            }
            b(uz4Var, qc5Var, 6);
            qc5Var.q(true);
            Modifier modifierK = xbf.k(m8b.d(r08Var, 1.0f), 16.0f, 14.0f, 16.0f, 24.0f);
            z1a z1aVarA = y1a.a(kjd.a, mm5.y1, qc5Var, 48);
            int iHashCode4 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM4 = qc5Var.m();
            Modifier modifierF5 = gjf.f(qc5Var, modifierK);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar, qc5Var, z1aVarA);
            bjf.j(nrVar2, qc5Var, gx8VarM4);
            ih1.o(iHashCode4, qc5Var, nrVar3, qc5Var, e43Var);
            bjf.j(nrVar4, qc5Var, modifierF5);
            ma5Var2 = ma5Var;
            a(!z, ma5Var2, ove.a, qc5Var, ((i2 >> 3) & 112) | 384);
            i1f.a(qc5Var, new bx6(1.0f, true));
            boolean z2 = (bitmap == null || z) ? false : true;
            boolean zI = qc5Var.i(bitmap) | qc5Var.i(yb9Var) | ((i2 & 7168) == 2048);
            Object objS2 = qc5Var.S();
            if (zI || objS2 == j48Var) {
                objS2 = new fc9(0, bitmap, yb9Var, function1);
                qc5Var.o0(objS2);
            }
            a(z2, (ma5) objS2, xse.k(-719221184, new ai2(z), qc5Var), qc5Var, 384);
            qc5Var.q(true);
            qc5Var.q(true);
        } else {
            ma5Var2 = ma5Var;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new j02(bitmap, z, ma5Var2, function1, i, 5);
        }
    }

    public static final void f(Bitmap bitmap, yb9 yb9Var, Modifier modifier, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1419959534);
        int i2 = (qc5Var.i(bitmap) ? 4 : 2) | i | (qc5Var.i(yb9Var) ? 32 : 16);
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            yxe.a(acf.b(modifier), null, xse.k(-1499094844, new sq2(12, bitmap, yb9Var), qc5Var), qc5Var, 3072, 6);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ig(bitmap, yb9Var, modifier, i, 21);
        }
    }

    public static final i6c g(double d, double d2, Composer composer) {
        tz8 tz8Var = tz8.a;
        return tz8.e(new du9(), qv2.e, d, null, Double.valueOf(d2), 0, null, composer, 12610992, 96);
    }

    public static boolean h() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            n05.b();
            n05 n05VarB = n05.b();
            n05VarB.a();
            Context context = n05VarB.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0181  */
    /* JADX WARN: Code duplicated, block: B:106:0x019a  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:119:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:130:0x0190 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x015a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e0 A[PHI: r6
      0x00e0: PHI (r6v23 java.lang.String) = (r6v22 java.lang.String), (r6v35 java.lang.String) binds: [B:44:0x00c8, B:48:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:63:0x0106  */
    /* JADX WARN: Code duplicated, block: B:66:0x0110  */
    /* JADX WARN: Code duplicated, block: B:67:0x0112  */
    /* JADX WARN: Code duplicated, block: B:74:0x0126  */
    /* JADX WARN: Code duplicated, block: B:75:0x0129  */
    /* JADX WARN: Code duplicated, block: B:78:0x0133  */
    /* JADX WARN: Code duplicated, block: B:79:0x0135  */
    /* JADX WARN: Code duplicated, block: B:82:0x013e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0141  */
    /* JADX WARN: Code duplicated, block: B:86:0x014b  */
    /* JADX WARN: Code duplicated, block: B:87:0x014e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0169  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void i(Intent intent) {
        int iIntValue;
        int i;
        String string;
        tx7 tx7Var;
        String string2;
        Object[] objArr;
        String string3;
        String str;
        String string4;
        String str2;
        String string5;
        String str3;
        String string6;
        String str4;
        String string7;
        String str5;
        long j;
        long j2;
        n05 n05VarB;
        w05 w05Var;
        String str6;
        String str7;
        String[] strArrSplit;
        String str8;
        if (l(intent)) {
            j("_nr", intent.getExtras());
        }
        int i2 = 0;
        if ((intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) ? false : h()) {
            tdc tdcVar = (tdc) FirebaseMessaging.m.get();
            if (tdcVar == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            vx7 vx7Var = null;
            str = null;
            String str9 = null;
            if (intent != null) {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = Bundle.EMPTY;
                }
                Object obj = extras.get("google.ttl");
                if (obj instanceof Integer) {
                    iIntValue = ((Integer) obj).intValue();
                } else {
                    if (obj instanceof String) {
                        try {
                            iIntValue = Integer.parseInt((String) obj);
                        } catch (NumberFormatException unused) {
                            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                            i = 0;
                        }
                    }
                    i = 0;
                    string = extras.getString("google.to");
                    if (TextUtils.isEmpty(string)) {
                        try {
                            n05 n05VarB2 = n05.b();
                            Object obj2 = q05.l;
                            n05VarB2.a();
                            string = (String) Tasks.await(((q05) n05VarB2.d.a(r05.class)).c());
                        } catch (InterruptedException | ExecutionException e) {
                            ms4.l(e);
                            return;
                        }
                    }
                    String str10 = string;
                    n05 n05VarB3 = n05.b();
                    n05VarB3.a();
                    String packageName = n05VarB3.a.getPackageName();
                    if (z86.G(extras)) {
                        tx7Var = tx7.DISPLAY_NOTIFICATION;
                    } else {
                        tx7Var = tx7.DATA_MESSAGE;
                    }
                    tx7 tx7Var2 = tx7Var;
                    string2 = extras.getString("google.delivered_priority");
                    if (string2 != null) {
                        if ("high".equals(string2)) {
                            objArr = 1;
                        } else if (StringResourceStyler.VALUE_NORMAL.equals(string2)) {
                            objArr = 2;
                        } else {
                            objArr = 0;
                        }
                    } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                        objArr = 2;
                    } else {
                        string2 = extras.getString("google.priority");
                        if ("high".equals(string2)) {
                            objArr = 1;
                        } else if (StringResourceStyler.VALUE_NORMAL.equals(string2)) {
                            objArr = 2;
                        } else {
                            objArr = 0;
                        }
                    }
                    if (objArr == 2) {
                        i2 = 5;
                    } else if (objArr == 1) {
                        i2 = 10;
                    }
                    int i3 = i2;
                    string3 = extras.getString("google.message_id");
                    if (string3 == null) {
                        string3 = extras.getString("message_id");
                    }
                    if (string3 != null) {
                        str = string3;
                    } else {
                        str = "";
                    }
                    string4 = extras.getString("from");
                    if (string4 != null && string4.startsWith("/topics/")) {
                        str9 = string4;
                    }
                    if (str9 != null) {
                        str2 = str9;
                    } else {
                        str2 = "";
                    }
                    string5 = extras.getString("collapse_key");
                    if (string5 != null) {
                        str3 = string5;
                    } else {
                        str3 = "";
                    }
                    string6 = extras.getString("google.c.a.m_l");
                    if (string6 != null) {
                        str4 = string6;
                    } else {
                        str4 = "";
                    }
                    string7 = extras.getString("google.c.a.c_l");
                    if (string7 != null) {
                        str5 = string7;
                    } else {
                        str5 = "";
                    }
                    if (extras.containsKey("google.c.sender.id")) {
                        try {
                            j = Long.parseLong(extras.getString("google.c.sender.id"));
                        } catch (NumberFormatException e2) {
                            Log.w("FirebaseMessaging", "error parsing project number", e2);
                            n05VarB = n05.b();
                            w05Var = n05VarB.c;
                            n05VarB.a();
                            str6 = w05Var.e;
                            if (str6 != null) {
                                try {
                                    j = Long.parseLong(str6);
                                } catch (NumberFormatException e3) {
                                    Log.w("FirebaseMessaging", "error parsing sender ID", e3);
                                    n05VarB.a();
                                    str7 = w05Var.b;
                                    if (str7.startsWith("1:")) {
                                        strArrSplit = str7.split(":");
                                        if (strArrSplit.length < 2) {
                                            j = 0;
                                        } else {
                                            str8 = strArrSplit[1];
                                            if (str8.isEmpty()) {
                                                j = 0;
                                            } else {
                                                try {
                                                    j = Long.parseLong(str8);
                                                } catch (NumberFormatException e4) {
                                                    Log.w("FirebaseMessaging", "error parsing app ID", e4);
                                                    j = 0;
                                                }
                                            }
                                        }
                                    } else {
                                        try {
                                            j = Long.parseLong(str7);
                                        } catch (NumberFormatException e5) {
                                            Log.w("FirebaseMessaging", "error parsing app ID", e5);
                                            j = 0;
                                        }
                                    }
                                }
                            } else {
                                n05VarB.a();
                                str7 = w05Var.b;
                                if (str7.startsWith("1:")) {
                                    j = Long.parseLong(str7);
                                } else {
                                    strArrSplit = str7.split(":");
                                    if (strArrSplit.length < 2) {
                                        j = 0;
                                    } else {
                                        str8 = strArrSplit[1];
                                        if (str8.isEmpty()) {
                                            j = 0;
                                        } else {
                                            j = Long.parseLong(str8);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        n05VarB = n05.b();
                        w05Var = n05VarB.c;
                        n05VarB.a();
                        str6 = w05Var.e;
                        if (str6 != null) {
                            j = Long.parseLong(str6);
                        } else {
                            n05VarB.a();
                            str7 = w05Var.b;
                            if (str7.startsWith("1:")) {
                                j = Long.parseLong(str7);
                            } else {
                                strArrSplit = str7.split(":");
                                if (strArrSplit.length < 2) {
                                    j = 0;
                                } else {
                                    str8 = strArrSplit[1];
                                    if (str8.isEmpty()) {
                                        j = 0;
                                    } else {
                                        j = Long.parseLong(str8);
                                    }
                                }
                            }
                        }
                    }
                    if (j > 0) {
                        j2 = j;
                    } else {
                        j2 = 0;
                    }
                    vx7Var = new vx7(j2, str, str10, tx7Var2, packageName, str3, i3, i, str2, str4, str5);
                }
                i = iIntValue;
                string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                    n05 n05VarB4 = n05.b();
                    Object obj3 = q05.l;
                    n05VarB4.a();
                    string = (String) Tasks.await(((q05) n05VarB4.d.a(r05.class)).c());
                }
                String str11 = string;
                n05 n05VarB5 = n05.b();
                n05VarB5.a();
                String packageName2 = n05VarB5.a.getPackageName();
                if (z86.G(extras)) {
                    tx7Var = tx7.DISPLAY_NOTIFICATION;
                } else {
                    tx7Var = tx7.DATA_MESSAGE;
                }
                tx7 tx7Var3 = tx7Var;
                string2 = extras.getString("google.delivered_priority");
                if (string2 != null) {
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if (StringResourceStyler.VALUE_NORMAL.equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                    objArr = 2;
                } else {
                    string2 = extras.getString("google.priority");
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if (StringResourceStyler.VALUE_NORMAL.equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                }
                if (objArr == 2) {
                    i2 = 5;
                } else if (objArr == 1) {
                    i2 = 10;
                }
                int i4 = i2;
                string3 = extras.getString("google.message_id");
                if (string3 == null) {
                    string3 = extras.getString("message_id");
                }
                if (string3 != null) {
                    str = string3;
                } else {
                    str = "";
                }
                string4 = extras.getString("from");
                if (string4 != null) {
                    str9 = string4;
                }
                if (str9 != null) {
                    str2 = str9;
                } else {
                    str2 = "";
                }
                string5 = extras.getString("collapse_key");
                if (string5 != null) {
                    str3 = string5;
                } else {
                    str3 = "";
                }
                string6 = extras.getString("google.c.a.m_l");
                if (string6 != null) {
                    str4 = string6;
                } else {
                    str4 = "";
                }
                string7 = extras.getString("google.c.a.c_l");
                if (string7 != null) {
                    str5 = string7;
                } else {
                    str5 = "";
                }
                if (extras.containsKey("google.c.sender.id")) {
                    j = Long.parseLong(extras.getString("google.c.sender.id"));
                } else {
                    n05VarB = n05.b();
                    w05Var = n05VarB.c;
                    n05VarB.a();
                    str6 = w05Var.e;
                    if (str6 != null) {
                        j = Long.parseLong(str6);
                    } else {
                        n05VarB.a();
                        str7 = w05Var.b;
                        if (str7.startsWith("1:")) {
                            j = Long.parseLong(str7);
                        } else {
                            strArrSplit = str7.split(":");
                            if (strArrSplit.length < 2) {
                                j = 0;
                            } else {
                                str8 = strArrSplit[1];
                                if (str8.isEmpty()) {
                                    j = 0;
                                } else {
                                    j = Long.parseLong(str8);
                                }
                            }
                        }
                    }
                }
                if (j > 0) {
                    j2 = j;
                } else {
                    j2 = 0;
                }
                vx7Var = new vx7(j2, str, str11, tx7Var3, packageName2, str3, i4, i, str2, str4, str5);
            }
            if (vx7Var == null) {
                return;
            }
            try {
                ((udc) tdcVar).a("FCM_CLIENT_EVENT_LOGGING", new un4("proto"), new s16(19)).a(new ii0(new wx7(vx7Var), ba9.a, new nj0(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
            } catch (RuntimeException e6) {
                Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e6);
            }
        }
    }

    public static void j(String str, Bundle bundle) {
        try {
            n05.b();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e2) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e2);
                }
            }
            String str2 = z86.G(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            n05 n05VarB = n05.b();
            n05VarB.a();
            if (n05VarB.d.a(li.class) == null) {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            } else {
                lb8.a();
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static MappedByteBuffer k(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static boolean l(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    public static final pd0 m(AudioDeviceInfo audioDeviceInfo) {
        if (audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 8) {
            return new ld0(audioDeviceInfo.getProductName().toString());
        }
        if (Build.VERSION.SDK_INT >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
            return new ld0(audioDeviceInfo.getProductName().toString());
        }
        if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 22) {
            return new od0();
        }
        if (audioDeviceInfo.getType() == 1) {
            return new md0();
        }
        if (audioDeviceInfo.getType() == 2) {
            return new nd0();
        }
        return null;
    }
}

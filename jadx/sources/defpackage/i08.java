package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.b;
import com.google.android.libraries.places.api.internal.inject.hilt.root._PlacesSdkRoot_Info;
import com.google.firebase.components.ComponentRegistrar;
import com.pickle.client.platform.media.VideoTranscodeException;
import io.jsonwebtoken.JwtParser;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.Provider;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i08 implements hg3, kh3, s66, nn4, r23, vg8, y8a, tp4, xy4 {
    public static volatile aff A1;
    public static volatile cle z1;
    public static final i08 a = new i08();
    public static final i08 b = new i08();
    public static final /* synthetic */ i08 c = new i08();
    public static final i08 d = new i08();
    public static final i08 e = new i08();
    public static final i08 f = new i08();
    public static final i08 g = new i08();
    public static final i08 X = new i08();
    public static final i08 Y = new i08();
    public static final i08 Z = new i08();
    public static final i08 y1 = new i08();

    public static u12 C(i08 i08Var, uc2 uc2Var, boolean z) {
        i08Var.getClass();
        uc2Var.getClass();
        if (uc2Var.i != null) {
            return u12.e;
        }
        if (uc2.p.contains(uc2Var.g())) {
            return u12.f;
        }
        if (z && u12.b.contains(uc2Var.g())) {
            Long l = uc2Var.g;
            if ((l != null ? l.longValue() : 0L) <= 20971520) {
                u12.a.getClass();
                boolean z2 = false;
                if (((Boolean) u12.d.getValue()).booleanValue()) {
                    n78 n78Var = qx5.b;
                    if (!(qx5.c == nx5.b)) {
                        z2 = true;
                    }
                }
                if (z2) {
                    return u12.g;
                }
            }
        }
        return u12.X;
    }

    public static wu5 D(AssetManager assetManager) {
        return new wu5(q(assetManager, "host.html"), zob.q(zob.q(zob.i(q(assetManager, "host.js")), "__HOST_URL__", new ip6("https://artifact-host.invalid/").i()), "__NATIVE_POST__", "function (message) { var text = JSON.stringify(message); if (text.length <= 67108864) { window.htmlArtifactHost.postMessage(text); } }"), zob.i(q(assetManager, "policy.js")));
    }

    public static final cle H(Context context) {
        cle cleVar = z1;
        if (cleVar != null) {
            return cleVar;
        }
        i08 i08Var = y1;
        synchronized (i08Var) {
            cle cleVar2 = z1;
            if (cleVar2 != null) {
                return cleVar2;
            }
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            jef jefVar = new jef(applicationContext);
            if (A1 == null) {
                synchronized (i08Var) {
                    if (A1 == null) {
                        try {
                            Object obj = _PlacesSdkRoot_Info.class.getField("SDK_ROOT_CLASS_NAME").get(null);
                            obj.getClass();
                            Method declaredMethod = Class.forName(I((String) obj)).getDeclaredMethod("builder", null);
                            declaredMethod.getClass();
                            declaredMethod.setAccessible(true);
                            Object objInvoke = declaredMethod.invoke(null, null);
                            objInvoke.getClass();
                            A1 = (aff) objInvoke;
                        } catch (Exception e2) {
                            throw new IllegalStateException("Failed to reflectively load the Hilt root from compiled defaults: ", e2);
                        }
                    }
                }
            }
            cle cleVar3 = new cle(jefVar);
            z1 = cleVar3;
            return cleVar3;
        }
    }

    public static final String I(String str) {
        int iN = sob.N(str, JwtParser.SEPARATOR_CHAR, 0, 6);
        if (iN == -1) {
            return "Hilt_".concat(str);
        }
        String strSubstring = str.substring(0, iN);
        String strSubstring2 = str.substring(iN + 1);
        return hh3.k(new StringBuilder(strSubstring.length() + 6 + strSubstring2.length()), strSubstring, ".Hilt_", strSubstring2);
    }

    public static byte[] q(AssetManager assetManager, String str) throws IOException {
        InputStream inputStreamOpen = assetManager.open("pickle/html-artifact/".concat(str));
        try {
            inputStreamOpen.getClass();
            byte[] bArrO = tze.o(inputStreamOpen);
            inputStreamOpen.close();
            return bArrO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fcf.e(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    public static byte[] u(b66 b66Var, long j) {
        b31 b31Var = new b31(2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(b66Var.size());
        int size = b66Var.size();
        int i = 0;
        while (i < size) {
            Object obj = b66Var.get(i);
            i++;
            arrayList.add((Bundle) b31Var.apply(obj));
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static long v(d9c d9cVar, c9c c9cVar, long j) {
        long jA = lf5.a(d9cVar.a, j);
        if (c9cVar == null) {
            return jA;
        }
        return qv2.c(qv2.d(jA) < 1.0f ? qv2.d(jA) : 1.0f, lf5.a(c9cVar, j));
    }

    public static long w(d9c d9cVar, c9c c9cVar, long j) {
        if (c9cVar != null) {
            return tcf.k(v(d9cVar, c9cVar, j)) > 0.5f ? qv2.b : qv2.e;
        }
        c9c c9cVar2 = d9cVar.c;
        y68 y68Var = azc.a;
        return lf5.a(c9cVar2, azc.b(qv2.b, qv2.e));
    }

    public static kj6 x(String str) {
        Object next;
        str.getClass();
        if (str.equals("rose")) {
            return kj6.Lightpink;
        }
        qq4 qq4Var = kj6.e;
        x2 x2VarK = ksb.k(qq4Var, qq4Var);
        while (x2VarK.hasNext()) {
            next = x2VarK.next();
            if (((kj6) next).a.equals(str)) {
                return (kj6) next;
            }
        }
        next = null;
        return (kj6) next;
    }

    public static Modifier z(Modifier modifier, d9c d9cVar, g9c g9cVar, rn5 rn5Var, c9c c9cVar, long j, if5 if5Var, boolean z) {
        if5 if5Var2 = if5Var;
        modifier.getClass();
        g9cVar.getClass();
        long jV = v(d9cVar, c9cVar, j);
        String str = d9cVar.b;
        List list = str != null ? (List) g9cVar.g.get(str) : null;
        Modifier modifierB = dmd.b((list == null || list.isEmpty()) ? modifier : xye.c(modifier, new w2b(qv2.d(jV) == 1.0f, jv2.n0(list, 4), rn5Var, j, 1.0f)), jV, rn5Var.a());
        if (if5Var2 != null) {
            if (!if5Var2.e || !d9cVar.d || !z) {
                if5Var2 = null;
            }
            if (if5Var2 != null) {
                return adf.b(modifierB, if5Var2, rn5Var, w(d9cVar, c9cVar, j), null);
            }
        }
        return modifierB;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public Object B(Context context, File file, kpc kpcVar, File file2, Function1 function1, kf3 kf3Var) {
        zrc zrcVar;
        Context context2;
        Function1 function2;
        kpc kpcVar2;
        File file3;
        File file4 = file;
        if (kf3Var instanceof zrc) {
            zrcVar = (zrc) kf3Var;
            int i = zrcVar.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                zrcVar.Y = i - Integer.MIN_VALUE;
            } else {
                zrcVar = new zrc(this, kf3Var);
            }
        } else {
            zrcVar = new zrc(this, kf3Var);
        }
        zrc zrcVar2 = zrcVar;
        Object objG = zrcVar2.g;
        int i2 = zrcVar2.Y;
        jf3 jf3Var = null;
        Object obj = zh3.a;
        if (i2 == 0) {
            mwc.g(objG);
            fv3 fv3Var = q84.a;
            cr9 cr9Var = new cr9(file4, kpcVar, jf3Var, 14);
            zrcVar2.a = context;
            zrcVar2.b = file4;
            zrcVar2.c = kpcVar;
            zrcVar2.d = file2;
            zrcVar2.e = function1;
            zrcVar2.Y = 1;
            objG = wye.g(fv3Var, cr9Var, zrcVar2);
            if (objG != obj) {
                context2 = context;
                function2 = function1;
                kpcVar2 = kpcVar;
                file3 = file2;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            File file5 = zrcVar2.f;
            mwc.g(objG);
            return file5;
        }
        Function1 function3 = zrcVar2.e;
        file3 = zrcVar2.d;
        kpc kpcVar3 = zrcVar2.c;
        File file6 = zrcVar2.b;
        Context context3 = zrcVar2.a;
        mwc.g(objG);
        function2 = function3;
        kpcVar2 = kpcVar3;
        file4 = file6;
        context2 = context3;
        yrc yrcVar = (yrc) objG;
        if (rg6.d(yrcVar, wrc.a)) {
            return null;
        }
        if (!(yrcVar instanceof xrc)) {
            x21.d();
            return null;
        }
        File file7 = new File(file3, "normalized-" + UUID.randomUUID() + ".mp4");
        zrcVar2.a = null;
        zrcVar2.b = null;
        zrcVar2.c = null;
        zrcVar2.d = null;
        zrcVar2.e = null;
        zrcVar2.f = file7;
        zrcVar2.Y = 2;
        return G(context2, file4, file7, (xrc) yrcVar, kpcVar2, function2, zrcVar2) == obj ? obj : file7;
    }

    public synchronized wu5 E(AssetManager assetManager) {
        wu5 wu5VarD;
        wu5VarD = wu5.e;
        if (wu5VarD == null) {
            wu5VarD = D(assetManager);
            wu5.e = wu5VarD;
        }
        return wu5VarD;
    }

    public boolean F(b bVar) {
        String str = bVar.p;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object G(Context context, File file, File file2, xrc xrcVar, kpc kpcVar, Function1 function1, kf3 kf3Var) throws VideoTranscodeException {
        asc ascVar;
        File file3;
        Function1 function2;
        kpc kpcVar2 = kpcVar;
        if (kf3Var instanceof asc) {
            ascVar = (asc) kf3Var;
            int i = ascVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ascVar.f = i - Integer.MIN_VALUE;
            } else {
                ascVar = new asc(this, kf3Var);
            }
        } else {
            ascVar = new asc(this, kf3Var);
        }
        Object obj = ascVar.d;
        int i2 = ascVar.f;
        if (i2 == 0) {
            mwc.g(obj);
            file2.delete();
            double d2 = xrcVar.d;
            double d3 = xrcVar.c;
            xpc xpcVar = d2 > 0.01d + d3 ? new xpc(1.0d / d3, 1.0d / d2) : null;
            ArrayList arrayList = new ArrayList();
            if (xpcVar != null) {
                arrayList.add(new i95(xpcVar));
            }
            arrayList.add(m79.g(xrcVar.a, xrcVar.b, 2));
            wgb wgbVar = new wgb(false);
            wgbVar.c = 48000;
            List listM = kv2.m(wgbVar);
            ys3 ys3Var = new ys3(context);
            ys3Var.b = new tpc(xrcVar.e, -1, -1, 2.0f, -1, -1, -1);
            ys3Var.c = new td0(kpcVar2.d * 1000, 0);
            ys3 ys3Var2 = new ys3(ys3Var);
            Uri uriFromFile = Uri.fromFile(file);
            int i3 = xt7.g;
            pt7 pt7Var = new pt7();
            f45 f45Var = b66.b;
            up9 up9Var = up9.e;
            List list = Collections.EMPTY_LIST;
            f45 f45Var2 = b66.b;
            up9 up9Var2 = up9.e;
            st7 st7Var = new st7();
            vt7 vt7Var = vt7.a;
            ut7 ut7Var = uriFromFile != null ? new ut7(uriFromFile, null, null, list, up9Var2, -9223372036854775807L) : null;
            xt7 xt7Var = new xt7("", new rt7(pt7Var), ut7Var, new tt7(st7Var), au7.C, vt7Var);
            ut7 ut7Var2 = ut7Var;
            ij4 ij4Var = new ij4();
            ij4Var.a = xt7Var;
            ij4Var.d = ut7Var2 == null ? -9223372036854775807L : mmc.I(ut7Var2.e);
            ij4Var.e = -2147483647;
            ij4Var.f = qj4.c;
            ij4Var.g = tsf.z1;
            ij4Var.h = up9Var2;
            ij4Var.f = new qj4(listM, arrayList);
            jj4 jj4Var = new jj4(ij4Var);
            fv3 fv3Var = q84.a;
            yk5 yk5Var = in7.a;
            file3 = file2;
            function2 = function1;
            nfb nfbVar = new nfb(context, ys3Var2, function2, jj4Var, file3, (jf3) null);
            ascVar.a = file3;
            ascVar.b = kpcVar2;
            ascVar.c = function2;
            ascVar.f = 1;
            Object objG = wye.g(yk5Var, nfbVar, ascVar);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Function1 function3 = ascVar.c;
            kpcVar2 = ascVar.b;
            File file4 = ascVar.a;
            mwc.g(obj);
            function2 = function3;
            file3 = file4;
        }
        if (!xze.s(ascVar.getContext())) {
            file3.delete();
            throw new CancellationException();
        }
        if (file3.length() <= kpcVar2.a) {
            function2.invoke(new Double(1.0d));
            return iic.a;
        }
        file3.delete();
        throw new VideoTranscodeException(src.a);
    }

    @Override // defpackage.xy4
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.xy4
    public void c(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    @Override // defpackage.hg3
    public Object d(Object obj) {
        ((ResponseBody) obj).close();
        return iic.a;
    }

    @Override // defpackage.r23
    public List e(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (t13 t13Var : componentRegistrar.getComponents()) {
            String str = t13Var.a;
            if (str != null) {
                t13Var = new t13(str, t13Var.b, t13Var.c, t13Var.d, t13Var.e, new q00(2, str, t13Var), t13Var.g);
            }
            arrayList.add(t13Var);
        }
        return arrayList;
    }

    @Override // defpackage.tp4
    public Object g(String str, Provider provider) {
        return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
    }

    @Override // defpackage.s66
    public void h(int i, vx3 vx3Var, oe1 oe1Var) {
        vx3Var.getClass();
    }

    @Override // defpackage.y8a
    public boolean isReady() {
        return true;
    }

    @Override // defpackage.y8a
    public int j(long j) {
        return 0;
    }

    @Override // defpackage.xy4
    public Object k(File file) {
        return new FileInputStream(file);
    }

    @Override // defpackage.y8a
    public int m(hs3 hs3Var, gr3 gr3Var, int i) {
        gr3Var.b = 4;
        return -4;
    }

    public void n(Drawable drawable, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(257732500);
        int i2 = (qc5Var.i(drawable) ? 4 : 2) | i;
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            Modifier modifierL = m8b.l(r08.b, af3.e);
            boolean zI = qc5Var.i(drawable);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new b9a(drawable, 26);
                qc5Var.o0(objS);
            }
            my0.a(xye.b(modifierL, (Function1) objS), qc5Var, 0);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zz9(this, drawable, i, 7);
        }
    }

    public void o(final Icon icon, Composer composer, final int i) {
        sm9 sm9VarU;
        bb5 bb5Var;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(2116504409);
        int i2 = (qc5Var.i(icon) ? 4 : 2) | i;
        final int i3 = 0;
        final int i4 = 1;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = qc5Var.g(icon) | qc5Var.g(context);
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                objS = icon.loadDrawable(context);
                qc5Var.o0(objS);
            }
            Drawable drawable = (Drawable) objS;
            if (drawable == null) {
                sm9VarU = qc5Var.u();
                if (sm9VarU == null) {
                    return;
                } else {
                    bb5Var = new bb5(this, icon, i, i3) { // from class: w1c
                        public final /* synthetic */ int a;
                        public final /* synthetic */ i08 b;
                        public final /* synthetic */ Icon c;

                        {
                            this.a = i3;
                            this.b = this;
                        }

                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.a;
                            iic iicVar = iic.a;
                            Icon icon2 = this.c;
                            i08 i08Var = this.b;
                            Composer composer2 = (Composer) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    i08Var.o(icon2, composer2, bc3.h(49));
                                    break;
                                default:
                                    i08Var.o(icon2, composer2, bc3.h(49));
                                    break;
                            }
                            return iicVar;
                        }
                    };
                }
            } else {
                n(drawable, qc5Var, 48);
            }
            sm9VarU.d = bb5Var;
        }
        qc5Var.Y();
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            bb5Var = new bb5(this, icon, i, i4) { // from class: w1c
                public final /* synthetic */ int a;
                public final /* synthetic */ i08 b;
                public final /* synthetic */ Icon c;

                {
                    this.a = i4;
                    this.b = this;
                }

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = this.a;
                    iic iicVar = iic.a;
                    Icon icon2 = this.c;
                    i08 i08Var = this.b;
                    Composer composer2 = (Composer) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            i08Var.o(icon2, composer2, bc3.h(49));
                            break;
                        default:
                            i08Var.o(icon2, composer2, bc3.h(49));
                            break;
                    }
                    return iicVar;
                }
            };
            sm9VarU.d = bb5Var;
        }
    }

    public wye r(b bVar) {
        String str = bVar.p;
        if (str != null) {
            int i = 1;
            int i2 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new a20(i2);
                case "application/x-icy":
                    return new p16();
                case "application/id3":
                    return new t16(null);
                case "application/x-emsg":
                    return new a20(i);
                case "application/x-scte35":
                    return new hib();
            }
        }
        oq3.n(ch0.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // defpackage.vg8
    public Object s() {
        return new TreeMap();
    }

    @Override // defpackage.nn4
    public boolean t(Object obj, File file, tm8 tm8Var) throws Throwable {
        try {
            k41.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException e2) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e2);
            return false;
        }
    }

    public t84 y(Context context) {
        t84 t84Var;
        context.getClass();
        t84 t84Var2 = t84.k;
        if (t84Var2 != null) {
            return t84Var2;
        }
        synchronized (this) {
            t84Var = t84.k;
            if (t84Var == null) {
                Context contextA = ef3.a(context);
                contextA.getClass();
                t84Var = new t84(contextA);
                t84.k = t84Var;
            }
        }
        return t84Var;
    }

    @Override // defpackage.s66
    public void f() {
    }

    @Override // defpackage.y8a
    public void i() {
    }

    @Override // defpackage.s66
    public void l(vx3 vx3Var) {
    }
}

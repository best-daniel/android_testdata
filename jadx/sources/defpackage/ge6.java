package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import androidx.compose.foundation.lazy.layout.c;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.ui.b2b.screens.mfaEnrollmentSelection.MFAEnrollmentSelectionKt;
import com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreen;
import com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel;
import com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreen;
import com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ge6 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ge6(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0068 A[LOOP:0: B:9:0x0034->B:19:0x0068, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [jf3] */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // defpackage.ma5
    public final Object invoke() {
        String[] strArrNames;
        int i = 7;
        boolean z = true;
        EGLSurface eGLSurface = 0;
        switch (this.a) {
            case 0:
                xo8 xo8Var = (xo8) this.b;
                iz2 iz2Var = (iz2) this.c;
                if (!xo8Var.c) {
                    xo8Var.c = true;
                    pf6.B(iz2Var, xo8Var.b);
                }
                return iic.a;
            case 1:
                ((zca) this.b).b.a.k((Map) this.c);
                return iic.a;
            case 2:
                rd6 rd6Var = (rd6) this.b;
                ((y68) this.c).setValue(null);
                rd6Var.i.s();
                return iic.a;
            case 3:
                tj6 tj6Var = (tj6) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                EGLSurface eGLSurface2 = tj6Var.d;
                if (eGLSurface2 != null) {
                    tj6Var.a.e(eGLSurface2);
                }
                pk6 pk6Var = tj6Var.a;
                pk6Var.getClass();
                if (pk6Var.z) {
                    EGLDisplay eGLDisplay = pk6Var.d;
                    if (eGLDisplay == null) {
                        rg6.l("display");
                        throw null;
                    }
                    EGLConfig eGLConfig = pk6Var.e;
                    if (eGLConfig == null) {
                        rg6.l("config");
                        throw null;
                    }
                    EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surfaceTexture, new int[]{12344}, 0);
                    if (rg6.d(eGLSurfaceEglCreateWindowSurface, EGL14.EGL_NO_SURFACE)) {
                        oq3.j("EGL window surface를 만들지 못했다");
                        return null;
                    }
                    eGLSurface = eGLSurfaceEglCreateWindowSurface;
                }
                tj6Var.d = eGLSurface;
                return iic.a;
            case 4:
                SerialDescriptor serialDescriptor = (SerialDescriptor) this.b;
                ym6 ym6Var = (ym6) this.c;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                i6f.g(ym6Var, serialDescriptor);
                int iF = serialDescriptor.f();
                for (int i2 = 0; i2 < iF; i2++) {
                    List listH = serialDescriptor.h(i2);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listH) {
                        if (obj instanceof do6) {
                            arrayList.add(obj);
                        }
                    }
                    do6 do6Var = (do6) jv2.k0(arrayList);
                    if (do6Var != null && (strArrNames = do6Var.names()) != null) {
                        for (String str : strArrNames) {
                            String str2 = rg6.d(serialDescriptor.a(), iva.d) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                throw new JsonDecodingException(e0f.d(-1, "The suggested name '" + str + "' for " + str2 + ' ' + serialDescriptor.g(i2) + " is already one of the names for " + str2 + ' ' + serialDescriptor.g(((Number) jq7.e(str, linkedHashMap)).intValue()) + " in " + serialDescriptor, null, null, null));
                            }
                            linkedHashMap.put(str, Integer.valueOf(i2));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? cn4.a : linkedHashMap;
            case 5:
                js6 js6Var = (js6) this.b;
                y68 y68Var = (y68) this.c;
                if (js6Var.d != null) {
                    y68Var.setValue("");
                }
                return iic.a;
            case 6:
                es6 es6Var = (es6) this.b;
                bb5 bb5Var = (bb5) this.c;
                cs6 cs6Var = es6Var.c;
                if (cs6Var instanceof as6) {
                    Map mapSingletonMap = Collections.singletonMap("request_id", tn6.c(((as6) cs6Var).a));
                    mapSingletonMap.getClass();
                    bb5Var.invoke("approve_transfer", mapSingletonMap);
                } else {
                    if (!cs6Var.equals(bs6.a)) {
                        x21.d();
                        return null;
                    }
                    bb5Var.invoke("cancel_transfer", cn4.a);
                }
                return iic.a;
            case 7:
                is6 is6Var = (is6) this.b;
                ol5 ol5Var = (ol5) this.c;
                if ((is6Var != null ? is6Var.a : null) == hs6.REQUESTING && is6Var.b.equals("done")) {
                    ol5Var.b("success_notification");
                }
                return iic.a;
            case 8:
                c34 c34Var = (c34) this.b;
                iy6 iy6Var = (iy6) this.c;
                qx6 qx6Var = (qx6) c34Var.getValue();
                return new rx6(iy6Var, qx6Var, new c((sa6) iy6Var.d.f.getValue(), qx6Var));
            case 9:
                c34 c34Var2 = (c34) this.b;
                dr8 dr8Var = (dr8) this.c;
                sq8 sq8Var = (sq8) c34Var2.getValue();
                return new tq8(dr8Var, sq8Var, new c((sa6) ((nz6) dr8Var.d.g).getValue(), sq8Var));
            case 10:
                return new t07((e9a) this.b, cn4.a, (a9a) this.c);
            case 11:
                return MFAEnrollmentSelectionKt.MFAEnrollmentSelectionScreenComposable$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2((Function1) this.b, (MfaMethod) this.c);
            case 12:
                ((Function1) this.b).invoke((fw7) this.c);
                return iic.a;
            case 13:
                ((Function1) ((y68) this.c).getValue()).invoke((ez2) this.b);
                return iic.a;
            case 14:
                ma5 ma5Var = (ma5) this.b;
                uv7 uv7Var = (uv7) this.c;
                ma5Var.invoke();
                uv7Var.j.invoke();
                return iic.a;
            case 15:
                w4b w4bVar = (w4b) this.b;
                xh3 xh3Var = (xh3) this.c;
                if (((Boolean) ((Function1) w4bVar.d.d).invoke(y4b.c)).booleanValue()) {
                    wye.e(xh3Var, null, null, new vz7(w4bVar, eGLSurface, i), 3);
                }
                return Boolean.TRUE;
            case 16:
                ((cc8) this.b).a(((ky2) this.c).b);
                return iic.a;
            case 17:
                y68 y68Var2 = (y68) this.b;
                bc8 bc8Var = (bc8) this.c;
                Iterable iterable = (Iterable) y68Var2.getValue();
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    z = false;
                } else {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (((bc8) it.next()).c.equals(bc8Var.c)) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 18:
                i46 i46Var = (i46) this.b;
                tm9 tm9Var = (tm9) this.c;
                if (((g90) i46Var.d).get() == 0) {
                    tm9Var.invoke();
                }
                return iic.a;
            case 19:
                return OTPConfirmationScreen.Content$lambda$5$lambda$4((OTPConfirmationScreenViewModel) this.b, (OTPConfirmationScreen) this.c);
            case 20:
                return swe.d((String) this.b, cpb.g, new SerialDescriptor[0], new c08((if3) this.c, 6));
            case 21:
                return (b) ((Function1) this.b).invoke((ek8) this.c);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                w25 w25Var = (w25) this.b;
                String str3 = ((lk8) this.c).c;
                lk8 lk8Var = w25Var.b;
                if (rg6.d(lk8Var != null ? lk8Var.c : null, str3)) {
                    w25Var.b = null;
                    w25Var.c = false;
                    oe9.q((obb) w25Var.a, 1);
                }
                return iic.a;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return PasswordResetSentScreen.Content$lambda$5$lambda$4((PasswordResetSentScreenViewModel) this.b, (PasswordResetSentScreen) this.c);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                iy8 iy8Var = (iy8) this.b;
                String str4 = (String) this.c;
                h20.b.getClass();
                return (b) jq7.e(str4, iy8Var.b(h20.c));
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ((rd6) this.b).a.h((String) ((n08) this.c).c, tn6.a(Boolean.FALSE), null);
                return iic.a;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                ((c43) this.b).d = (bb5) this.c;
                return iic.a;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new File(((Context) this.b).getApplicationContext().getFilesDir(), "datastore/".concat(((String) ((s07) this.c).c).concat(".preferences_pb")));
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                r68 r68Var = (r68) this.b;
                b63 b63Var = (b63) this.c;
                Object[] objArr = r68Var.b;
                long[] jArr = r68Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j) < 128) {
                                    b63Var.z(objArr[(i3 << 3) + i5]);
                                }
                                j >>= 8;
                            }
                            if (i4 == 8) {
                                if (i3 != length) {
                                    i3++;
                                }
                            }
                        } else if (i3 != length) {
                            i3++;
                        }
                    }
                }
                return iic.a;
            default:
                kp9 kp9Var = (kp9) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                kp9Var.getClass();
                Matcher matcher = kp9Var.a.matcher(charSequence);
                matcher.getClass();
                return ou6.b(matcher, 0, charSequence);
        }
    }
}

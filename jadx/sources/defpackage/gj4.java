package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.params.OutputConfiguration;
import android.media.MediaCodec;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.security.Provider;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import javax.crypto.Mac;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class gj4 implements hg3, t21, dcb, ubb, q23, uu9, y31, x41, vg8, kh3, tp4 {
    public static final gj4 A1;
    public static final gj4 B1;
    public static final gj4 C1;
    public static final gj4 D1;
    public static final gj4 E1;
    public static final gj4 b;
    public static final gj4 c;
    public static final vl d;
    public static final vl e;
    public static final gj4 z1;
    public final /* synthetic */ int a;
    public static final gj4 f = new gj4(4);
    public static final vv6 g = vv6.a;
    public static final s24 X = new s24(1.0f, 1.0f);
    public static final fn9 Y = new fn9(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
    public static final gj4 Z = new gj4(6);
    public static final gj4 y1 = new gj4(7);
    public static final gj4 F1 = new gj4(10);
    public static final gj4 G1 = new gj4(11);
    public static final /* synthetic */ gj4 H1 = new gj4(12);

    static {
        int i = 1;
        b = new gj4(i);
        int i2 = 2;
        c = new gj4(i2);
        d = new vl(i);
        e = new vl(i2);
        int i3 = 8;
        z1 = new gj4(i3);
        A1 = new gj4(i3);
        B1 = new gj4(i3);
        C1 = new gj4(i3);
        D1 = new gj4(i3);
        E1 = new gj4(i3);
    }

    public /* synthetic */ gj4(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16, types: [android.hardware.camera2.params.OutputConfiguration] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.StringBuilder] */
    public static zn i(Surface surface, Integer num, gj4 gj4Var, qo8 qo8Var, po8 po8Var, ro8 ro8Var, List list, Size size, boolean z, int i, String str, int i2) {
        Class cls;
        ?? outputConfiguration;
        OutputConfiguration outputConfigurationE;
        ?? outputConfiguration2 = surface;
        Integer num2 = (i2 & 2) != 0 ? null : num;
        int i3 = i2 & 4;
        gj4 gj4Var2 = z1;
        gj4 gj4Var3 = i3 != 0 ? gj4Var2 : gj4Var;
        boolean z2 = (i2 & 512) != 0 ? false : z;
        int i4 = (i2 & 1024) != 0 ? -1 : i;
        gj4Var3.getClass();
        if (gj4Var3 == C1 && Build.VERSION.SDK_INT >= 35) {
            if (num2 == null) {
                oq3.j("Required value was null.");
                return null;
            }
            if (size == null) {
                oq3.j("Required value was null.");
                return null;
            }
            outputConfigurationE = hl.e(num2.intValue(), size);
        } else if (gj4Var3 != gj4Var2) {
            if (size == null) {
                oq3.j("Size must defined when creating a deferred OutputConfiguration.");
                return null;
            }
            if (gj4Var3 == B1) {
                cls = SurfaceTexture.class;
            } else if (gj4Var3 == A1) {
                cls = SurfaceHolder.class;
            } else if (gj4Var3 != D1) {
                if (gj4Var3 != E1) {
                    lb8.y(gj4Var3, "Unsupported OutputType: ");
                    return null;
                }
                if (Build.VERSION.SDK_INT < 35) {
                    oq3.j("OutputType.MEDIA_RECORDER requires API 35 or higher.");
                    return null;
                }
                cls = MediaRecorder.class;
            } else {
                if (Build.VERSION.SDK_INT < 35) {
                    oq3.j("OutputType.MEDIA_CODEC requires API 35 or higher.");
                    return null;
                }
                cls = MediaCodec.class;
            }
            outputConfiguration = new OutputConfiguration(size, cls);
        } else {
            if (outputConfiguration2 == 0) {
                oq3.j("non-null surface!");
                return null;
            }
            try {
                outputConfiguration2 = i4 != -1 ? new OutputConfiguration(i4, (Surface) outputConfiguration2) : new OutputConfiguration(outputConfiguration2);
                outputConfiguration = outputConfiguration2;
            } catch (Throwable th) {
                Log.w("CXCP", "Failed to create an OutputConfiguration for " + outputConfiguration2 + '!', th);
                return null;
            }
        }
        if (z2) {
            outputConfiguration = outputConfigurationE;
            outputConfiguration.enableSurfaceSharing();
        }
        if (str != null) {
            outputConfiguration.setPhysicalCameraId(str);
        }
        if (qo8Var != null) {
            int i5 = qo8Var.a;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 33) {
                outputConfiguration.setMirrorMode(i5);
            } else if (i5 != 0) {
                StringBuilder sbM = px3.m(i6, "Cannot set mirrorMode to a non-default value on API ", ". This may result in unexpected behavior. Requested ");
                sbM.append((Object) qo8.a(i5));
                Log.w("CXCP", sbM.toString());
            }
        }
        if (po8Var != null) {
            long j = po8Var.a;
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 33) {
                outputConfiguration.setDynamicRangeProfile(j);
            } else if (j != 1) {
                StringBuilder sbM2 = px3.m(i7, "Cannot set dynamicRangeProfile to a non-default value on API ", ". This may result in unexpected behavior. Requested ");
                sbM2.append((Object) po8.a(j));
                Log.w("CXCP", sbM2.toString());
            }
        }
        if (ro8Var != null && Build.VERSION.SDK_INT >= 33) {
            outputConfiguration.setStreamUseCase(ro8Var.a);
        }
        if (!list.isEmpty()) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 31) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    throw hh3.h(it);
                }
            } else {
                Log.w("CXCP", "Cannot add sensorPixelModeUsed value on API " + i8 + ". This may result in unexpected behavior. Requested " + list);
            }
        }
        outputConfiguration.getMaxSharedSurfaceCount();
        return new zn(outputConfiguration);
    }

    public static jc6 j(String str) {
        str.getClass();
        return new jc6(str, null, false);
    }

    public static String m(int i, boolean z, h20 h20Var) {
        lr8 lr8Var;
        String strG;
        String strG2;
        String strG3;
        StringBuilder sb;
        String strG4;
        h20Var.getClass();
        if (i < 60) {
            return (z ? ju7.b : ju7.a).b(h20Var);
        }
        if (i < 3600) {
            lr8Var = new lr8(Integer.valueOf(i / 60), ju7.h);
        } else if (i < 86400) {
            lr8Var = new lr8(Integer.valueOf(i / 3600), ju7.g);
        } else if (i < 604800) {
            lr8Var = new lr8(Integer.valueOf(i / 86400), ju7.e);
        } else {
            lr8Var = i < 2592000 ? new lr8(Integer.valueOf(i / 604800), ju7.r) : new lr8(Integer.valueOf(i / 2592000), ju7.i);
        }
        int iIntValue = ((Number) lr8Var.a).intValue();
        i30 i30Var = (i30) lr8Var.b;
        if (z) {
            strG = ih1.g(iIntValue, i30Var.a);
        } else {
            strG = iIntValue + i30Var.a + " ago";
        }
        if (z) {
            strG2 = ih1.g(iIntValue, i30Var.b);
        } else {
            strG2 = iIntValue + i30Var.b + " 전";
        }
        if (z) {
            strG3 = ih1.g(iIntValue, i30Var.c);
        } else {
            strG3 = iIntValue + i30Var.c + "前";
        }
        String strB = i30Var.b(h20.TR);
        if (z) {
            sb = new StringBuilder();
            sb.append(iIntValue);
            sb.append(" ");
        } else {
            sb = new StringBuilder();
            sb.append(iIntValue);
            sb.append(" ");
            sb.append(strB);
            strB = " önce";
        }
        sb.append(strB);
        String string = sb.toString();
        h20 h20Var2 = h20.ZH_HANT;
        if (z) {
            strG4 = ih1.g(iIntValue, i30Var.b(h20Var2));
        } else {
            strG4 = iIntValue + i30Var.b(h20Var2) + "前";
        }
        String str = h20Var.a;
        int iHashCode = str.hashCode();
        if (iHashCode != -372468770) {
            if (iHashCode != 3383) {
                if (iHashCode != 3428) {
                    if (iHashCode == 3710 && str.equals("tr")) {
                        return string;
                    }
                } else if (str.equals("ko")) {
                    return strG2;
                }
            } else if (str.equals("ja")) {
                return strG3;
            }
        } else if (str.equals("zh-Hant")) {
            return strG4;
        }
        return strG;
    }

    public static sl5 p(KeyEvent keyEvent) {
        keyEvent.getClass();
        if (keyEvent.getKeyCode() != 66 || keyEvent.getDeviceId() == -1 || (keyEvent.getFlags() & 2) != 0 || keyEvent.isAltPressed() || keyEvent.isCtrlPressed() || keyEvent.isMetaPressed()) {
            return null;
        }
        return keyEvent.isShiftPressed() ? sl5.c : sl5.b;
    }

    public static jc6 q(boolean z) {
        return new jc6("", null, z);
    }

    public static jc6 r(Map map) {
        return new jc6("", map, true);
    }

    @Override // defpackage.y31
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.x41
    public byte[] b(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // defpackage.t21
    public p24 c() {
        return X;
    }

    @Override // defpackage.hg3
    public Object d(Object obj) {
        return (RequestBody) obj;
    }

    @Override // defpackage.ubb
    public boolean e(Object obj, Object obj2) {
        return rg6.d(obj, obj2);
    }

    @Override // defpackage.t21
    public long f() {
        return 9205357640488583168L;
    }

    @Override // defpackage.tp4
    public Object g(String str, Provider provider) {
        return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
    }

    @Override // defpackage.t21
    public vv6 getLayoutDirection() {
        return g;
    }

    @Override // defpackage.uu9
    public fu9 h(fu9 fu9Var, tm8 tm8Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) fu9Var.get()).compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        fu9Var.c();
        return new ft(byteArrayOutputStream.toByteArray());
    }

    @Override // defpackage.y31
    public Object l(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    @Override // defpackage.q23
    public Object n(v7 v7Var) {
        return new j48(v7Var.c(ei9.a(i48.class)));
    }

    public int o(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // defpackage.vg8
    public Object s() {
        return new ConcurrentSkipListMap();
    }

    public String toString() {
        switch (this.a) {
            case 7:
                return "NoDeclaredBrand";
            case 10:
                return "StructuralEqualityPolicy";
            default:
                return super.toString();
        }
    }
}

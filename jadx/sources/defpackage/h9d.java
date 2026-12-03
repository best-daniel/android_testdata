package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.text.TextUtils;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.protobuf.a;
import com.google.protobuf.d;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h9d implements de3, a81, z61, vg8, a69, r30, pt3, pw4, l08 {
    public static h9d c;
    public static final cd5 d = new cd5(1);
    public static final jr6 e = new jr6();
    public final /* synthetic */ int a;
    public Object b;

    public h9d(int i) {
        mx7 mx7Var;
        this.a = i;
        switch (i) {
            case 3:
                wte wteVar = wte.c;
                lpc lpcVar = new lpc(new rse[]{pt2.z1, e}, 12);
                Charset charset = bqe.a;
                this.b = lpcVar;
                break;
            case 11:
                break;
            case 20:
                this.b = new ConcurrentHashMap(16);
                break;
            case 21:
                this.b = new ArrayDeque();
                break;
            case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                this.b = new nn6(4, false);
                break;
            default:
                try {
                    mx7Var = (mx7) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    mx7Var = d;
                }
                mx7[] mx7VarArr = {cd5.b, mx7Var};
                wn7 wn7Var = new wn7();
                wn7Var.a = mx7VarArr;
                Charset charset2 = vb6.a;
                this.b = wn7Var;
                break;
        }
    }

    public static synchronized h9d D(Context context) {
        h9d h9dVar;
        Context applicationContext = context.getApplicationContext();
        synchronized (h9d.class) {
            h9dVar = c;
            if (h9dVar == null) {
                h9dVar = new h9d(applicationContext);
                c = h9dVar;
            }
        }
        return h9dVar;
        return h9dVar;
    }

    public static void r(h9d h9dVar, float f, float f2, int i) {
        b20 b20Var = (b20) h9dVar.b;
        if ((i & 4) != 0) {
            f = Float.intBitsToFloat((int) (b20Var.L() >> 32));
        }
        float f3 = f;
        if ((i & 8) != 0) {
            f2 = Float.intBitsToFloat((int) (b20Var.L() & 4294967295L));
        }
        h9dVar.q(0.0f, 0.0f, f3, f2, 1);
    }

    public void A(int i, d51 d51Var) {
        d dVar = (d) this.b;
        dVar.r(i, 2);
        dVar.m(d51Var);
    }

    public void B(int i, Object obj, aba abaVar) {
        d dVar = (d) this.b;
        dVar.r(i, 3);
        abaVar.g((a) obj, dVar.a);
        dVar.r(i, 4);
    }

    public void C(int i, Object obj, aba abaVar) {
        d dVar = (d) this.b;
        a aVar = (a) obj;
        dVar.r(i, 2);
        dVar.s(aVar.a(abaVar));
        abaVar.g(aVar, dVar.a);
    }

    public synchronized void E() {
        rmb rmbVar = (rmb) this.b;
        ReentrantLock reentrantLock = rmbVar.a;
        reentrantLock.lock();
        try {
            rmbVar.b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.pt3
    public int a() {
        return g() | (g() << 8);
    }

    @Override // defpackage.z61
    public Type b() {
        return (Type) this.b;
    }

    @Override // defpackage.a81
    public boolean c() {
        return true;
    }

    @Override // defpackage.a81
    public Boolean d(boolean z) {
        int i = Build.VERSION.SDK_INT;
        hf0 hf0Var = (hf0) this.b;
        AudioManager audioManager = hf0Var.a;
        if (i < 31) {
            return Boolean.valueOf(audioManager.isSpeakerphoneOn() == z);
        }
        AudioDeviceInfo communicationDevice = audioManager.getCommunicationDevice();
        if (communicationDevice == null) {
            return null;
        }
        AudioDeviceInfo audioDeviceInfoC = hf0Var.c(z);
        return Boolean.valueOf(audioDeviceInfoC != null && communicationDevice.getId() == audioDeviceInfoC.getId());
    }

    @Override // defpackage.pt3
    public int e(byte[] bArr, int i) throws DefaultImageHeaderParser$Reader$EndOfFileException {
        int i2 = 0;
        int i3 = 0;
        while (i2 < i && (i3 = ((InputStream) this.b).read(bArr, i2, i - i2)) != -1) {
            i2 += i3;
        }
        if (i2 == 0 && i3 == -1) {
            throw new DefaultImageHeaderParser$Reader$EndOfFileException();
        }
        return i2;
    }

    @Override // defpackage.r30
    public Object f(fja fjaVar, Float f, Float f2, Function1 function1, tab tabVar) {
        Object objA = tze.a(fjaVar, f.floatValue(), kid.a(0.0f, f2.floatValue(), 28), (rq3) this.b, function1, tabVar);
        return objA == zh3.a ? objA : (cu) objA;
    }

    @Override // defpackage.pt3
    public short g() throws IOException {
        int i = ((InputStream) this.b).read();
        if (i != -1) {
            return (short) i;
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    @Override // defpackage.z61
    public Object h(ci8 ci8Var) {
        k13 k13Var = new k13(ci8Var);
        ci8Var.p(new yn7(k13Var, 16));
        return k13Var;
    }

    public boolean i(int i, int i2) {
        e80 e80Var = (e80) this.b;
        Object obj = e80Var.a.get(i);
        Object obj2 = e80Var.b.get(i2);
        if (obj != null && obj2 != null) {
            yn7 yn7Var = e80Var.d.b;
            return ((AutocompletePrediction) obj).equals((AutocompletePrediction) obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        lb8.q();
        return false;
    }

    public boolean j(int i, int i2) {
        e80 e80Var = (e80) this.b;
        Object obj = e80Var.a.get(i);
        Object obj2 = e80Var.b.get(i2);
        if (obj == null || obj2 == null) {
            return obj == null && obj2 == null;
        }
        yn7 yn7Var = e80Var.d.b;
        try {
            return ((AutocompletePrediction) obj).b().equals(((AutocompletePrediction) obj2).b());
        } catch (Error | RuntimeException e2) {
            pgf.b(e2);
            throw e2;
        }
    }

    @Override // defpackage.pw4
    public Object k() {
        jn jnVar = (jn) this.b;
        return new com.bumptech.glide.load.engine.a((dp4) jnVar.c, (zr2) jnVar.d);
    }

    @Override // defpackage.a69
    public long l(ta6 ta6Var, long j, vv6 vv6Var, long j2) {
        long j3 = ((pa6) ((ma5) this.b).invoke()).a;
        int iB = tjf.b(ta6Var.a + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), vv6Var == vv6.a);
        return (((long) tjf.b(ta6Var.b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true)) & 4294967295L) | (((long) iB) << 32);
    }

    public void m(ko koVar, int i) {
        ((b20) this.b).B().e(koVar, i);
    }

    @Override // defpackage.a81
    public boolean n() {
        int i = Build.VERSION.SDK_INT;
        AudioManager audioManager = ((hf0) this.b).a;
        if (i >= 31) {
            List availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
            availableCommunicationDevices.getClass();
            if (!availableCommunicationDevices.isEmpty()) {
                Iterator it = availableCommunicationDevices.iterator();
                while (it.hasNext()) {
                    if (hf0.q.contains(Integer.valueOf(((AudioDeviceInfo) it.next()).getType()))) {
                        return true;
                    }
                }
            }
        } else {
            AudioDeviceInfo[] devices = audioManager.getDevices(2);
            devices.getClass();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (hf0.q.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.a81
    public Object o(boolean z, jf3 jf3Var) {
        int i = Build.VERSION.SDK_INT;
        hf0 hf0Var = (hf0) this.b;
        AudioManager audioManager = hf0Var.a;
        if (i < 31) {
            audioManager.setSpeakerphoneOn(z);
            return Boolean.TRUE;
        }
        AudioDeviceInfo audioDeviceInfoC = hf0Var.c(z);
        return audioDeviceInfoC == null ? Boolean.FALSE : Boolean.valueOf(audioManager.setCommunicationDevice(audioDeviceInfoC));
    }

    @Override // defpackage.l08
    public k08 p(b20 b20Var) {
        return new p06((nn6) this.b);
    }

    public void q(float f, float f2, float f3, float f4, int i) {
        ((b20) this.b).B().m(f, f2, f3, f4, i);
    }

    @Override // defpackage.vg8
    public Object s() {
        switch (this.a) {
            case 14:
                Class cls = (Class) this.b;
                try {
                    return zic.a.a(cls);
                } catch (Exception e2) {
                    lb8.p(oe9.l(cls, "Unable to create instance of ", ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem."), e2);
                    return null;
                }
            default:
                Constructor constructor = (Constructor) this.b;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e3) {
                    qg6 qg6Var = cp9.a;
                    lb8.p("Unexpected IllegalAccessException occurred (Gson 2.10). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e3);
                    return null;
                } catch (InstantiationException e4) {
                    throw new RuntimeException("Failed to invoke constructor '" + cp9.b(constructor) + "' with no args", e4);
                } catch (InvocationTargetException e5) {
                    lb8.p("Failed to invoke constructor '" + cp9.b(constructor) + "' with no args", e5.getCause());
                    return null;
                }
        }
    }

    @Override // defpackage.pt3
    public long skip(long j) throws IOException {
        InputStream inputStream = (InputStream) this.b;
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                jSkip = 1;
            }
            j2 -= jSkip;
        }
        return j - j2;
    }

    public void t(int i, int i2) {
        e80 e80Var = (e80) this.b;
        Object obj = e80Var.a.get(i);
        Object obj2 = e80Var.b.get(i2);
        if (obj == null || obj2 == null) {
            lb8.q();
        } else {
            yn7 yn7Var = e80Var.d.b;
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "ResolvedFeatureGroup(features=" + ((LinkedHashSet) this.b) + ')';
            default:
                return super.toString();
        }
    }

    public List u() {
        f82 f82Var = (f82) this.b;
        if (f82Var == null) {
            return bn4.a;
        }
        List list = f82Var.a.g().k;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object obj = ((l07) it.next()).l;
            String str = obj instanceof String ? (String) obj : null;
            tm2 tm2Var = str != null ? (tm2) f82Var.r.get(str) : null;
            if (tm2Var != null) {
                arrayList.add(tm2Var);
            }
        }
        return arrayList;
    }

    public void v(float f, float f2, float f3, float f4) {
        b20 b20Var = (b20) this.b;
        qi1 qi1VarB = b20Var.B();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (b20Var.L() >> 32)) - (f3 + f);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (b20Var.L() & 4294967295L)) - (f4 + f2))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) < 0.0f) {
            n86.a("Width and height must be greater than or equal to zero");
        }
        b20Var.a0(jFloatToRawIntBits);
        qi1VarB.n(f, f2);
    }

    public void w(float f, long j) {
        qi1 qi1VarB = ((b20) this.b).B();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        qi1VarB.n(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        qi1VarB.c(f);
        qi1VarB.n(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public void x(float f, float f2, long j) {
        qi1 qi1VarB = ((b20) this.b).B();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        qi1VarB.n(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        qi1VarB.b(f, f2);
        qi1VarB.n(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public void y(String str, d92 d92Var, boolean z) {
        str.getClass();
        f82 f82Var = (f82) this.b;
        if (f82Var != null) {
            f82Var.w = new s7b(str, d92Var, z);
            f82Var.b();
        }
    }

    public void z(float f, float f2) {
        ((b20) this.b).B().n(f, f2);
    }

    public h9d(Context context) {
        String strE;
        this.a = 0;
        rmb rmbVarA = rmb.a(context);
        this.b = rmbVarA;
        rmbVarA.b();
        String strE2 = rmbVarA.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strE2) || (strE = rmbVarA.e(rmb.f("googleSignInOptions", strE2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.a(strE);
        } catch (JSONException unused) {
        }
    }

    public h9d(File file) {
        this.a = 28;
        this.b = new x23(file, (Long) 268435456L);
    }

    public h9d(gr9 gr9Var) {
        this.a = 27;
        this.b = Collections.unmodifiableMap(new HashMap(gr9Var.a));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029 A[PHI: r10
      0x0029: PHI (r10v1 int) = (r10v0 int), (r10v3 int), (r10v4 int) binds: [B:5:0x0019, B:10:0x0022, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    public h9d(int[] iArr, float[] fArr, float[][] fArr2) {
        int i;
        this.a = 6;
        int i2 = 1;
        int length = fArr.length - 1;
        u30[][] u30VarArr = new u30[length][];
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i5 < length) {
            int i6 = iArr[i5];
            int i7 = 3;
            if (i6 == 0) {
                i = i7;
            } else if (i6 == i2) {
                i3 = i2;
                i = i3;
            } else {
                if (i6 != 2) {
                    if (i6 != 3) {
                        i7 = 4;
                        if (i6 != 4) {
                            i7 = 5;
                            if (i6 != 5) {
                                i = i4;
                            } else {
                                i = i7;
                            }
                        } else {
                            i = i7;
                        }
                    } else {
                        if (i3 != i2) {
                            i3 = i2;
                        }
                        i = i3;
                    }
                }
                i3 = 2;
                i = i3;
            }
            float[] fArr3 = fArr2[i5];
            int i8 = i5 + 1;
            float[] fArr4 = fArr2[i8];
            float f = fArr[i5];
            float f2 = fArr[i8];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            u30[] u30VarArr2 = new u30[length2];
            int i9 = 0;
            while (i9 < length2) {
                int i10 = i9 * 2;
                int i11 = i9;
                int i12 = i10 + 1;
                u30VarArr2[i11] = new u30(i, f, f2, fArr3[i10], fArr3[i12], fArr4[i10], fArr4[i12]);
                i9 = i11 + 1;
            }
            u30VarArr[i5] = u30VarArr2;
            i5 = i8;
            i4 = i;
            i2 = 1;
        }
        this.b = u30VarArr;
    }

    public h9d(d dVar) {
        this.a = 12;
        Charset charset = vb6.a;
        this.b = dVar;
        dVar.a = this;
    }

    public h9d(TextView textView) {
        this.a = 24;
        this.b = new mm4(textView);
    }

    public /* synthetic */ h9d(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}

package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ImageDecoder;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.net.Uri;
import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.Range;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.container.ObuParser$NotYetImplementedException;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.zxing.NotFoundException;
import com.kakao.sdk.common.model.ApplicationContextInfo;
import com.linecorp.linesdk.LineApiError;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.GZIPInputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.functions.Function1;
import livekit.org.webrtc.FrameCryptorFactory;
import livekit.org.webrtc.FrameCryptorKeyProvider;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class c96 implements yr2, h5d, kzb, lu9 {
    public static b2d X;
    public static final c96 Y;
    public static final int[] d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final byte[] e = new byte[0];
    public static final c96 f;
    public static final Object g;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        f = new c96(3, new mr8(fValueOf2, fValueOf2), new mr8(fValueOf, fValueOf));
        g = new Object();
        Object obj = null;
        Y = new c96(5, obj, obj);
    }

    public c96(int i) {
        this.a = i;
        switch (i) {
            case 16:
                this.b = new Rect();
                this.c = new Rect();
                return;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                this.b = ByteBuffer.allocateDirect(500);
                return;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return;
            default:
                ApplicationContextInfo applicationContextInfoA = nq6.a();
                this.c = new SecureRandom();
                char[] charArray = applicationContextInfoA.d().substring(0, Math.min(applicationContextInfoA.d().length(), 16)).toCharArray();
                charArray.getClass();
                PBEKeySpec pBEKeySpec = new PBEKeySpec(charArray, applicationContextInfoA.f(), ModuleDescriptor.MODULE_VERSION, 256);
                try {
                    this.b = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2withHmacSHA1").generateSecret(pBEKeySpec).getEncoded(), "AES");
                    return;
                } finally {
                    pBEKeySpec.clearPassword();
                }
        }
    }

    public static HttpURLConnection B(Uri uri) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
        if (uRLConnectionOpenConnection instanceof HttpsURLConnection) {
            return (HttpURLConnection) uRLConnectionOpenConnection;
        }
        ms4.m(uri, "The scheme of the server url must be https.");
        return null;
    }

    public static void G(HttpURLConnection httpURLConnection, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public static Task e(Context context, Intent intent, boolean z) {
        b2d b2dVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (g) {
            try {
                b2dVar = X;
                if (b2dVar == null) {
                    b2dVar = new b2d(context);
                    X = b2dVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            return b2dVar.b(intent).continueWith(new g81(0), new ms4(7));
        }
        if (hxa.y().A(context)) {
            synchronized (rof.a) {
                try {
                    rof.b(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        rof.b.a();
                    }
                    b2dVar.b(intent).addOnCompleteListener(new uyb(intent, 6));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            b2dVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    public static c96 h(c96 c96Var, we8 we8Var, f5c f5cVar, int i) {
        uv6 uv6Var = we8Var;
        if ((i & 1) != 0) {
            uv6Var = (uv6) c96Var.b;
        }
        if ((i & 2) != 0) {
            f5cVar = (f5c) c96Var.c;
        }
        c96Var.getClass();
        return new c96(5, uv6Var, f5cVar);
    }

    public static ft k(ImageDecoder.Source source, int i, int i2, tm8 tm8Var) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new uu3(i, i2, tm8Var));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new ft((AnimatedImageDrawable) drawableDecodeDrawable, 0);
        }
        omc.h(drawableDecodeDrawable, "Received unexpected drawable type for animated image, failing: ");
        return null;
    }

    public static u37 o(HttpURLConnection httpURLConnection, av9 av9Var, av9 av9Var2) throws IOException {
        InputStream inputStream = httpURLConnection.getResponseCode() < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
        List<String> list = httpURLConnection.getHeaderFields().get("Content-Encoding");
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).equalsIgnoreCase("gzip")) {
                    inputStream = new GZIPInputStream(inputStream);
                    break;
                }
            }
        }
        int responseCode = httpURLConnection.getResponseCode();
        try {
            if (responseCode == 200 || responseCode == 204) {
                return av9Var == null ? u37.d : u37.b(av9Var.j(inputStream));
            }
            return u37.a(v37.d, new LineApiError(responseCode, 3, (String) av9Var2.j(inputStream)));
        } catch (IOException e2) {
            return u37.a(v37.f, new LineApiError(e2, 2));
        }
    }

    public HttpURLConnection A(Uri uri) throws IOException {
        HttpURLConnection httpURLConnectionB = B(uri);
        httpURLConnectionB.setInstanceFollowRedirects(true);
        httpURLConnectionB.setRequestProperty("User-Agent", ((yaa) this.b).v());
        httpURLConnectionB.setRequestProperty("Accept-Encoding", "gzip");
        httpURLConnectionB.setConnectTimeout(90000);
        httpURLConnectionB.setReadTimeout(90000);
        httpURLConnectionB.setRequestMethod("GET");
        return httpURLConnectionB;
    }

    public HttpURLConnection C(Uri uri, int i) throws IOException {
        HttpURLConnection httpURLConnectionB = B(uri);
        httpURLConnectionB.setInstanceFollowRedirects(true);
        httpURLConnectionB.setRequestProperty("User-Agent", ((yaa) this.b).v());
        httpURLConnectionB.setRequestProperty("Accept-Encoding", "gzip");
        httpURLConnectionB.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        httpURLConnectionB.setRequestProperty("Content-Length", String.valueOf(i));
        httpURLConnectionB.setConnectTimeout(90000);
        httpURLConnectionB.setReadTimeout(90000);
        httpURLConnectionB.setRequestMethod("POST");
        httpURLConnectionB.setDoOutput(true);
        return httpURLConnectionB;
    }

    public u37 D(Uri uri, LinkedHashMap linkedHashMap, av9 av9Var) {
        byte[] bytes;
        Map map = Collections.EMPTY_MAP;
        HttpURLConnection httpURLConnectionC = null;
        if (linkedHashMap.isEmpty()) {
            bytes = e;
        } else {
            Uri.Builder builderBuildUpon = Uri.parse("").buildUpon();
            djf.b(builderBuildUpon, linkedHashMap);
            try {
                bytes = builderBuildUpon.build().getEncodedQuery().getBytes("UTF-8");
            } catch (UnsupportedEncodingException e2) {
                ms4.l(e2);
                return null;
            }
        }
        try {
            try {
                httpURLConnectionC = C(uri, bytes.length);
                G(httpURLConnectionC, map);
                httpURLConnectionC.connect();
                OutputStream outputStream = httpURLConnectionC.getOutputStream();
                outputStream.write(bytes);
                outputStream.flush();
                u37 u37VarO = o(httpURLConnectionC, av9Var, (oo6) this.c);
                httpURLConnectionC.disconnect();
                return u37VarO;
            } catch (IOException e3) {
                u37 u37VarA = u37.a(v37.c, new LineApiError(e3));
                if (httpURLConnectionC != null) {
                    httpURLConnectionC.disconnect();
                }
                return u37VarA;
            }
        } catch (Throwable th) {
            if (httpURLConnectionC != null) {
                httpURLConnectionC.disconnect();
            }
            throw th;
        }
    }

    public Task E(final Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        final Context context = (Context) this.b;
        g81 g81Var = (g81) this.c;
        boolean z = context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? Tasks.call(g81Var, new lp3(2, context, intent)).continueWithTask(g81Var, new Continuation() { // from class: kx4
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return ((Integer) task.getResult()).intValue() != 402 ? task : c96.e(context, intent, z2).continueWith(new g81(0), new ms4(6));
            }
        }) : e(context, intent, z2);
    }

    public void F(boolean z) {
        om4 om4Var = (om4) ((hs3) this.c).c;
        if (om4Var.c != z) {
            if (om4Var.b != null) {
                fl4 fl4VarA = fl4.a();
                nm4 nm4Var = om4Var.b;
                t40 t40Var = fl4VarA.b;
                frf.d(nm4Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = fl4VarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    ArrayList arrayList = new ArrayList();
                    t40Var.getClass();
                    m40 m40Var = new m40(t40Var);
                    while (m40Var.hasNext()) {
                        dl4 dl4Var = (dl4) m40Var.next();
                        if (dl4Var.a == nm4Var) {
                            arrayList.add(dl4Var);
                        }
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        t40Var.remove((dl4) obj);
                    }
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            om4Var.c = z;
            if (z) {
                om4.a(om4Var.a, fl4.a().c());
            }
        }
    }

    public Drawable H(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = H(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    public void I(ArrayList arrayList) {
        lh8 lh8Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((kh8) arrayList.get(i)).a == 1) {
                try {
                    lh8Var = new lh8((kh8) arrayList.get(i));
                } catch (ObuParser$NotYetImplementedException unused) {
                    lh8Var = null;
                }
                this.c = lh8Var;
            }
        }
    }

    @Override // defpackage.h5d
    public float a() {
        Object upper = ((Range) this.c).getUpper();
        upper.getClass();
        return ((Number) upper).floatValue();
    }

    @Override // defpackage.kzb
    public void b(e26 e26Var) {
        ir8 ir8VarJ;
        t46 t46Var = (t46) this.b;
        z70 z70Var = (z70) this.c;
        ir8 ir8VarA = e26Var != null ? bte.a(e26Var, t46Var.a) : null;
        if (ir8VarA == null && ((Boolean) jrf.b(t46Var, g5f.a)).booleanValue() && (ir8VarJ = z70Var.j()) != null) {
            ir8VarA = ir8VarJ;
        }
        z70Var.n(new w70(ir8VarA));
    }

    @Override // defpackage.yr2
    public String c(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        str.getClass();
        byte[] bArr = new byte[12];
        ((SecureRandom) this.c).nextBytes(bArr);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, (SecretKeySpec) this.b, new GCMParameterSpec(128, bArr));
        byte[] bytes = str.getBytes(zq1.a);
        bytes.getClass();
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        bArrDoFinal.getClass();
        String strEncodeToString = Base64.encodeToString(x40.E(bArr, bArrDoFinal), 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    @Override // defpackage.h5d
    public float d() {
        Object lower = ((Range) this.c).getLower();
        lower.getClass();
        return ((Number) lower).floatValue();
    }

    @Override // defpackage.yr2
    public String f(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDecode = Base64.decode(str, 2);
        if (bArrDecode.length < 28) {
            oq3.n("Invalid encrypted payload.");
            return null;
        }
        byte[] bArrQ = x40.q(bArrDecode, 0, 12);
        byte[] bArrQ2 = x40.q(bArrDecode, 12, bArrDecode.length);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, (SecretKeySpec) this.b, new GCMParameterSpec(128, bArrQ));
        byte[] bArrDoFinal = cipher.doFinal(bArrQ2);
        bArrDoFinal.getClass();
        return new String(bArrDoFinal, zq1.a);
    }

    public boolean g(int i) {
        return ((t15) this.b).a.get(i);
    }

    @Override // defpackage.h5d
    public Rect i() {
        gf1 gf1Var = ((qf1) this.b).b;
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        key.getClass();
        Object objD = ((ya1) gf1Var).d(key);
        objD.getClass();
        return (Rect) objD;
    }

    @Override // defpackage.h5d
    public wx3 j(okc okcVar) {
        okcVar.getClass();
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        key.getClass();
        ArrayList arrayListP = kv2.p(key);
        if (Build.VERSION.SDK_INT >= 34) {
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_SETTINGS_OVERRIDE;
            key2.getClass();
            arrayListP.add(key2);
        }
        return okcVar.h(arrayListP);
    }

    public u37 l(Uri uri, Map map, Map map2, av9 av9Var) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        djf.b(builderBuildUpon, map2);
        HttpURLConnection httpURLConnectionA = null;
        try {
            try {
                httpURLConnectionA = A(builderBuildUpon.build());
                G(httpURLConnectionA, map);
                httpURLConnectionA.connect();
                u37 u37VarO = o(httpURLConnectionA, av9Var, (oo6) this.c);
                httpURLConnectionA.disconnect();
                return u37VarO;
            } catch (IOException e2) {
                u37 u37VarA = u37.a(v37.c, new LineApiError(e2));
                if (httpURLConnectionA != null) {
                    httpURLConnectionA.disconnect();
                }
                return u37VarA;
            }
        } catch (Throwable th) {
            if (httpURLConnectionA != null) {
                httpURLConnectionA.disconnect();
            }
            throw th;
        }
    }

    @Override // defpackage.h5d
    public wx3 m(okc okcVar) {
        okcVar.getClass();
        float fD = d();
        if (1.0f > a() || fD > 1.0f) {
            oq3.n("Failed requirement.");
            return null;
        }
        LinkedHashMap linkedHashMapI = jq7.i(new lr8(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(1.0f)));
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ff1 ff1Var = gf1.o;
            gf1 gf1Var = ((qf1) this.b).b;
            ff1Var.getClass();
            gf1Var.getClass();
            if (i >= 34) {
                CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES;
                key.getClass();
                int[] iArr = (int[]) ((ya1) gf1Var).d(key);
                if (iArr != null && x40.h(iArr, 1)) {
                    linkedHashMapI.put(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1);
                }
            }
        }
        return okcVar.k(linkedHashMapI, mkc.b);
    }

    public xt0 n() throws NotFoundException {
        int[] iArr;
        xt0 xt0Var = (xt0) this.c;
        if (xt0Var != null) {
            return xt0Var;
        }
        hxa hxaVar = (hxa) this.b;
        xt0 xt0Var2 = (xt0) hxaVar.e;
        if (xt0Var2 == null) {
            ps8 ps8Var = (ps8) hxaVar.b;
            int i = ps8Var.b;
            int i2 = ps8Var.c;
            int i3 = 0;
            boolean z = true;
            if (i < 40 || i2 < 40) {
                xt0 xt0Var3 = new xt0(i, i2);
                if (((byte[]) hxaVar.c).length < i) {
                    hxaVar.c = new byte[i];
                }
                int i4 = 0;
                while (true) {
                    iArr = (int[]) hxaVar.d;
                    if (i4 >= 32) {
                        break;
                    }
                    iArr[i4] = 0;
                    i4++;
                }
                for (int i5 = 1; i5 < 5; i5++) {
                    byte[] bArrE = ps8Var.e((byte[]) hxaVar.c, (i2 * i5) / 5);
                    int i6 = (i * 4) / 5;
                    for (int i7 = i / 5; i7 < i6; i7++) {
                        int i8 = (bArrE[i7] & 255) >> 3;
                        iArr[i8] = iArr[i8] + 1;
                    }
                }
                int length = iArr.length;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < length; i12++) {
                    int i13 = iArr[i12];
                    if (i13 > i9) {
                        i11 = i12;
                        i9 = i13;
                    }
                    if (i13 > i10) {
                        i10 = i13;
                    }
                }
                int i14 = 0;
                int i15 = 0;
                for (int i16 = 0; i16 < length; i16++) {
                    int i17 = i16 - i11;
                    int i18 = iArr[i16] * i17 * i17;
                    if (i18 > i15) {
                        i14 = i16;
                        i15 = i18;
                    }
                }
                if (i11 <= i14) {
                    int i19 = i11;
                    i11 = i14;
                    i14 = i19;
                }
                if (i11 - i14 <= length / 16) {
                    throw NotFoundException.a();
                }
                int i20 = i11 - 1;
                int i21 = -1;
                int i22 = i20;
                while (i20 > i14) {
                    int i23 = i20 - i14;
                    int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
                    if (i24 > i21) {
                        i22 = i20;
                        i21 = i24;
                    }
                    i20--;
                }
                int i25 = i22 << 3;
                byte[] bArrD = ps8Var.d();
                for (int i26 = 0; i26 < i2; i26++) {
                    int i27 = i26 * i;
                    for (int i28 = 0; i28 < i; i28++) {
                        if ((bArrD[i27 + i28] & 255) < i25) {
                            xt0Var3.e(i28, i26);
                        }
                    }
                }
                hxaVar.e = xt0Var3;
                xt0Var2 = xt0Var3;
            } else {
                byte[] bArrD2 = ps8Var.d();
                int i29 = i >> 3;
                if ((i & 7) != 0) {
                    i29++;
                }
                int i30 = i2 >> 3;
                if ((i2 & 7) != 0) {
                    i30++;
                }
                int i31 = i2 - 8;
                int i32 = i - 8;
                int i33 = 2;
                int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i30, i29);
                int i34 = 0;
                while (true) {
                    int i35 = 8;
                    if (i34 >= i30) {
                        break;
                    }
                    int i36 = i3;
                    int i37 = i34 << 3;
                    if (i37 > i31) {
                        i37 = i31;
                    }
                    boolean z2 = z;
                    int i38 = i36;
                    while (i38 < i29) {
                        int i39 = i33;
                        int i40 = i38 << 3;
                        if (i40 > i32) {
                            i40 = i32;
                        }
                        int i41 = (i37 * i) + i40;
                        int i42 = i36;
                        int i43 = i42;
                        int i44 = i43;
                        int i45 = 255;
                        while (i42 < i35) {
                            byte[] bArr = bArrD2;
                            int i46 = i37;
                            int i47 = i36;
                            int i48 = i44;
                            int i49 = i45;
                            while (i47 < i35) {
                                int i50 = i47;
                                int i51 = bArr[i41 + i47] & 255;
                                i43 += i51;
                                if (i51 < i49) {
                                    i49 = i51;
                                }
                                if (i51 > i48) {
                                    i48 = i51;
                                }
                                i47 = i50 + 1;
                                i35 = 8;
                            }
                            if (i48 - i49 > 24) {
                                while (true) {
                                    i42++;
                                    i41 += i;
                                    if (i42 < 8) {
                                        int i52 = i36;
                                        for (int i53 = 8; i52 < i53; i53 = 8) {
                                            i43 += bArr[i41 + i52] & 255;
                                            i52++;
                                            i49 = i49;
                                        }
                                    }
                                }
                            }
                            i42++;
                            i41 += i;
                            i45 = i49;
                            bArrD2 = bArr;
                            i37 = i46;
                            i35 = 8;
                            i44 = i48;
                        }
                        byte[] bArr2 = bArrD2;
                        int i54 = i37;
                        int i55 = i43 >> 6;
                        int i56 = i45;
                        if (i44 - i56 <= 24) {
                            i55 = i56 / 2;
                            if (i34 > 0 && i38 > 0) {
                                int[] iArr3 = iArr2[i34 - 1];
                                int i57 = i38 - 1;
                                int i58 = (((iArr2[i34][i57] * 2) + iArr3[i38]) + iArr3[i57]) / 4;
                                if (i56 < i58) {
                                    i55 = i58;
                                }
                            }
                        }
                        iArr2[i34][i38] = i55;
                        i38++;
                        i33 = i39;
                        bArrD2 = bArr2;
                        i37 = i54;
                        i35 = 8;
                    }
                    i34++;
                    i3 = i36;
                    z = z2;
                }
                byte[] bArr3 = bArrD2;
                int i59 = i3;
                int i60 = i33;
                xt0Var2 = new xt0(i, i2);
                int i61 = i59;
                while (i61 < i30) {
                    int i62 = i61 << 3;
                    if (i62 > i31) {
                        i62 = i31;
                    }
                    int iMin = i61 < i60 ? 2 : Math.min(i61, i30 - 3);
                    int i63 = i59;
                    while (i63 < i29) {
                        int i64 = i63 << 3;
                        if (i64 > i32) {
                            i64 = i32;
                        }
                        int iMin2 = i63 < 2 ? 2 : Math.min(i63, i29 - 3);
                        int i65 = i61;
                        int i66 = -2;
                        int i67 = i59;
                        for (int i68 = 2; i66 <= i68; i68 = 2) {
                            int[] iArr4 = iArr2[iMin + i66];
                            i67 = iArr4[iMin2 - 2] + iArr4[iMin2 - 1] + iArr4[iMin2] + iArr4[iMin2 + 1] + iArr4[iMin2 + 2] + i67;
                            i66++;
                        }
                        int i69 = i67 / 25;
                        int i70 = (i62 * i) + i64;
                        int i71 = i29;
                        int i72 = i59;
                        while (true) {
                            if (i72 < 8) {
                                int i73 = i62;
                                int i74 = i59;
                                for (int i75 = 8; i74 < i75; i75 = 8) {
                                    int i76 = i74;
                                    if ((bArr3[i70 + i74] & 255) <= i69) {
                                        xt0Var2.e(i64 + i76, i73 + i72);
                                    }
                                    i74 = i76 + 1;
                                }
                                i72++;
                                i70 += i;
                                i62 = i73;
                            }
                        }
                        i63++;
                        i61 = i65;
                        i29 = i71;
                    }
                    i60 = 2;
                    i61++;
                }
                hxaVar.e = xt0Var2;
            }
        }
        this.c = xt0Var2;
        return xt0Var2;
    }

    @Override // defpackage.lu9
    public int p(tm8 tm8Var) {
        return 2;
    }

    public InputMethodManager q() {
        return (InputMethodManager) ((ex6) this.c).getValue();
    }

    public KeyListener r(KeyListener keyListener) {
        if ((keyListener instanceof NumberKeyListener) || (keyListener instanceof ol4)) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new ol4(keyListener);
    }

    public int s(String str) {
        Integer num = (Integer) ((LinkedHashMap) this.b).get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // defpackage.nn4
    public boolean t(Object obj, File file, tm8 tm8Var) {
        return ((au0) this.c).t(new pu0((ou0) this.b, ((BitmapDrawable) ((fu9) obj).get()).getBitmap()), file, tm8Var);
    }

    public String toString() {
        switch (this.a) {
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                try {
                    return n().toString();
                } catch (NotFoundException unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public dy7 u(String str) {
        if (!((ConcurrentHashMap) this.c).containsKey(str)) {
            synchronized (this) {
                try {
                    if (!((ConcurrentHashMap) this.c).containsKey(str)) {
                        try {
                            for (zy8 zy8Var : ky7.a(ls2.a(str))) {
                                pz0 pz0Var = (pz0) this.b;
                                b85 b85Var = (b85) pz0Var.c;
                                if (((String) ((co7) b85Var.c).a(zy8Var)).equals("001")) {
                                    ((b85) pz0Var.b).f(zy8Var);
                                } else {
                                    b85Var.f(zy8Var);
                                }
                            }
                            ((ConcurrentHashMap) this.c).put(str, str);
                        } catch (IllegalArgumentException | IllegalStateException e2) {
                            throw new IllegalStateException("Failed to read file ".concat(str), e2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (pz0) this.b;
    }

    public void v(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                yaa yaaVarY = yaa.y(absSeekBar.getContext(), attributeSet, d, i);
                Drawable drawableP = yaaVarY.p(0);
                if (drawableP != null) {
                    if (drawableP instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableP;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawableH = H(animationDrawable.getFrame(i2), true);
                            drawableH.setLevel(ModuleDescriptor.MODULE_VERSION);
                            animationDrawable2.addFrame(drawableH, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(ModuleDescriptor.MODULE_VERSION);
                        drawableP = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableP);
                }
                Drawable drawableP2 = yaaVarY.p(1);
                if (drawableP2 != null) {
                    absSeekBar.setProgressDrawable(H(drawableP2, false));
                }
                yaaVarY.C();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, hj9.i, i, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    F(z);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public ll4 w(InputConnection inputConnection, EditorInfo editorInfo) {
        hs3 hs3Var = (hs3) this.c;
        if (inputConnection == null) {
            return null;
        }
        return inputConnection instanceof ll4 ? (ll4) inputConnection : new ll4(editorInfo, inputConnection, (EditText) hs3Var.b);
    }

    public void x(ya yaVar) {
        ny7 ny7Var = (ny7) this.b;
        ((ActionMode.Callback) ny7Var.a).onDestroyActionMode(ny7Var.v(yaVar));
        gx gxVar = (gx) this.c;
        if (gxVar.J1 != null) {
            gxVar.z1.getDecorView().removeCallbacks(gxVar.K1);
        }
        if (gxVar.I1 != null) {
            cuc cucVar = gxVar.L1;
            if (cucVar != null) {
                cucVar.b();
            }
            cuc cucVarA = rsc.a(gxVar.I1);
            cucVarA.a(0.0f);
            gxVar.L1 = cucVarA;
            cucVarA.d(new xw(this, 2));
        }
        gxVar.H1 = null;
        ViewGroup viewGroup = gxVar.N1;
        WeakHashMap weakHashMap = rsc.a;
        viewGroup.requestApplyInsets();
        gxVar.I();
    }

    public boolean y(ya yaVar, Menu menu) {
        ViewGroup viewGroup = ((gx) this.c).N1;
        WeakHashMap weakHashMap = rsc.a;
        viewGroup.requestApplyInsets();
        ny7 ny7Var = (ny7) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) ny7Var.a;
        bsb bsbVarV = ny7Var.v(yaVar);
        t6b t6bVar = (t6b) ny7Var.d;
        Menu dx7Var = (Menu) t6bVar.get(menu);
        if (dx7Var == null) {
            dx7Var = new dx7((Context) ny7Var.b, (rv7) menu);
            t6bVar.put(menu, dx7Var);
        }
        return callback.onPrepareActionMode(bsbVarV, dx7Var);
    }

    public HttpURLConnection z(Uri uri, int i) throws IOException {
        HttpURLConnection httpURLConnectionB = B(uri);
        httpURLConnectionB.setInstanceFollowRedirects(true);
        httpURLConnectionB.setRequestProperty("User-Agent", ((yaa) this.b).v());
        httpURLConnectionB.setRequestProperty("Accept-Encoding", "gzip");
        httpURLConnectionB.setRequestProperty("Content-Type", "application/json");
        httpURLConnectionB.setRequestProperty("Content-Length", String.valueOf(i));
        httpURLConnectionB.setConnectTimeout(90000);
        httpURLConnectionB.setReadTimeout(90000);
        httpURLConnectionB.setRequestMethod("POST");
        httpURLConnectionB.setDoOutput(true);
        return httpURLConnectionB;
    }

    public /* synthetic */ c96(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public c96(String str, b7d b7dVar, i08 i08Var) {
        this.a = 15;
        this.c = str;
        this.b = b7dVar;
    }

    public /* synthetic */ c96(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public c96(ConstraintLayout constraintLayout, ProgressBar progressBar, Toolbar toolbar) {
        this.a = 9;
        this.b = progressBar;
        this.c = toolbar;
    }

    public c96(ls2 ls2Var, ky7 ky7Var, pz0 pz0Var) {
        this.a = 29;
        this.b = pz0Var;
        this.c = new ConcurrentHashMap();
    }

    public c96(int i, int i2) {
        this.a = 24;
        if (i2 != 0) {
            this.b = new LinkedHashMap();
            Charset charset = zq1.a;
            byte[] bytes = "LKFrameEncryptionKey".getBytes(charset);
            bytes.getClass();
            byte[] bytes2 = "LK-ROCKS".getBytes(charset);
            bytes2.getClass();
            FrameCryptorKeyProvider frameCryptorKeyProviderC = FrameCryptorFactory.c(i, i2, bytes, bytes2);
            frameCryptorKeyProviderC.getClass();
            this.c = frameCryptorKeyProviderC;
            return;
        }
        throw null;
    }

    public c96(EditText editText) {
        this.a = 18;
        this.b = editText;
        this.c = new hs3(editText);
    }

    public c96(View view) {
        this.a = 0;
        this.b = view;
        this.c = tob.c(d17.b, new wi2(this, 27));
    }

    public c96(Context context, int i) {
        this.a = i;
        switch (i) {
            case 4:
                this.b = context;
                this.c = new g81(0);
                break;
            default:
                this.b = new yaa(context);
                this.c = new oo6(11);
                break;
        }
    }

    public c96(tt0 tt0Var) {
        this.a = 22;
        this.c = tt0Var;
    }

    public c96(Map map, LinkedHashMap linkedHashMap) {
        this.a = 27;
        map.getClass();
        this.b = map;
        this.c = linkedHashMap;
    }

    public c96(t15 t15Var, SparseArray sparseArray) {
        this.a = 10;
        this.b = t15Var;
        SparseBooleanArray sparseBooleanArray = t15Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            crf.j(i, sparseBooleanArray.size());
            int iKeyAt = sparseBooleanArray.keyAt(i);
            mi miVar = (mi) sparseArray.get(iKeyAt);
            miVar.getClass();
            sparseArray2.append(iKeyAt, miVar);
        }
        this.c = sparseArray2;
    }

    public c96(wx2 wx2Var, Function1 function1) {
        this.a = 8;
        function1.getClass();
        this.b = wx2Var;
        this.c = function1;
    }

    public c96(List list) {
        this.a = 7;
        list.getClass();
        this.b = kv2.p(new ka(list, null));
    }

    public c96(ej ejVar) {
        this.a = 11;
        this.c = ejVar;
        this.b = new dj(ejVar);
    }

    public c96(gx gxVar, ny7 ny7Var) {
        this.a = 17;
        this.c = gxVar;
        this.b = ny7Var;
    }
}

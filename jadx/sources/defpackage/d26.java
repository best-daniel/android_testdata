package defpackage;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.utils.ImageUtil$CodecFailedException;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnSuccessListener;
import com.pickle.client.protocol.account.AccountApiRequestError;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwsHeader;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.SigningKeyResolver;
import io.jsonwebtoken.security.SecurityException;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import livekit.org.webrtc.audio.JavaAudioDeviceModule;
import okhttp3.HttpUrl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class d26 implements ve0, av9, OnSuccessListener, SigningKeyResolver, eb9, fsc, l08 {
    public final /* synthetic */ int a;
    public Object b;

    public d26(Context context) {
        boolean zIsEmpty;
        this.a = 29;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    zIsEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (zIsEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                synchronized (this) {
                    sharedPreferences.edit().clear().commit();
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    public static hj0 C(ui0 ui0Var) throws ImageCaptureException {
        hj0 hj0Var = ui0Var.a;
        h46 h46Var = (h46) hj0Var.a;
        Rect rect = hj0Var.e;
        try {
            byte[] bArrF = fue.f(h46Var, rect, ui0Var.b, hj0Var.f);
            try {
                ns4 ns4Var = new ns4(new at4(new ByteArrayInputStream(bArrF)));
                Size size = new Size(rect.width(), rect.height());
                Rect rect2 = new Rect(0, 0, rect.width(), rect.height());
                int i = hj0Var.f;
                Matrix matrix = hj0Var.g;
                RectF rectF = kcc.a;
                Matrix matrix2 = new Matrix(matrix);
                matrix2.postTranslate(-rect.left, -rect.top);
                return new hj0(bArrF, ns4Var, 256, size, rect2, i, matrix2, hj0Var.h);
            } catch (IOException e) {
                throw new ImageCaptureException(0, "Failed to extract Exif from YUV-generated JPEG", e);
            }
        } catch (ImageUtil$CodecFailedException e2) {
            throw new ImageCaptureException(1, "Failed to encode the image to JPEG.", e2);
        }
    }

    public static int E(d26 d26Var, int i, int i2, byte[] bArr, int i3) {
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            int i6 = i5 + 3;
            if (i6 > i3) {
                break;
            }
            short s = (short) (bArr[i5] & 255);
            short s2 = (short) (bArr[i5 + 1] & 255);
            short s3 = (short) ((s | (s2 << 8)) & 4095);
            short s4 = (short) (((((short) (bArr[i5 + 2] & 255)) << 4) | (s2 >> 4)) & 4095);
            if (s3 < 3329) {
                ((short[]) d26Var.b)[i + i4] = s3;
                i4++;
            }
            if (i4 < i2 && s4 < 3329) {
                ((short[]) d26Var.b)[i + i4] = s4;
                i4++;
            }
            i5 = i6;
        }
        return i4;
    }

    public static void l(d26 d26Var, d26 d26Var2, d26 d26Var3) {
        for (int i = 0; i < 64; i++) {
            short[] sArr = (short[]) d26Var.b;
            int i2 = i * 4;
            short[] sArr2 = (short[]) d26Var2.b;
            short s = sArr2[i2];
            int i3 = i2 + 1;
            short s2 = sArr2[i3];
            short[] sArr3 = (short[]) d26Var3.b;
            short s3 = sArr3[i2];
            short s4 = sArr3[i3];
            int i4 = i + 64;
            short[] sArr4 = iaf.a;
            iaf.a(sArr, i2, s, s2, s3, s4, sArr4[i4]);
            short[] sArr5 = (short[]) d26Var.b;
            int i5 = i2 + 2;
            short[] sArr6 = (short[]) d26Var2.b;
            short s5 = sArr6[i5];
            int i6 = i2 + 3;
            short s6 = sArr6[i6];
            short[] sArr7 = (short[]) d26Var3.b;
            iaf.a(sArr5, i5, s5, s6, sArr7[i5], sArr7[i6], (short) (sArr4[i4] * (-1)));
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static java.util.ArrayList x(defpackage.d26 r22, java.lang.String r23) {
        /*
            Method dump skipped, instruction units count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d26.x(d26, java.lang.String):java.util.ArrayList");
    }

    public void A(fo9 fo9Var, in0 in0Var, in0 in0Var2) {
        boolean zJ;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.c.n(fo9Var);
        recyclerView.g(fo9Var);
        fo9Var.n(false);
        bu3 bu3Var = (bu3) recyclerView.d2;
        bu3Var.getClass();
        int i = in0Var.a;
        int i2 = in0Var.b;
        View view = fo9Var.a;
        int left = in0Var2 == null ? view.getLeft() : in0Var2.a;
        int top = in0Var2 == null ? view.getTop() : in0Var2.b;
        if (fo9Var.h() || (i == left && i2 == top)) {
            bu3Var.o(fo9Var);
            bu3Var.g.add(fo9Var);
            zJ = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zJ = bu3Var.j(fo9Var, i, i2, left, top);
        }
        if (zJ) {
            recyclerView.U();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r1 != (-1)) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.hj0 B(defpackage.ui0 r11, int r12) {
        /*
            r10 = this;
            hj0 r11 = r11.a
            java.lang.Object r10 = r10.b
            r26 r10 = (defpackage.r26) r10
            java.lang.Object r0 = r11.a
            h46 r0 = (defpackage.h46) r0
            java.lang.Object r10 = r10.b
            androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk r10 = (androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk) r10
            r1 = 0
            if (r10 != 0) goto L29
            g46[] r10 = r0.g()
            r10 = r10[r1]
            java.nio.ByteBuffer r10 = r10.b()
            int r0 = r10.capacity()
            byte[] r0 = new byte[r0]
            r10.rewind()
            r10.get(r0)
        L27:
            r2 = r0
            goto L84
        L29:
            g46[] r10 = r0.g()
            r10 = r10[r1]
            java.nio.ByteBuffer r10 = r10.b()
            int r0 = r10.capacity()
            byte[] r2 = new byte[r0]
            r10.rewind()
            r10.get(r2)
            r3 = 2
            r4 = r3
        L41:
            int r5 = r4 + 4
            r6 = -1
            if (r5 > r0) goto L68
            r5 = r2[r4]
            if (r5 == r6) goto L4b
            goto L68
        L4b:
            if (r5 != r6) goto L56
            int r5 = r4 + 1
            r5 = r2[r5]
            r6 = -38
            if (r5 != r6) goto L56
            goto L7b
        L56:
            int r5 = r4 + 2
            r5 = r2[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            int r6 = r4 + 3
            r6 = r2[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r5 = r5 | r6
            int r5 = r5 + r3
            int r4 = r4 + r5
            goto L41
        L68:
            int r1 = r3 + 1
            if (r1 <= r0) goto L6e
            r1 = r6
            goto L79
        L6e:
            r4 = r2[r3]
            if (r4 != r6) goto L9a
            r4 = r2[r1]
            r5 = -40
            if (r4 != r5) goto L9a
            r1 = r3
        L79:
            if (r1 == r6) goto L84
        L7b:
            int r10 = r10.limit()
            byte[] r0 = java.util.Arrays.copyOfRange(r2, r1, r10)
            goto L27
        L84:
            ns4 r3 = r11.b
            java.util.Objects.requireNonNull(r3)
            android.util.Size r5 = r11.d
            android.graphics.Rect r6 = r11.e
            int r7 = r11.f
            android.graphics.Matrix r8 = r11.g
            qc1 r9 = r11.h
            hj0 r1 = new hj0
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
        L9a:
            r4 = r12
            r3 = r1
            r12 = r4
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d26.B(ui0, int):hj0");
    }

    public void D() {
        for (int i = 0; i < 256; i++) {
            short[] sArr = (short[]) this.b;
            short s = sArr[i];
            sArr[i] = (short) (s - ((short) (((short) ((s * 20159) >> 26)) * 3329)));
        }
    }

    public void F() {
        if (i90.b.getAndSet((i90) this.b, x1b.c) == x1b.b) {
            throw null;
        }
    }

    public ECPublicKey G(JwsHeader jwsHeader) {
        u37 u37VarL;
        di6 di6Var;
        y37 y37Var = (y37) this.b;
        u37 u37VarA = y37Var.a();
        if (u37VarA.d()) {
            Uri uri = Uri.parse(((fl8) u37VarA.c()).d);
            c96 c96Var = y37Var.b;
            Map map = Collections.EMPTY_MAP;
            u37VarL = c96Var.l(uri, map, map, y37.i);
            if (!u37VarL.d()) {
                Log.e("LineAuthApiClient", "getJWKSet failed: " + u37VarL);
            }
        } else {
            u37VarL = u37.a(u37VarA.a, u37VarA.c);
        }
        if (!u37VarL.d()) {
            Log.e("OpenIdSignKeyResolver", "failed to get LINE JSON Web Key Set [JWK] document.");
            return null;
        }
        ei6 ei6Var = (ei6) u37VarL.c();
        String keyId = jwsHeader.getKeyId();
        ArrayList arrayList = ei6Var.a;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                di6Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            di6Var = (di6) obj;
        } while (!TextUtils.equals(di6Var.d, keyId));
        if (di6Var == null) {
            Log.e("OpenIdSignKeyResolver", "failed to find Key by Id: " + keyId);
            return null;
        }
        String algorithm = jwsHeader.getAlgorithm();
        if (!SignatureAlgorithm.forName(algorithm).isEllipticCurve()) {
            throw new SecurityException(ch0.f('\'', "Unsupported signature algorithm '", algorithm));
        }
        String str = di6Var.f;
        String str2 = di6Var.e;
        BigInteger bigInteger = new BigInteger(1, Base64.decode(str, 8));
        BigInteger bigInteger2 = new BigInteger(1, Base64.decode(di6Var.g, 8));
        try {
            KeyFactory keyFactory = KeyFactory.getInstance("EC");
            ECPoint eCPoint = new ECPoint(bigInteger, bigInteger2);
            ah4 ah4VarN = apf.n(str2);
            return (ECPublicKey) keyFactory.generatePublic(new ECPublicKeySpec(eCPoint, new bh4(ah4VarN.a, ah4VarN.b, ah4VarN.c)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            Log.e("OpenIdSignKeyResolver", "failed to generate EC Public Key from JWK: " + di6Var, e);
            return null;
        }
    }

    public void H() {
        View viewFindViewById;
        View view = (View) this.b;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new q39(viewFindViewById, 12));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public Object I(String str, String str2, kf3 kf3Var) throws AccountApiRequestError {
        cb6 cb6Var;
        Map mapD;
        jp6 jp6Var;
        Boolean boolF;
        e6 e6Var = (e6) this.b;
        if (kf3Var instanceof cb6) {
            cb6Var = (cb6) kf3Var;
            int i = cb6Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cb6Var.c = i - Integer.MIN_VALUE;
            } else {
                cb6Var = new cb6(this, kf3Var);
            }
        } else {
            cb6Var = new cb6(this, kf3Var);
        }
        cb6 cb6Var2 = cb6Var;
        Object objF = cb6Var2.a;
        int i2 = cb6Var2.c;
        try {
            if (i2 == 0) {
                mwc.g(objF);
                List list = e6.e;
                HttpUrl httpUrlH = e6Var.h("api/integrations/" + str + "/api-key", cn4.a);
                Map mapSingletonMap = Collections.singletonMap("api_key", new ip6(str2));
                mapSingletonMap.getClass();
                e6Var.getClass();
                byte[] bArrA = e6.a(mapSingletonMap);
                cb6Var2.c = 1;
                objF = e6.f(e6Var, "POST", httpUrlH, bArrA, null, cb6Var2, 8);
                Object obj = zh3.a;
                if (objF == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objF);
            }
            byte[] bArr = (byte[]) objF;
            jp6.Companion.getClass();
            jp6 jp6VarC = ep6.c(bArr);
            if (jp6VarC == null || (mapD = jp6VarC.d()) == null || (jp6Var = (jp6) mapD.get("connected")) == null || (boolF = jp6Var.f()) == null) {
                throw new AccountApiRequestError("invalid_response", null);
            }
            return boolF;
        } catch (AccountApiRequestError e) {
            Integer num = e.b;
            if (num == null || num.intValue() != 400) {
                throw e;
            }
            return Boolean.FALSE;
        }
    }

    public void J() {
        n36 n36Var = (n36) this.b;
        synchronized (n36Var.s) {
            try {
                Integer num = (Integer) n36Var.s.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != n36Var.H()) {
                    n36Var.L();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(d26 d26Var) {
        for (int i = 0; i < 256; i++) {
            short[] sArr = (short[]) this.b;
            sArr[i] = (short) (sArr[i] + ((short[]) d26Var.b)[i]);
        }
    }

    @Override // defpackage.fsc
    public int b(View view) {
        return (view.getTop() - ((tn9) view.getLayoutParams()).b.top) - ((ViewGroup.MarginLayoutParams) ((tn9) view.getLayoutParams())).topMargin;
    }

    @Override // defpackage.eb9
    public void c() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.fsc
    public int d() {
        return ((sn9) this.b).G();
    }

    @Override // defpackage.ve0
    public void e() {
        ((JavaAudioDeviceModule) this.b).b();
    }

    @Override // defpackage.eb9
    public void f(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object g(kf3 kf3Var) {
        y1b y1bVar;
        if (kf3Var instanceof y1b) {
            y1bVar = (y1b) kf3Var;
            int i = y1bVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                y1bVar.c = i - Integer.MIN_VALUE;
            } else {
                y1bVar = new y1b(this, kf3Var);
            }
        } else {
            y1bVar = new y1b(this, kf3Var);
        }
        Object obj = y1bVar.a;
        int i2 = y1bVar.c;
        if (i2 == 0) {
            mwc.g(obj);
            throw null;
        }
        if (i2 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        if (((i90) this.b).a(x1b.a, x1b.b)) {
            return iic.a;
        }
        throw null;
    }

    @Override // defpackage.fsc
    public int h() {
        sn9 sn9Var = (sn9) this.b;
        return sn9Var.o - sn9Var.D();
    }

    @Override // defpackage.fsc
    public View i(int i) {
        return ((sn9) this.b).u(i);
    }

    @Override // defpackage.av9
    public Object j(InputStream inputStream) throws IOException {
        try {
            return new JSONObject(((oo6) this.b).j(inputStream));
        } catch (JSONException e) {
            throw new IOException(e);
        }
    }

    @Override // defpackage.fsc
    public int k(View view) {
        return view.getBottom() + ((tn9) view.getLayoutParams()).b.bottom + ((ViewGroup.MarginLayoutParams) ((tn9) view.getLayoutParams())).bottomMargin;
    }

    public void m() {
        for (int i = 0; i < 256; i++) {
            short[] sArr = (short[]) this.b;
            short s = (short) (sArr[i] - 3329);
            sArr[i] = (short) (s + ((s >> 15) & 3329));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object n(String str, String str2, kf3 kf3Var) {
        ab6 ab6Var;
        if (kf3Var instanceof ab6) {
            ab6Var = (ab6) kf3Var;
            int i = ab6Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ab6Var.c = i - Integer.MIN_VALUE;
            } else {
                ab6Var = new ab6(this, kf3Var);
            }
        } else {
            ab6Var = new ab6(this, kf3Var);
        }
        ab6 ab6Var2 = ab6Var;
        Object obj = ab6Var2.a;
        int i2 = ab6Var2.c;
        if (i2 == 0) {
            mwc.g(obj);
            e6 e6Var = (e6) this.b;
            String strJ = ch0.j("api/integrations/", str, "/", str2);
            List list = e6.e;
            HttpUrl httpUrlH = e6Var.h(strJ, cn4.a);
            ab6Var2.c = 1;
            Serializable serializableF = e6.f(e6Var, "DELETE", httpUrlH, null, null, ab6Var2, 12);
            zh3 zh3Var = zh3.a;
            if (serializableF == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object o(String str, kf3 kf3Var) {
        bb6 bb6Var;
        if (kf3Var instanceof bb6) {
            bb6Var = (bb6) kf3Var;
            int i = bb6Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bb6Var.c = i - Integer.MIN_VALUE;
            } else {
                bb6Var = new bb6(this, kf3Var);
            }
        } else {
            bb6Var = new bb6(this, kf3Var);
        }
        bb6 bb6Var2 = bb6Var;
        Object obj = bb6Var2.a;
        int i2 = bb6Var2.c;
        if (i2 == 0) {
            mwc.g(obj);
            e6 e6Var = (e6) this.b;
            String strI = ch0.i("api/connections/", str);
            List list = e6.e;
            HttpUrl httpUrlH = e6Var.h(strI, cn4.a);
            bb6Var2.c = 1;
            Serializable serializableF = e6.f(e6Var, "DELETE", httpUrlH, null, null, bb6Var2, 12);
            zh3 zh3Var = zh3.a;
            if (serializableF == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public /* synthetic */ void onSuccess(Object obj) {
        switch (this.a) {
            case 7:
                ((b93) this.b).invoke(obj);
                break;
            case 15:
                ((b93) this.b).invoke(obj);
                break;
            default:
                ((ej8) this.b).invoke(obj);
                break;
        }
    }

    @Override // defpackage.l08
    public k08 p(b20 b20Var) {
        return new d60((Resources) this.b, jic.b);
    }

    public byte[] q(int i, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        char c;
        byte b;
        char c2;
        char c3;
        char c4;
        byte[] bArr4;
        lm7 lm7Var = (lm7) this.b;
        int i2 = lm7Var.b;
        o26 o26Var = new o26(i2);
        d26[] d26VarArr = (d26[]) o26Var.b;
        o26 o26Var2 = new o26(i2);
        d26[] d26VarArr2 = (d26[]) new o26(i2).b;
        d26[] d26VarArr3 = (d26[]) new o26(i2).b;
        d26 d26Var = new d26(16, (byte) 0);
        d26 d26Var2 = new d26(16, (byte) 0);
        short[] sArr = (short[]) d26Var2.b;
        short[] sArr2 = new short[256];
        int i3 = lm7Var.c;
        int i4 = 32;
        byte[] bArr5 = new byte[32];
        o26Var2.n(bArr, i);
        System.arraycopy(bArr, i + i3, bArr5, 0, 32);
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                break;
            }
            int i6 = bArr2[i5] & 255;
            int i7 = 0;
            for (int i8 = 8; i7 < i8; i8 = 8) {
                sArr2[(i5 * 8) + i7] = (short) (((short) (-((i6 >> i7) & 1))) & 1665);
                i7++;
            }
            i5++;
            i4 = 32;
        }
        o26[] o26VarArr = new o26[i2];
        for (int i9 = 0; i9 < i2; i9++) {
            o26VarArr[i9] = new o26(i2);
        }
        r(o26VarArr, bArr5, true);
        j4a j4aVar = new j4a(256);
        char c5 = 2;
        if (lm7Var.f == 2) {
            int i10 = 0;
            b = 0;
            while (i10 < i2) {
                d26VarArr[i10].s(j4aVar, bArr3, b);
                i10++;
                b = (byte) (b + 1);
                c5 = c5;
            }
            c = c5;
        } else {
            c = 2;
            int i11 = 0;
            byte b2 = 0;
            while (i11 < i2) {
                d26VarArr[i11].t(j4aVar, bArr3, b2);
                i11++;
                b2 = (byte) (b2 + 1);
            }
            b = b2;
        }
        int i12 = 0;
        while (i12 < i2) {
            d26VarArr2[i12].s(j4aVar, bArr3, b);
            i12++;
            b = (byte) (b + 1);
        }
        d26Var.s(j4aVar, bArr3, b);
        o26Var.F();
        for (int i13 = 0; i13 < i2; i13++) {
            o26.E(d26VarArr3[i13], o26VarArr[i13], o26Var, lm7Var);
        }
        o26.E(d26Var2, o26Var2, o26Var, lm7Var);
        for (d26 d26Var3 : d26VarArr3) {
            d26Var3.y();
        }
        d26Var2.y();
        for (int i14 = 0; i14 < d26VarArr3.length; i14++) {
            d26VarArr3[i14].a(d26VarArr2[i14]);
        }
        d26Var2.a(d26Var);
        for (int i15 = 0; i15 < 256; i15++) {
            sArr[i15] = (short) (sArr[i15] + sArr2[i15]);
        }
        for (d26 d26Var4 : d26VarArr3) {
            d26Var4.D();
        }
        d26Var2.D();
        int i16 = lm7Var.e;
        byte[] bArr6 = new byte[lm7Var.j];
        for (d26 d26Var5 : d26VarArr3) {
            d26Var5.m();
        }
        char c6 = 3;
        if (d26VarArr3.length == 4) {
            int i17 = 8;
            short[] sArr3 = new short[8];
            int i18 = 0;
            int i19 = 0;
            while (i18 < d26VarArr3.length) {
                int i20 = 0;
                while (i20 < 32) {
                    int i21 = 0;
                    while (i21 < i17) {
                        sArr3[i21] = (short) (((((((long) ((short[]) d26VarArr3[i18].b)[(i20 * 8) + i21]) << 11) + 1664) * 645084) >> 31) & 2047);
                        i21++;
                        i17 = 8;
                    }
                    short s = sArr3[0];
                    bArr6[i19] = (byte) s;
                    short s2 = sArr3[1];
                    bArr6[i19 + 1] = (byte) ((s >> 8) | (s2 << 3));
                    short s3 = sArr3[c];
                    bArr6[i19 + 2] = (byte) ((s2 >> 5) | (s3 << 6));
                    bArr6[i19 + 3] = (byte) (s3 >> 2);
                    int i22 = s3 >> 10;
                    short s4 = sArr3[3];
                    bArr6[i19 + 4] = (byte) (i22 | (s4 << 1));
                    int i23 = s4 >> 7;
                    short s5 = sArr3[4];
                    bArr6[i19 + 5] = (byte) (i23 | (s5 << 4));
                    int i24 = s5 >> 4;
                    short s6 = sArr3[5];
                    bArr6[i19 + 6] = (byte) (i24 | (s6 << 7));
                    bArr6[i19 + 7] = (byte) (s6 >> 1);
                    int i25 = s6 >> 9;
                    short s7 = sArr3[6];
                    bArr6[i19 + 8] = (byte) (i25 | (s7 << 2));
                    int i26 = s7 >> 6;
                    short s8 = sArr3[7];
                    bArr6[i19 + 9] = (byte) (i26 | (s8 << 5));
                    bArr6[i19 + 10] = (byte) (s8 >> 3);
                    i19 += 11;
                    i20++;
                    i17 = 8;
                }
                i18++;
                i17 = 8;
            }
            c2 = 7;
            c3 = 5;
            c4 = 6;
        } else {
            c2 = 7;
            c3 = 5;
            c4 = 6;
            short[] sArr4 = new short[4];
            int i27 = 0;
            for (d26 d26Var6 : d26VarArr3) {
                int i28 = 0;
                while (i28 < 64) {
                    int i29 = 0;
                    while (i29 < 4) {
                        sArr4[i29] = (short) (((((((long) ((short[]) d26Var6.b)[(i28 * 4) + i29]) << 10) + 1665) * 1290167) >> 32) & 1023);
                        i29++;
                        sArr = sArr;
                        c6 = c6;
                    }
                    char c7 = c6;
                    short[] sArr5 = sArr;
                    short s9 = sArr4[0];
                    bArr6[i27] = (byte) s9;
                    short s10 = sArr4[1];
                    bArr6[i27 + 1] = (byte) ((s9 >> 8) | (s10 << 2));
                    short s11 = sArr4[c];
                    bArr6[i27 + 2] = (byte) ((s10 >> 6) | (s11 << 4));
                    int i30 = s11 >> 4;
                    short s12 = sArr4[c7];
                    bArr6[i27 + 3] = (byte) (i30 | (s12 << 6));
                    bArr6[i27 + 4] = (byte) (s12 >> 2);
                    i27 += 5;
                    i28++;
                    sArr = sArr5;
                    c6 = c7;
                }
            }
        }
        char c8 = c6;
        short[] sArr6 = sArr;
        if (i2 == 4) {
            int i31 = 8;
            byte[] bArr7 = new byte[8];
            bArr4 = new byte[160];
            d26Var2.m();
            int i32 = 0;
            int i33 = 0;
            while (i32 < 32) {
                int i34 = 0;
                while (i34 < i31) {
                    bArr7[i34] = (byte) (((((sArr6[(i32 * 8) + i34] << 5) + 1664) * 40318) >> 27) & 31);
                    i34++;
                    i31 = 8;
                }
                bArr4[i33] = (byte) (bArr7[0] | (bArr7[1] << 5));
                bArr4[i33 + 1] = (byte) ((bArr7[1] >> 3) | (bArr7[c] << 2) | (bArr7[c8] << 7));
                bArr4[i33 + 2] = (byte) ((bArr7[c8] >> 1) | (bArr7[4] << 4));
                bArr4[i33 + 3] = (byte) ((bArr7[4] >> 4) | (bArr7[c3] << 1) | (bArr7[c4] << 6));
                bArr4[i33 + 4] = (byte) ((bArr7[c4] >> 2) | (bArr7[c2] << 3));
                i33 += 5;
                i32++;
                i31 = 8;
            }
        } else {
            byte[] bArr8 = new byte[8];
            bArr4 = new byte[128];
            d26Var2.m();
            int i35 = 0;
            for (int i36 = 0; i36 < 32; i36++) {
                for (int i37 = 0; i37 < 8; i37++) {
                    bArr8[i37] = (byte) (((((sArr6[(i36 * 8) + i37] << 4) + 1665) * 80635) >> 28) & 15);
                }
                bArr4[i35] = (byte) (bArr8[0] | (bArr8[1] << 4));
                bArr4[i35 + 1] = (byte) (bArr8[c] | (bArr8[c8] << 4));
                bArr4[i35 + 2] = (byte) (bArr8[4] | (bArr8[c3] << 4));
                bArr4[i35 + 3] = (byte) (bArr8[c4] | (bArr8[c2] << 4));
                i35 += 4;
            }
        }
        System.arraycopy(bArr4, 0, bArr6, i16, lm7Var.d);
        return bArr6;
    }

    public void r(o26[] o26VarArr, byte[] bArr, boolean z) {
        byte b;
        int i = ((lm7) this.b).b;
        j4a j4aVar = new j4a(128);
        byte[] bArr2 = new byte[506];
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                j4aVar.reset();
                j4aVar.update(bArr, 0, 32);
                if (z) {
                    j4aVar.c((byte) i2);
                    b = (byte) i3;
                } else {
                    j4aVar.c((byte) i3);
                    b = (byte) i2;
                }
                j4aVar.c(b);
                int i4 = 504;
                j4aVar.o(bArr2, 0, 504);
                int iE = E(((d26[]) o26VarArr[i2].b)[i3], 0, 256, bArr2, 504);
                while (iE < 256) {
                    int i5 = i4 % 3;
                    for (int i6 = 0; i6 < i5; i6++) {
                        bArr2[i6] = bArr2[(i4 - i5) + i6];
                    }
                    j4aVar.o(bArr2, i5, 336);
                    i4 = i5 + 168;
                    iE += E(((d26[]) o26VarArr[i2].b)[i3], iE, 256 - iE, bArr2, i4);
                }
            }
        }
    }

    @Override // io.jsonwebtoken.SigningKeyResolver
    public Key resolveSigningKey(JwsHeader jwsHeader, Claims claims) {
        return G(jwsHeader);
    }

    public void s(j4a j4aVar, byte[] bArr, byte b) {
        byte[] bArr2 = new byte[128];
        j4aVar.update(bArr, 32, 32);
        j4aVar.c(b);
        j4aVar.n(bArr2, 0, 128);
        for (int i = 0; i < 32; i++) {
            int iE = eof.e(bArr2, i * 4);
            int i2 = (iE & 1431655765) + ((iE >>> 1) & 1431655765);
            for (int i3 = 0; i3 < 8; i3++) {
                int i4 = i3 * 4;
                ((short[]) this.b)[(i * 8) + i3] = (short) (((short) ((i2 >>> i4) & 3)) - ((short) ((i2 >>> (i4 + 2)) & 3)));
            }
        }
    }

    @Override // defpackage.ve0
    public void stop() {
        ((JavaAudioDeviceModule) this.b).c();
    }

    public void t(j4a j4aVar, byte[] bArr, byte b) {
        byte[] bArr2 = new byte[192];
        j4aVar.update(bArr, 32, 32);
        j4aVar.c(b);
        j4aVar.n(bArr2, 0, 192);
        for (int i = 0; i < 64; i++) {
            int i2 = i * 3;
            int i3 = ((bArr2[i2 + 2] & 255) << 16) | (bArr2[i2] & 255) | ((bArr2[i2 + 1] & 255) << 8);
            int i4 = (i3 & 2396745) + ((i3 >>> 1) & 2396745) + ((i3 >>> 2) & 2396745);
            for (int i5 = 0; i5 < 4; i5++) {
                int i6 = i5 * 6;
                ((short[]) this.b)[(i * 4) + i5] = (short) (((short) ((i4 >>> i6) & 7)) - ((short) ((i4 >>> (i6 + 3)) & 7)));
            }
        }
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 12:
                StringBuilder sb = new StringBuilder("NotNullProperty(");
                if (((Integer) this.b) != null) {
                    str = "value=" + ((Integer) this.b);
                } else {
                    str = "value not initialized yet";
                }
                return px3.l(sb, str, ')');
            default:
                return super.toString();
        }
    }

    public Pattern u(String str) {
        Object obj;
        the theVar = (the) this.b;
        synchronized (theVar) {
            obj = ((lp9) theVar.c).get(str);
        }
        Pattern pattern = (Pattern) obj;
        if (pattern != null) {
            return pattern;
        }
        Pattern patternCompile = Pattern.compile(str);
        the theVar2 = (the) this.b;
        synchronized (theVar2) {
            ((lp9) theVar2.c).put(str, patternCompile);
        }
        return patternCompile;
    }

    public void v() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void w(Exception exc) {
        q8f.q("MediaCodecAudioRenderer", "Audio sink error", exc);
        ze0 ze0Var = ((ys7) this.b).W2;
        Handler handler = ze0Var.a;
        if (handler != null) {
            handler.post(new xe0(ze0Var, exc, 7));
        }
    }

    public void y() {
        short[] sArr;
        short[] sArr2 = (short[]) this.b;
        int i = 2;
        int i2 = 0;
        while (true) {
            sArr = iaf.b;
            if (i > 128) {
                break;
            }
            int i3 = 0;
            while (i3 < 256) {
                int i4 = i2 + 1;
                short s = sArr[i2];
                int i5 = i3;
                while (i5 < i3 + i) {
                    short s2 = sArr2[i5];
                    int i6 = i5 + i;
                    short s3 = sArr2[i6];
                    short s4 = (short) (s2 + s3);
                    sArr2[i5] = (short) (s4 - ((short) (((short) ((s4 * 20159) >> 26)) * 3329)));
                    sArr2[i6] = nf5.g(((short) (s2 - s3)) * s);
                    i5++;
                }
                i3 = i5 + i;
                i2 = i4;
            }
            i <<= 1;
        }
        for (int i7 = 0; i7 < 256; i7++) {
            sArr2[i7] = nf5.g(sArr2[i7] * sArr[127]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    public void z(fo9 fo9Var, in0 in0Var, in0 in0Var2) {
        boolean zJ;
        RecyclerView recyclerView = (RecyclerView) this.b;
        fo9Var.n(false);
        bu3 bu3Var = (bu3) recyclerView.d2;
        if (in0Var != null) {
            bu3Var.getClass();
            int i = in0Var.a;
            int i2 = in0Var2.a;
            if (i == i2 && in0Var.b == in0Var2.b) {
                bu3Var.i(fo9Var);
                zJ = true;
            } else {
                zJ = bu3Var.j(fo9Var, i, in0Var.b, i2, in0Var2.b);
            }
        } else {
            bu3Var.i(fo9Var);
            zJ = true;
        }
        if (zJ) {
            recyclerView.U();
        }
    }

    @Override // io.jsonwebtoken.SigningKeyResolver
    public Key resolveSigningKey(JwsHeader jwsHeader, String str) {
        return G(jwsHeader);
    }

    public /* synthetic */ d26(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public d26(e6 e6Var) {
        this.a = 2;
        e6Var.getClass();
        this.b = e6Var;
    }

    public d26(int i, byte b) {
        this.a = i;
        switch (i) {
            case 10:
                this.b = new HashMap();
                break;
            case 16:
                this.b = new short[256];
                break;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ui9 ui9Var = v34.a;
                this.b = (ExtraCroppingQuirk) v34.a().b(ExtraCroppingQuirk.class);
                break;
            default:
                this.b = new oo6(11);
                break;
        }
    }

    public d26(int i) {
        this.a = 20;
        the theVar = new the(15, false);
        theVar.b = i;
        theVar.c = new lp9(theVar, oe9.e(i, 4, 3, 1), 1);
        this.b = theVar;
    }

    public /* synthetic */ d26(char c, int i) {
        this.a = i;
    }

    public d26(ui9 ui9Var) {
        this.a = 0;
        this.b = new r26(ui9Var);
    }

    public d26(ljf ljfVar) {
        this.a = 26;
        ljfVar.getClass();
        this.b = xud.d(x1b.a);
    }

    public d26(ArrayList arrayList) {
        this.a = 28;
        this.b = Collections.unmodifiableList(arrayList);
    }
}

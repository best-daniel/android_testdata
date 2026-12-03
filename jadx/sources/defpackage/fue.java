package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.internal.utils.ImageUtil$CodecFailedException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fue {
    public static final z23 a = new z23(new c33(15), false, 2722320);
    public static final z23 b = new z23(new c33(16), false, 1241072921);
    public static final z23 c = new z23(new c33(17), false, 670104210);

    public static Bitmap a(h46 h46Var) {
        int format = h46Var.getFormat();
        if (format == 1) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(h46Var.getWidth(), h46Var.getHeight(), Bitmap.Config.ARGB_8888);
            h46Var.g()[0].b().rewind();
            ImageProcessingUtil.e(bitmapCreateBitmap, h46Var.g()[0].b(), h46Var.g()[0].e());
            return bitmapCreateBitmap;
        }
        if (format == 35) {
            return ImageProcessingUtil.c(h46Var);
        }
        if (format != 256 && format != 4101) {
            x21.l("Incorrect image format of the input image proxy: ", h46Var.getFormat(), ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
            return null;
        }
        if (!c(h46Var.getFormat())) {
            s16.j(h46Var.getFormat(), "Incorrect image format of the input image proxy: ");
            return null;
        }
        ByteBuffer byteBufferB = h46Var.g()[0].b();
        int iCapacity = byteBufferB.capacity();
        byte[] bArr = new byte[iCapacity];
        byteBufferB.rewind();
        byteBufferB.get(bArr);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iCapacity, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        g8a.r("Decode jpeg byte array failed");
        return null;
    }

    public static boolean c(int i) {
        return i == 256 || i == 4101;
    }

    public static SecretKey d() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        SecretKey secretKey;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("pickle.ui-seed.wrap", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null && (secretKey = secretKeyEntry.getSecretKey()) != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("pickle.ui-seed.wrap", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        secretKeyGenerateKey.getClass();
        return secretKeyGenerateKey;
    }

    public static byte[] f(h46 h46Var, Rect rect, int i, int i2) {
        if (h46Var.getFormat() != 35) {
            s16.j(h46Var.getFormat(), "Incorrect image format of the input image proxy: ");
            return null;
        }
        g46 g46Var = h46Var.g()[0];
        g46 g46Var2 = h46Var.g()[1];
        int i3 = 2;
        g46 g46Var3 = h46Var.g()[2];
        ByteBuffer byteBufferB = g46Var.b();
        ByteBuffer byteBufferB2 = g46Var2.b();
        ByteBuffer byteBufferB3 = g46Var3.b();
        byteBufferB.rewind();
        byteBufferB2.rewind();
        byteBufferB3.rewind();
        int iRemaining = byteBufferB.remaining();
        byte[] bArr = new byte[((h46Var.getHeight() * h46Var.getWidth()) / 2) + iRemaining];
        int width = 0;
        for (int i4 = 0; i4 < h46Var.getHeight(); i4++) {
            byteBufferB.get(bArr, width, h46Var.getWidth());
            width += h46Var.getWidth();
            byteBufferB.position(Math.min(iRemaining, g46Var.e() + (byteBufferB.position() - h46Var.getWidth())));
        }
        int height = h46Var.getHeight() / 2;
        int width2 = h46Var.getWidth() / 2;
        int iE = g46Var3.e();
        int iE2 = g46Var2.e();
        int iG = g46Var3.g();
        int iG2 = g46Var2.g();
        byte[] bArr2 = new byte[iE];
        byte[] bArr3 = new byte[iE2];
        int i5 = 0;
        while (i5 < height) {
            int i6 = i3;
            byteBufferB3.get(bArr2, 0, Math.min(iE, byteBufferB3.remaining()));
            byteBufferB2.get(bArr3, 0, Math.min(iE2, byteBufferB2.remaining()));
            int i7 = 0;
            int i8 = 0;
            for (int i9 = 0; i9 < width2; i9++) {
                int i10 = width + 1;
                bArr[width] = bArr2[i7];
                width += 2;
                bArr[i10] = bArr3[i8];
                i7 += iG;
                i8 += iG2;
            }
            i5++;
            i3 = i6;
        }
        int i11 = i3;
        YuvImage yuvImage = new YuvImage(bArr, 17, h46Var.getWidth(), h46Var.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ft4[] ft4VarArr = ts4.b;
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        rs4 rs4Var = new rs4();
        String strValueOf = String.valueOf(1);
        ArrayList arrayList = rs4Var.a;
        rs4Var.c("Orientation", strValueOf, arrayList);
        rs4Var.c("XResolution", "72/1", arrayList);
        rs4Var.c("YResolution", "72/1", arrayList);
        rs4Var.c("ResolutionUnit", String.valueOf(i11), arrayList);
        rs4Var.c("YCbCrPositioning", String.valueOf(1), arrayList);
        rs4Var.c("Make", Build.MANUFACTURER, arrayList);
        rs4Var.c("Model", Build.MODEL, arrayList);
        if (h46Var.T() != null) {
            h46Var.T().c(rs4Var);
        }
        rs4Var.d(i2);
        rs4Var.c("ImageWidth", String.valueOf(h46Var.getWidth()), arrayList);
        rs4Var.c("ImageLength", String.valueOf(h46Var.getHeight()), arrayList);
        ArrayList list = Collections.list(new qs4(rs4Var));
        if (!((Map) list.get(1)).isEmpty()) {
            rs4Var.b("ExposureProgram", String.valueOf(0), list);
            rs4Var.b("ExifVersion", "0230", list);
            rs4Var.b("ComponentsConfiguration", ts4.e, list);
            rs4Var.b("MeteringMode", String.valueOf(0), list);
            rs4Var.b("LightSource", String.valueOf(0), list);
            rs4Var.b("FlashpixVersion", "0100", list);
            rs4Var.b("FocalPlaneResolutionUnit", String.valueOf(i11), list);
            rs4Var.b("FileSource", String.valueOf(3), list);
            rs4Var.b("SceneType", String.valueOf(1), list);
            rs4Var.b("CustomRendered", String.valueOf(0), list);
            rs4Var.b("SceneCaptureType", String.valueOf(0), list);
            rs4Var.b("Contrast", String.valueOf(0), list);
            rs4Var.b("Saturation", String.valueOf(0), list);
            rs4Var.b("Sharpness", String.valueOf(0), list);
        }
        if (!((Map) list.get(i11)).isEmpty()) {
            rs4Var.b("GPSVersionID", "2300", list);
            rs4Var.b("GPSSpeedRef", "K", list);
            rs4Var.b("GPSTrackRef", "T", list);
            rs4Var.b("GPSImgDirectionRef", "T", list);
            rs4Var.b("GPSDestBearingRef", "T", list);
            rs4Var.b("GPSDestDistanceRef", "K", list);
        }
        if (yuvImage.compressToJpeg(rect, i, new et4(byteArrayOutputStream, new ts4(list)))) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new ImageUtil$CodecFailedException("YuvImage failed to encode jpeg.");
    }

    public abstract u25 b();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object e(kf3 kf3Var) {
        hq0 hq0Var;
        oo9 oo9Var;
        if (kf3Var instanceof hq0) {
            hq0Var = (hq0) kf3Var;
            int i = hq0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                hq0Var.d = i - Integer.MIN_VALUE;
            } else {
                hq0Var = new hq0(this, kf3Var);
            }
        } else {
            hq0Var = new hq0(this, kf3Var);
        }
        Object obj = hq0Var.b;
        int i2 = hq0Var.d;
        if (i2 == 0) {
            mwc.g(obj);
            u25 u25VarB = b();
            ArrayList arrayList = new ArrayList();
            oo9 oo9Var2 = new oo9();
            oo9Var2.a = arrayList;
            gq0 gq0Var = new gq0(oo9Var2, 0);
            hq0Var.a = oo9Var2;
            hq0Var.d = 1;
            Object objCollect = u25VarB.collect(gq0Var, hq0Var);
            zh3 zh3Var = zh3.a;
            if (objCollect == zh3Var) {
                return zh3Var;
            }
            oo9Var = oo9Var2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oo9Var = hq0Var.a;
            mwc.g(obj);
        }
        return oo9Var.a;
    }
}

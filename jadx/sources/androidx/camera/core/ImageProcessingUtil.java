package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import defpackage.c46;
import defpackage.e46;
import defpackage.frf;
import defpackage.g8a;
import defpackage.h46;
import defpackage.m46;
import defpackage.oq3;
import defpackage.q34;
import defpackage.s9f;
import defpackage.t26;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ImageProcessingUtil {
    public static int a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static void a(h46 h46Var) {
        if (!g(h46Var)) {
            s9f.i("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return;
        }
        int width = h46Var.getWidth();
        int height = h46Var.getHeight();
        int iE = h46Var.g()[0].e();
        int iE2 = h46Var.g()[1].e();
        int iE3 = h46Var.g()[2].e();
        int iG = h46Var.g()[0].g();
        int iG2 = h46Var.g()[1].g();
        if (nativeShiftPixel(h46Var.g()[0].b(), iE, h46Var.g()[1].b(), iE2, h46Var.g()[2].b(), iE3, iG, iG2, width, height, iG, iG2, iG2) != 0) {
            s9f.i("ImageProcessingUtil", "One pixel shift for YUV failure");
        }
    }

    public static h46 b(q34 q34Var, byte[] bArr) {
        frf.b(q34Var.f() == 256);
        bArr.getClass();
        Surface surface = q34Var.getSurface();
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            s9f.i("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        h46 h46VarB = q34Var.b();
        if (h46VarB == null) {
            s9f.i("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return h46VarB;
    }

    public static Bitmap c(h46 h46Var) {
        if (h46Var.getFormat() != 35) {
            oq3.n("Input image format must be YUV_420_888");
            return null;
        }
        int width = h46Var.getWidth();
        int height = h46Var.getHeight();
        int iE = h46Var.g()[0].e();
        int iE2 = h46Var.g()[1].e();
        int iE3 = h46Var.g()[2].e();
        int iG = h46Var.g()[0].g();
        int iG2 = h46Var.g()[1].g();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(h46Var.getWidth(), h46Var.getHeight(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(h46Var.g()[0].b(), iE, h46Var.g()[1].b(), iE2, h46Var.g()[2].b(), iE3, iG, iG2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, height) == 0) {
            return bitmapCreateBitmap;
        }
        g8a.r("YUV to RGB conversion failed");
        return null;
    }

    public static t26 d(h46 h46Var, m46 m46Var, ByteBuffer byteBuffer, int i, boolean z) {
        if (!g(h46Var)) {
            s9f.i("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!f(i)) {
            s9f.i("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        Surface surface = m46Var.getSurface();
        int width = h46Var.getWidth();
        int height = h46Var.getHeight();
        int iE = h46Var.g()[0].e();
        int iE2 = h46Var.g()[1].e();
        int iE3 = h46Var.g()[2].e();
        int iG = h46Var.g()[0].g();
        int iG2 = h46Var.g()[1].g();
        if (nativeConvertAndroid420ToABGR(h46Var.g()[0].b(), iE, h46Var.g()[1].b(), iE2, h46Var.g()[2].b(), iE3, iG, iG2, surface, byteBuffer, width, height, z ? iG : 0, z ? iG2 : 0, z ? iG2 : 0, i) != 0) {
            s9f.i("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            s9f.g("ImageProcessingUtil", "Image processing performance profiling, duration: [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "], image count: " + a);
            a = a + 1;
        }
        h46 h46VarB = m46Var.b();
        if (h46VarB == null) {
            s9f.i("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        t26 t26Var = new t26(h46VarB);
        t26Var.a(new c46(h46VarB, h46Var, 0));
        return t26Var;
    }

    public static void e(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean f(int i) {
        return i == 0 || i == 90 || i == 180 || i == 270;
    }

    public static boolean g(h46 h46Var) {
        return h46Var.getFormat() == 35 && h46Var.g().length == 3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    public static t26 h(h46 h46Var, m46 m46Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        t26 t26Var;
        if (!g(h46Var)) {
            s9f.i("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!f(i)) {
            s9f.i("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i > 0) {
            int width = h46Var.getWidth();
            int height = h46Var.getHeight();
            int iE = h46Var.g()[0].e();
            int iE2 = h46Var.g()[1].e();
            int iE3 = h46Var.g()[2].e();
            int iG = h46Var.g()[1].g();
            Image imageDequeueInputImage = imageWriter.dequeueInputImage();
            if (imageDequeueInputImage == null) {
                t26Var = null;
            } else {
                t26Var = null;
                if (nativeRotateYUV(h46Var.g()[0].b(), iE, h46Var.g()[1].b(), iE2, h46Var.g()[2].b(), iE3, iG, imageDequeueInputImage.getPlanes()[0].getBuffer(), imageDequeueInputImage.getPlanes()[0].getRowStride(), imageDequeueInputImage.getPlanes()[0].getPixelStride(), imageDequeueInputImage.getPlanes()[1].getBuffer(), imageDequeueInputImage.getPlanes()[1].getRowStride(), imageDequeueInputImage.getPlanes()[1].getPixelStride(), imageDequeueInputImage.getPlanes()[2].getBuffer(), imageDequeueInputImage.getPlanes()[2].getRowStride(), imageDequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i) == 0) {
                    imageWriter.queueInputImage(imageDequeueInputImage);
                    h46 h46VarB = m46Var.b();
                    if (h46VarB == null) {
                        s9f.i("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
                        return null;
                    }
                    t26 t26Var2 = new t26(h46VarB);
                    t26Var2.a(new c46(h46VarB, h46Var, 1));
                    return t26Var2;
                }
            }
        } else {
            t26Var = null;
        }
        s9f.i("ImageProcessingUtil", "rotate YUV failure");
        return t26Var;
    }

    public static t26 i(h46 h46Var, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, ByteBuffer byteBuffer5, int i) {
        if (!g(h46Var)) {
            s9f.i("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!f(i)) {
            s9f.i("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i == 0 && h46Var.g().length == 3 && h46Var.g()[1].g() == 2 && nativeGetYUVImageVUOff(h46Var.g()[2].b(), h46Var.g()[1].b()) == -1) {
            return null;
        }
        int i2 = i % 180;
        int width = i2 == 0 ? h46Var.getWidth() : h46Var.getHeight();
        int height = i2 == 0 ? h46Var.getHeight() : h46Var.getWidth();
        ByteBuffer byteBufferNativeNewDirectByteBuffer = nativeNewDirectByteBuffer(byteBuffer5, 1, byteBuffer5.capacity());
        if (nativeRotateYUV(h46Var.g()[0].b(), h46Var.g()[0].e(), h46Var.g()[1].b(), h46Var.g()[1].e(), h46Var.g()[2].b(), h46Var.g()[2].e(), h46Var.g()[2].g(), byteBuffer4, width, 1, byteBufferNativeNewDirectByteBuffer, width, 2, byteBuffer5, width, 2, byteBuffer, byteBuffer2, byteBuffer3, h46Var.getWidth(), h46Var.getHeight(), i) == 0) {
            return new t26(new e46(h46Var, byteBuffer4, byteBufferNativeNewDirectByteBuffer, byteBuffer5, width, height));
        }
        s9f.i("ImageProcessingUtil", "rotate YUV failure");
        return null;
    }

    public static void j(byte[] bArr, Surface surface) {
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            s9f.i("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        }
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Surface surface, ByteBuffer byteBuffer4, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Bitmap bitmap, int i6, int i7, int i8);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, boolean z);

    public static native int nativeGetYUVImageVUOff(ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    public static native ByteBuffer nativeNewDirectByteBuffer(ByteBuffer byteBuffer, int i, int i2);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, ByteBuffer byteBuffer4, int i5, int i6, ByteBuffer byteBuffer5, int i7, int i8, ByteBuffer byteBuffer6, int i9, int i10, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i11, int i12, int i13);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}

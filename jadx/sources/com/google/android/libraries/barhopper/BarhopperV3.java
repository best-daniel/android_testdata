package com.google.android.libraries.barhopper;

import android.graphics.Bitmap;
import android.util.Log;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.a;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer;
import defpackage.gp0;
import defpackage.hp0;
import defpackage.lb8;
import defpackage.ms4;
import defpackage.oe9;
import defpackage.one;
import defpackage.oq3;
import defpackage.wte;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class BarhopperV3 implements Closeable {
    public long a;

    private native void closeNative(long j);

    private native long createNativeWithClientOptions(byte[] bArr);

    public static gp0 i(byte[] bArr) {
        bArr.getClass();
        try {
            one oneVar = one.b;
            wte wteVar = wte.c;
            return gp0.m(bArr, one.b);
        } catch (zzer e) {
            ms4.k("Received unexpected BarhopperResponse buffer: {0}", e);
            return null;
        }
    }

    private native byte[] recognizeBitmapNative(long j, Bitmap bitmap, RecognitionOptions recognitionOptions);

    private native byte[] recognizeBufferNative(long j, int i, int i2, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native byte[] recognizeNative(long j, int i, int i2, byte[] bArr, RecognitionOptions recognitionOptions);

    public final void a(hp0 hp0Var) {
        if (this.a != 0) {
            Log.w("BarhopperV3", "Native pointer already exists.");
            return;
        }
        try {
            int iB = hp0Var.b();
            byte[] bArr = new byte[iB];
            a aVar = new a(bArr, iB);
            hp0Var.k(aVar);
            if (iB - aVar.d != 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            long jCreateNativeWithClientOptions = createNativeWithClientOptions(bArr);
            this.a = jCreateNativeWithClientOptions;
            if (jCreateNativeWithClientOptions != 0) {
                return;
            }
            oq3.n("Failed to create native pointer with client options.");
        } catch (IOException e) {
            lb8.p(oe9.m("Serializing ", hp0.class.getName(), " to a byte array threw an IOException (should never happen)."), e);
        }
    }

    public final gp0 c(int i, int i2, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions) {
        long j = this.a;
        if (j != 0) {
            return i(recognizeBufferNative(j, i, i2, byteBuffer, recognitionOptions));
        }
        oq3.j("Native pointer does not exist.");
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j = this.a;
        if (j != 0) {
            closeNative(j);
            this.a = 0L;
        }
    }

    public final gp0 f(int i, int i2, byte[] bArr, RecognitionOptions recognitionOptions) {
        long j = this.a;
        if (j != 0) {
            return i(recognizeNative(j, i, i2, bArr, recognitionOptions));
        }
        oq3.j("Native pointer does not exist.");
        return null;
    }

    public final gp0 h(Bitmap bitmap, RecognitionOptions recognitionOptions) {
        if (this.a == 0) {
            oq3.j("Native pointer does not exist.");
            return null;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            Log.d("BarhopperV3", "Input bitmap config is not ARGB_8888. Converting it to ARGB_8888 from ".concat(String.valueOf(bitmap.getConfig())));
            bitmap = bitmap.copy(config2, bitmap.isMutable());
        }
        return i(recognizeBitmapNative(this.a, bitmap, recognitionOptions));
    }
}

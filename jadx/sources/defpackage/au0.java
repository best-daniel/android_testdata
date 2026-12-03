package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class au0 implements lu9 {
    public static final pm8 b = pm8.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");
    public static final pm8 c = new pm8("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, pm8.e);
    public final wx6 a;

    public au0(wx6 wx6Var) {
        this.a = wx6Var;
    }

    @Override // defpackage.lu9
    public final int p(tm8 tm8Var) {
        return 2;
    }

    @Override // defpackage.nn4
    public final boolean t(Object obj, File file, tm8 tm8Var) throws Throwable {
        boolean z;
        Bitmap bitmap = (Bitmap) ((fu9) obj).get();
        pm8 pm8Var = c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) tm8Var.c(pm8Var);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i = di7.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) tm8Var.c(b)).intValue();
        OutputStream o21Var = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    wx6 wx6Var = this.a;
                    if (wx6Var != null) {
                        try {
                            o21Var = new o21(fileOutputStream, wx6Var);
                        } catch (IOException e) {
                            e = e;
                            o21Var = fileOutputStream;
                            if (Log.isLoggable("BitmapEncoder", 3)) {
                                Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                            }
                            if (o21Var != null) {
                                try {
                                    o21Var.close();
                                } catch (IOException unused) {
                                }
                            }
                            z = false;
                        } catch (Throwable th) {
                            th = th;
                            o21Var = fileOutputStream;
                            if (o21Var != null) {
                                try {
                                    o21Var.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        o21Var = fileOutputStream;
                    }
                    bitmap.compress(compressFormat, iIntValue, o21Var);
                    o21Var.close();
                    try {
                        o21Var.close();
                    } catch (IOException unused3) {
                    }
                    z = true;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e2) {
                e = e2;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + imc.j(bitmap) + " in " + di7.a(jElapsedRealtimeNanos) + ", options format: " + tm8Var.c(pm8Var) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z;
        } catch (Throwable th3) {
            throw th3;
        }
    }
}

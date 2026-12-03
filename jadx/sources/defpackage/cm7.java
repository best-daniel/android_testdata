package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cm7 implements ou0 {
    public static final Bitmap.Config Y = Bitmap.Config.ARGB_8888;
    public int X;
    public final k8b a;
    public final Set b;
    public final long c;
    public long d;
    public int e;
    public int f;
    public int g;

    public cm7(long j) {
        k8b k8bVar = new k8b();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.c = j;
        this.a = k8bVar;
        this.b = setUnmodifiableSet;
    }

    public final void a() {
        Log.v("LruBitmapPool", "Hits=" + this.e + ", misses=" + this.f + ", puts=" + this.g + ", evictions=" + this.X + ", currentSize=" + this.d + ", maxSize=" + this.c + "\nStrategy=" + this.a);
    }

    public final synchronized Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapB;
        try {
            if (config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapB = this.a.b(i, i2, config != null ? config : Y);
            if (bitmapB == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=".concat(k8b.c(imc.k(config) * i * i2, config)));
                }
                this.f++;
            } else {
                this.e++;
                this.d -= (long) imc.j(bitmapB);
                bitmapB.setHasAlpha(true);
                bitmapB.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=".concat(k8b.c(imc.k(config) * i * i2, config)));
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapB;
    }

    public final synchronized void c(long j) {
        while (this.d > j) {
            try {
                k8b k8bVar = this.a;
                Bitmap bitmap = (Bitmap) k8bVar.b.I();
                if (bitmap != null) {
                    k8bVar.a(Integer.valueOf(imc.j(bitmap)), bitmap);
                }
                if (bitmap == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        a();
                    }
                    this.d = 0L;
                    return;
                }
                this.d -= (long) imc.j(bitmap);
                this.X++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Evicting bitmap=" + k8b.c(imc.j(bitmap), bitmap.getConfig()));
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    a();
                }
                bitmap.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ou0
    public final Bitmap f(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapB = b(i, i2, config);
        if (bitmapB != null) {
            return bitmapB;
        }
        if (config == null) {
            config = Y;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // defpackage.ou0
    public final synchronized void h(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && imc.j(bitmap) <= this.c && this.b.contains(bitmap.getConfig())) {
                int iJ = imc.j(bitmap);
                this.a.e(bitmap);
                this.g++;
                this.d += (long) iJ;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=".concat(k8b.c(imc.j(bitmap), bitmap.getConfig())));
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    a();
                }
                c(this.c);
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + k8b.c(imc.j(bitmap), bitmap.getConfig()) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.ou0
    public final Bitmap n(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapB = b(i, i2, config);
        if (bitmapB != null) {
            bitmapB.eraseColor(0);
            return bitmapB;
        }
        if (config == null) {
            config = Y;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // defpackage.ou0
    public final void o(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            ih1.p(i, "trimMemory, level=", "LruBitmapPool");
        }
        if (i >= 40 || i >= 20) {
            r();
        } else if (i >= 20 || i == 15) {
            c(this.c / 2);
        }
    }

    @Override // defpackage.ou0
    public final void r() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        c(0L);
    }
}

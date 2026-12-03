package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import defpackage.z36;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface ImageOutput {
    public static final z36 a = new z36();

    void a();

    void onImageAvailable(long j, Bitmap bitmap);
}

package androidx.camera.core;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class ImageCaptureException extends Exception {
    public final int a;

    public ImageCaptureException(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}

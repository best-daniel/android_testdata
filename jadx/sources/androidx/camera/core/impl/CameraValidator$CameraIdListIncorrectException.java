package androidx.camera.core.impl;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class CameraValidator$CameraIdListIncorrectException extends Exception {
    public final int a;

    public CameraValidator$CameraIdListIncorrectException(int i, RuntimeException runtimeException) {
        super("Expected camera missing from device.", runtimeException);
        this.a = i;
    }
}

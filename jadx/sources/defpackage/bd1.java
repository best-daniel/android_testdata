package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface bd1 extends wl9 {
    public static final ai0 j = new ai0("camerax.core.camera.useCaseConfigFactory", hlc.class, null);
    public static final ai0 k = new ai0("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class, null);
    public static final ai0 l = new ai0("camerax.core.camera.SessionProcessor", z0b.class, null);
    public static final ai0 m = new ai0("camerax.core.camera.isPostviewSupported", Boolean.class, null);
    public static final ai0 n = new ai0("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class, null);

    default void w() {
        if (a(l, null) == null) {
            return;
        }
        lb8.a();
    }
}

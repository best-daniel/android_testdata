package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gm3 extends hkf {
    @Override // defpackage.hkf
    public final void h(s3b s3bVar, float f, float f2) {
        s3bVar.d(f2 * f, 180.0f, 90.0f);
        double d = f2;
        double d2 = f;
        s3bVar.c((float) (Math.sin(Math.toRadians(90.0d)) * d * d2), (float) (Math.sin(Math.toRadians(0.0d)) * d * d2));
    }
}

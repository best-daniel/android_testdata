package androidx.graphics.path;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ConicConverter {
    public int a;
    public int b;
    public float[] c;

    private final native int internalConicToQuadratics(float[] fArr, int i, float[] fArr2, float f, float f2);

    public final void a(float[] fArr, float f) {
        int iInternalConicToQuadratics = internalConicToQuadratics(fArr, 0, this.c, f, 2.0E-4f);
        this.a = iInternalConicToQuadratics;
        int i = (iInternalConicToQuadratics * 4) + 2;
        if (i > this.c.length) {
            float[] fArr2 = new float[i];
            this.c = fArr2;
            this.a = internalConicToQuadratics(fArr, 0, fArr2, f, 2.0E-4f);
        }
        this.b = 0;
    }

    public final void b(float[] fArr) {
        int i = this.b;
        if (i < this.a) {
            int i2 = i * 4;
            float[] fArr2 = this.c;
            fArr[0] = fArr2[i2];
            fArr[1] = fArr2[i2 + 1];
            fArr[2] = fArr2[i2 + 2];
            fArr[3] = fArr2[i2 + 3];
            fArr[4] = fArr2[i2 + 4];
            fArr[5] = fArr2[i2 + 5];
            this.b = i + 1;
        }
    }
}

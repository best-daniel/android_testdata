package defpackage;

import android.opengl.GLES20;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ef5 {
    public int a;
    public int b;
    public int c = 0;
    public int d = 0;

    public final void a() {
        GLES20.glDeleteTextures(1, new int[]{this.b}, 0);
        this.b = 0;
        GLES20.glDeleteFramebuffers(1, new int[]{this.a}, 0);
        this.a = 0;
        this.c = 0;
        this.d = 0;
    }
}

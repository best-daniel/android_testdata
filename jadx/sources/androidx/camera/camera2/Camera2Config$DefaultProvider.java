package androidx.camera.camera2;

import defpackage.ci1;
import defpackage.di1;
import defpackage.fe1;
import defpackage.h68;
import defpackage.ib1;
import defpackage.jb1;
import defpackage.wm8;
import defpackage.yn7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class Camera2Config$DefaultProvider implements ci1 {
    @Override // defpackage.ci1
    public di1 getCameraXConfig() {
        fe1 fe1Var = new fe1();
        h68 h68Var = (h68) new yn7(13).b;
        h68Var.n(di1.b, fe1Var);
        h68Var.n(di1.c, new ib1());
        h68Var.n(di1.d, new jb1());
        h68Var.n(di1.z1, Boolean.TRUE);
        return new di1(wm8.c(h68Var));
    }
}

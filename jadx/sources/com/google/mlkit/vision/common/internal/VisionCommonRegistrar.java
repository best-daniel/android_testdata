package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.cgf;
import defpackage.gj4;
import defpackage.hpf;
import defpackage.i48;
import defpackage.j48;
import defpackage.oe9;
import defpackage.s13;
import defpackage.s16;
import defpackage.t13;
import defpackage.u24;
import defpackage.xif;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        s13 s13VarB = t13.b(j48.class);
        s13VarB.a(new u24(2, 0, i48.class));
        s13VarB.f = gj4.H1;
        Object[] objArr = {s13VarB.b()};
        for (int i = 0; i < 1; i++) {
            cgf cgfVar = xif.b;
            if (objArr[i] == null) {
                s16.u(oe9.j(i, "at index "));
                return null;
            }
        }
        cgf cgfVar2 = xif.b;
        return new hpf(1, objArr);
    }
}

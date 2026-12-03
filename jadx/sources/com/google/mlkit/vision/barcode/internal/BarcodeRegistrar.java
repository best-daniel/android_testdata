package com.google.mlkit.vision.barcode.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.gz7;
import defpackage.jr6;
import defpackage.ls4;
import defpackage.oe9;
import defpackage.oie;
import defpackage.s13;
import defpackage.s16;
import defpackage.t13;
import defpackage.tm6;
import defpackage.u24;
import defpackage.ume;
import defpackage.vue;
import defpackage.w1f;
import defpackage.wge;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        s13 s13VarB = t13.b(w1f.class);
        s13VarB.a(u24.a(gz7.class));
        s13VarB.f = new tm6(19);
        t13 t13VarB = s13VarB.b();
        s13 s13VarB2 = t13.b(vue.class);
        s13VarB2.a(u24.a(w1f.class));
        s13VarB2.a(u24.a(ls4.class));
        s13VarB2.a(u24.a(gz7.class));
        s13VarB2.f = new jr6();
        t13 t13VarB2 = s13VarB2.b();
        wge wgeVar = oie.b;
        Object[] objArr = {t13VarB, t13VarB2};
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                s16.u(oe9.j(i, "at index "));
                return null;
            }
        }
        return new ume(2, objArr);
    }
}

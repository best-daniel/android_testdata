package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.ei9;
import defpackage.g7f;
import defpackage.kt3;
import defpackage.mm5;
import defpackage.ms4;
import defpackage.mt3;
import defpackage.mu6;
import defpackage.n05;
import defpackage.nm5;
import defpackage.no0;
import defpackage.om5;
import defpackage.rr3;
import defpackage.s13;
import defpackage.t13;
import defpackage.u24;
import defpackage.uw3;
import defpackage.yi0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        s13 s13VarB = t13.b(uw3.class);
        s13VarB.a(new u24(2, 0, yi0.class));
        s13VarB.f = new rr3(16);
        arrayList.add(s13VarB.b());
        ei9 ei9Var = new ei9(no0.class, Executor.class);
        s13 s13Var = new s13(mt3.class, nm5.class, om5.class);
        s13Var.a(u24.a(Context.class));
        s13Var.a(u24.a(n05.class));
        s13Var.a(new u24(2, 0, mm5.class));
        s13Var.a(new u24(1, 1, uw3.class));
        s13Var.a(new u24(ei9Var, 1, 0));
        s13Var.f = new kt3(ei9Var, 0);
        arrayList.add(s13Var.b());
        arrayList.add(g7f.d("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(g7f.d("fire-core", "23.0.0"));
        arrayList.add(g7f.d("device-name", a(Build.PRODUCT)));
        arrayList.add(g7f.d("device-model", a(Build.DEVICE)));
        arrayList.add(g7f.d("device-brand", a(Build.BRAND)));
        arrayList.add(g7f.i("android-target-sdk", new ms4(9)));
        arrayList.add(g7f.i("android-min-sdk", new ms4(10)));
        arrayList.add(g7f.i("android-platform", new ms4(11)));
        arrayList.add(g7f.i("android-installer", new ms4(12)));
        try {
            mu6.b.getClass();
            str = "2.4.0";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(g7f.d("kotlin", str));
        }
        return arrayList;
    }
}

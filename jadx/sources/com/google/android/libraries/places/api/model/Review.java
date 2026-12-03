package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcelable;
import defpackage.dcd;
import defpackage.ecd;
import defpackage.fcd;
import defpackage.gcd;
import defpackage.i66;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class Review implements Parcelable {
    public static t a(Double d, AuthorAttribution authorAttribution) {
        zzq zzqVar = (zzq) authorAttribution;
        String strConcat = zzqVar.b;
        if (strConcat == null) {
            strConcat = "";
        }
        if (strConcat.startsWith("//")) {
            strConcat = "https:".concat(strConcat);
        }
        ecd ecdVar = new ecd();
        i66 i66Var = gcd.a;
        ecdVar.a(gcd.a(strConcat, fcd.b));
        ecdVar.b(zzqVar.a);
        dcd dcdVarC = ecdVar.c();
        t tVar = new t();
        tVar.i = d;
        tVar.j = authorAttribution;
        tVar.f = dcdVarC.a;
        return tVar;
    }

    public abstract String b();

    public abstract AuthorAttribution c();

    public abstract Uri d();

    public abstract Uri e();

    public abstract String f();

    public abstract String g();

    public abstract String j();

    public abstract Double k();

    public abstract String l();

    public abstract String m();

    public abstract String n();

    public abstract LocalDate o();
}

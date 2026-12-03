package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import defpackage.b66;
import defpackage.up9;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AuthorAttributions implements Parcelable {
    public static AuthorAttributions b(up9 up9Var) {
        return new zzdt(b66.q(up9Var));
    }

    public abstract List a();
}

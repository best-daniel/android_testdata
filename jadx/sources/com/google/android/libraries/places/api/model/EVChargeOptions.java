package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import defpackage.b66;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class EVChargeOptions implements Parcelable {
    public static EVChargeOptions c(Integer num, b66 b66Var) {
        if (b66Var != null) {
            return new zzen(num, b66Var);
        }
        s16.u("Null connectorAggregations");
        return null;
    }

    public abstract List a();

    public abstract Integer b();
}

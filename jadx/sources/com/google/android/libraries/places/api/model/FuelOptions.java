package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import defpackage.b66;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class FuelOptions implements Parcelable {
    public static FuelOptions b(b66 b66Var) {
        if (b66Var == null) {
            s16.u("Null fuelPrices");
            return null;
        }
        b66 b66VarQ = b66.q(b66Var);
        if (b66VarQ != null) {
            return new zzev(b66VarQ);
        }
        s16.u("Null fuelPrices");
        return null;
    }

    public abstract List a();
}

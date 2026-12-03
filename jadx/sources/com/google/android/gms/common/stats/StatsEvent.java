package com.google.android.gms.common.stats;

import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.ch0;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {
    public abstract long a();

    public abstract int c();

    public abstract String f();

    public final String toString() {
        long jA = a();
        int iC = c();
        String strF = f();
        int length = String.valueOf(jA).length();
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(iC).length() + 3 + strF.length());
        sb.append(jA);
        sb.append("\t");
        sb.append(iC);
        return ch0.l(sb, "\t-1", strF);
    }
}

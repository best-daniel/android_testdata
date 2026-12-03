package com.google.android.recaptcha.internal;

import defpackage.sob;
import defpackage.zob;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzff {
    public /* synthetic */ zzff(DefaultConstructorMarker defaultConstructorMarker) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int zzc(String str) {
        String strQ = zob.q("18.7.0", ".", "");
        int I = sob.I(strQ, "-", 0, false, 6);
        if (I != -1) {
            strQ = strQ.substring(0, I);
        }
        return Integer.parseInt(strQ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzd(String str) {
        return "cesdb".concat(sob.b0("18.7.0", "-", ""));
    }

    private zzff() {
        throw null;
    }
}

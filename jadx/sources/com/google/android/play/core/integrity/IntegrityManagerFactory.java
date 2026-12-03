package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class IntegrityManagerFactory {
    private IntegrityManagerFactory() {
    }

    public static IntegrityManager create(Context context) {
        return (IntegrityManager) ah.a(context).e.a();
    }

    public static StandardIntegrityManager createStandard(Context context) {
        return (StandardIntegrityManager) bb.a(context, false).f.a();
    }
}

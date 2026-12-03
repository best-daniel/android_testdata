package com.google.android.recaptcha.internal;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzjh implements zzjl {
    private final Context zza;

    public zzjh(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.recaptcha.internal.zzjl
    public final /* synthetic */ Object cs(Object[] objArr) {
        return zzji.zza(this, objArr);
    }

    @Override // com.google.android.recaptcha.internal.zzjl
    public final Object zza(Object... objArr) {
        return this.zza.getSharedPreferences("_GRECAPTCHA", 0);
    }
}

package com.google.android.recaptcha.internal;

import android.content.Context;
import defpackage.jq7;
import defpackage.lr8;
import defpackage.omc;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzjm implements zzjl {
    private final Context zza;
    private final Map zzb = jq7.g(new lr8(2, "activity"), new lr8(3, "phone"), new lr8(4, "input_method"), new lr8(5, "audio"));

    public zzjm(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.recaptcha.internal.zzjl
    public final /* synthetic */ Object cs(Object[] objArr) {
        return zzji.zza(this, objArr);
    }

    @Override // com.google.android.recaptcha.internal.zzjl
    public final Object zza(Object... objArr) throws zzcv {
        Object obj = objArr[0];
        if (true != (obj instanceof Integer)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            omc.f(4, 5, null);
            return null;
        }
        Object obj2 = this.zzb.get(Integer.valueOf(num.intValue()));
        if (obj2 != null) {
            return this.zza.getSystemService((String) obj2);
        }
        throw new zzcv(4, 4, null);
    }
}

package com.google.android.recaptcha.internal;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzla implements zzle {
    @Override // com.google.android.recaptcha.internal.zzle
    public final zzld zza(CharSequence charSequence, Charset charset) {
        zzlf zzlfVarZzb = zzb();
        byte[] bytes = charSequence.toString().getBytes(charset);
        bytes.getClass();
        ((zzkz) zzlfVarZzb).zza(bytes, 0, bytes.length);
        return zzlfVarZzb.zzb();
    }
}

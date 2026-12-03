package com.google.android.recaptcha.internal;

import defpackage.oe9;
import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzmi extends zzml {
    private final int zzc;

    public zzmi(byte[] bArr, int i, int i2) {
        super(bArr);
        zzmn.zzj(0, i2, bArr.length);
        this.zzc = i2;
    }

    @Override // com.google.android.recaptcha.internal.zzml, com.google.android.recaptcha.internal.zzmn
    public final byte zza(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) >= 0) {
            return ((zzml) this).zza[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(oe9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(qq6.h("Index > length: ", i, i2, ", "));
    }

    @Override // com.google.android.recaptcha.internal.zzml, com.google.android.recaptcha.internal.zzmn
    public final byte zzb(int i) {
        return ((zzml) this).zza[i];
    }

    @Override // com.google.android.recaptcha.internal.zzml
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.zzml, com.google.android.recaptcha.internal.zzmn
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzml, com.google.android.recaptcha.internal.zzmn
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(((zzml) this).zza, 0, bArr, 0, i3);
    }
}

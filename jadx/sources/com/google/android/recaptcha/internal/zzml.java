package com.google.android.recaptcha.internal;

import defpackage.omc;
import defpackage.oq3;
import defpackage.qq6;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
class zzml extends zzmk {
    protected final byte[] zza;

    public zzml(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.recaptcha.internal.zzmn
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzmn) || zzd() != ((zzmn) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzml)) {
            return obj.equals(this);
        }
        zzml zzmlVar = (zzml) obj;
        int iZzk = zzk();
        int iZzk2 = zzmlVar.zzk();
        if (iZzk != 0 && iZzk2 != 0 && iZzk != iZzk2) {
            return false;
        }
        int iZzd = zzd();
        if (iZzd > zzmlVar.zzd()) {
            omc.e(iZzd, zzd());
            return false;
        }
        if (iZzd > zzmlVar.zzd()) {
            oq3.n(qq6.h("Ran off end of other: 0, ", iZzd, zzmlVar.zzd(), ", "));
            return false;
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzmlVar.zza;
        zzmlVar.zzc();
        int i = 0;
        int i2 = 0;
        while (i < iZzd) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzmn
    public byte zza(int i) {
        return this.zza[i];
    }

    @Override // com.google.android.recaptcha.internal.zzmn
    public byte zzb(int i) {
        return this.zza[i];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.zzmn
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.recaptcha.internal.zzmn
    public void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zza, 0, bArr, 0, i3);
    }

    @Override // com.google.android.recaptcha.internal.zzmn
    public final int zzf(int i, int i2, int i3) {
        return zzov.zzb(i, this.zza, 0, i3);
    }

    @Override // com.google.android.recaptcha.internal.zzmn
    public final zzmn zzg(int i, int i2) {
        int iZzj = zzmn.zzj(0, i2, zzd());
        return iZzj == 0 ? zzmn.zzb : new zzmi(this.zza, 0, iZzj);
    }

    @Override // com.google.android.recaptcha.internal.zzmn
    public final String zzh(Charset charset) {
        return new String(this.zza, 0, zzd(), charset);
    }

    @Override // com.google.android.recaptcha.internal.zzmn
    public final void zzi(zzmf zzmfVar) {
        ((zzmt) zzmfVar).zzc(this.zza, 0, zzd());
    }
}

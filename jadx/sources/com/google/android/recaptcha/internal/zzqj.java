package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzqj extends zzqo {
    public zzqj() {
        super(null);
    }

    @Override // com.google.android.recaptcha.internal.zzqo
    public final void zza() {
        if (!zzj()) {
            for (int i = 0; i < zzc(); i++) {
                ((zzoc) ((zzqk) zzg(i)).zza()).zzg();
            }
            Iterator it = zzd().iterator();
            while (it.hasNext()) {
                ((zzoc) ((Map.Entry) it.next()).getKey()).zzg();
            }
        }
        super.zza();
    }
}

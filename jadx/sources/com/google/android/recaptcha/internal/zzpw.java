package com.google.android.recaptcha.internal;

import defpackage.omc;
import defpackage.oq3;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzpw implements zzqg {
    private final zzps zza;
    private final zzqv zzb;
    private final boolean zzc;
    private final zznz zzd;

    private zzpw(zzqv zzqvVar, zznz zznzVar, zzps zzpsVar) {
        this.zzb = zzqvVar;
        this.zzc = zzpsVar instanceof zzok;
        this.zzd = zznzVar;
        this.zza = zzpsVar;
    }

    public static zzpw zzc(zzqv zzqvVar, zznz zznzVar, zzps zzpsVar) {
        return new zzpw(zzqvVar, zznzVar, zzpsVar);
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final int zza(Object obj) {
        int iZzb = ((zzon) obj).zzc.zzb();
        return this.zzc ? iZzb + ((zzok) obj).zzb.zzb() : iZzb;
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final int zzb(Object obj) {
        int iHashCode = ((zzon) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzok) obj).zzb.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final Object zze() {
        zzps zzpsVar = this.zza;
        return zzpsVar instanceof zzon ? ((zzon) zzpsVar).zzv() : zzpsVar.zzad().zzl();
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final void zzf(Object obj) {
        this.zzb.zzi(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final void zzg(Object obj, Object obj2) {
        zzqi.zzq(this.zzb, obj, obj2);
        if (this.zzc) {
            zzqi.zzp(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final void zzh(Object obj, zzqf zzqfVar, zzny zznyVar) {
        boolean zZzO;
        zzqv zzqvVar = this.zzb;
        Object objZza = zzqvVar.zza(obj);
        ((zzok) obj).zzi();
        while (zzqfVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zzqfVar.zzd();
                int iZzj = 0;
                if (iZzd != 11) {
                    if ((iZzd & 7) != 2) {
                        zZzO = zzqfVar.zzO();
                    } else {
                        if (zznyVar.zza(this.zza, iZzd >>> 3) != null) {
                            throw null;
                        }
                        zZzO = zzqvVar.zzk(objZza, zzqfVar, 0);
                    }
                    if (!zZzO) {
                        break;
                    }
                } else {
                    zzom zzomVarZza = null;
                    zzmn zzmnVarZzp = null;
                    while (zzqfVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zzqfVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zzqfVar.zzj();
                            zzomVarZza = zznyVar.zza(this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (zzomVarZza != null) {
                                throw null;
                            }
                            zzmnVarZzp = zzqfVar.zzp();
                        } else if (iZzd2 == 12 || !zzqfVar.zzO()) {
                            break;
                        }
                    }
                    if (zzqfVar.zzd() != 12) {
                        throw new zzox("Protocol message end-group tag did not match expected tag.");
                    }
                    if (zzmnVarZzp == null) {
                        continue;
                    } else {
                        if (zzomVarZza != null) {
                            throw null;
                        }
                        zzqvVar.zzg(objZza, iZzj, zzmnVarZzp);
                    }
                }
            } catch (Throwable th) {
                zzqvVar.zzj(obj, objZza);
                throw th;
            }
        }
        zzqvVar.zzj(obj, objZza);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:58:0x008b A[EDGE_INSN: B:58:0x008b->B:35:0x008b BREAK  A[LOOP:1: B:18:0x004e->B:63:0x004e], SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzqg
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzmc zzmcVar) throws zzox {
        int iZzi;
        zzon zzonVar = (zzon) obj;
        zzqw zzqwVarZzf = zzonVar.zzc;
        if (zzqwVarZzf == zzqw.zzc()) {
            zzqwVarZzf = zzqw.zzf();
            zzonVar.zzc = zzqwVarZzf;
        }
        zzqw zzqwVar = zzqwVarZzf;
        ((zzok) obj).zzi();
        zzom zzomVarZza = null;
        while (i < i2) {
            int iZzi2 = zzmd.zzi(bArr, i, zzmcVar);
            int i3 = zzmcVar.zza;
            if (i3 == 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                zzmc zzmcVar2 = zzmcVar;
                int i5 = 0;
                zzmn zzmnVar = null;
                while (true) {
                    if (iZzi2 >= i4) {
                        iZzi = iZzi2;
                        break;
                    }
                    iZzi = zzmd.zzi(bArr2, iZzi2, zzmcVar2);
                    int i6 = zzmcVar2.zza;
                    int i7 = i6 >>> 3;
                    int i8 = i6 & 7;
                    if (i7 == 2) {
                        if (i8 != 0) {
                            if (i6 != 12) {
                                break;
                                break;
                            }
                            iZzi2 = zzmd.zzo(i6, bArr2, iZzi, i4, zzmcVar2);
                        } else {
                            iZzi2 = zzmd.zzi(bArr2, iZzi, zzmcVar2);
                            i5 = zzmcVar2.zza;
                            zzomVarZza = zzmcVar2.zzd.zza(this.zza, i5);
                        }
                    } else {
                        if (i7 == 3) {
                            if (zzomVarZza != null) {
                                int i9 = zzqc.zza;
                                throw null;
                            }
                            if (i8 == 2) {
                                iZzi2 = zzmd.zza(bArr2, iZzi, zzmcVar2);
                                zzmnVar = (zzmn) zzmcVar2.zzc;
                            }
                        }
                        if (i6 != 12) {
                            break;
                        } else {
                            iZzi2 = zzmd.zzo(i6, bArr2, iZzi, i4, zzmcVar2);
                        }
                    }
                }
                if (zzmnVar != null) {
                    zzqwVar.zzj((i5 << 3) | 2, zzmnVar);
                }
                i = iZzi;
                bArr = bArr2;
                i2 = i4;
                zzmcVar = zzmcVar2;
            } else if ((i3 & 7) == 2) {
                zzomVarZza = zzmcVar.zzd.zza(this.zza, i3 >>> 3);
                if (zzomVarZza != null) {
                    int i10 = zzqc.zza;
                    throw null;
                }
                i = zzmd.zzh(i3, bArr, iZzi2, i2, zzqwVar, zzmcVar);
            } else {
                i = zzmd.zzo(i3, bArr, iZzi2, i2, zzmcVar);
            }
        }
        if (i == i2) {
            return;
        }
        omc.p("Failed to parse the message.");
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final void zzj(Object obj, zzri zzriVar) {
        Iterator itZzf = ((zzok) obj).zzb.zzf();
        while (itZzf.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzf.next();
            zzoc zzocVar = (zzoc) entry.getKey();
            if (zzocVar.zze() != zzrh.MESSAGE) {
                oq3.j("Found invalid MessageSet item.");
                return;
            }
            zzocVar.zzg();
            zzocVar.zzf();
            if (entry instanceof zzoz) {
                zzriVar.zzw(zzocVar.zza(), ((zzoz) entry).zza().zzb());
            } else {
                zzriVar.zzw(zzocVar.zza(), entry.getValue());
            }
        }
        ((zzon) obj).zzc.zzk(zzriVar);
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final boolean zzk(Object obj, Object obj2) {
        if (!((zzon) obj).zzc.equals(((zzon) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzok) obj).zzb.equals(((zzok) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzqg
    public final boolean zzl(Object obj) {
        return ((zzok) obj).zzb.zzk();
    }
}

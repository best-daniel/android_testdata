package com.google.android.recaptcha.internal;

import defpackage.omc;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzms implements zzqf {
    private final zzmr zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzms(zzmr zzmrVar) {
        byte[] bArr = zzov.zzb;
        this.zza = zzmrVar;
        zzmrVar.zzd = this;
    }

    private final void zzP(Object obj, zzqg zzqgVar, zzny zznyVar) {
        int i = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzqgVar.zzh(obj, this, zznyVar);
            if (this.zzb != this.zzc) {
                throw new zzox("Failed to parse the message.");
            }
            this.zzc = i;
        } catch (Throwable th) {
            this.zzc = i;
            throw th;
        }
    }

    private final void zzQ(Object obj, zzqg zzqgVar, zzny zznyVar) {
        zzmr zzmrVar = this.zza;
        int iZzn = zzmrVar.zzn();
        zzmrVar.zzI();
        int iZze = this.zza.zze(iZzn);
        this.zza.zza++;
        zzqgVar.zzh(obj, this, zznyVar);
        this.zza.zzz(0);
        zzmr zzmrVar2 = this.zza;
        zzmrVar2.zza--;
        zzmrVar2.zzA(iZze);
    }

    private final void zzR(int i) throws zzox {
        if (this.zza.zzd() == i) {
            return;
        }
        omc.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private final void zzS(int i) throws zzow {
        if ((this.zzb & 7) == i) {
            return;
        }
        omc.m();
    }

    private static final void zzT(int i) throws zzox {
        if ((i & 3) == 0) {
            return;
        }
        omc.p("Failed to parse the message.");
    }

    private static final void zzU(int i) throws zzox {
        if ((i & 7) == 0) {
            return;
        }
        omc.p("Failed to parse the message.");
    }

    public static zzms zzq(zzmr zzmrVar) {
        zzms zzmsVar = zzmrVar.zzd;
        return zzmsVar != null ? zzmsVar : new zzms(zzmrVar);
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzA(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzph;
        int i = this.zzb;
        if (z) {
            zzph zzphVar = (zzph) list;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    omc.m();
                    return;
                }
                int iZzn = this.zza.zzn();
                zzU(iZzn);
                int iZzd = this.zza.zzd() + iZzn;
                do {
                    zzphVar.zzg(this.zza.zzo());
                } while (this.zza.zzd() < iZzd);
                return;
            }
            do {
                zzphVar.zzg(this.zza.zzo());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    omc.m();
                    return;
                }
                int iZzn2 = this.zza.zzn();
                zzU(iZzn2);
                int iZzd2 = this.zza.zzd() + iZzn2;
                do {
                    list.add(Long.valueOf(this.zza.zzo()));
                } while (this.zza.zzd() < iZzd2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzo()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzB(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzof;
        int i = this.zzb;
        if (z) {
            zzof zzofVar = (zzof) list;
            int i2 = i & 7;
            if (i2 == 2) {
                int iZzn = this.zza.zzn();
                zzT(iZzn);
                int iZzd = this.zza.zzd() + iZzn;
                do {
                    zzofVar.zzf(this.zza.zzc());
                } while (this.zza.zzd() < iZzd);
                return;
            }
            if (i2 != 5) {
                omc.m();
                return;
            }
            do {
                zzofVar.zzf(this.zza.zzc());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iZzn2 = this.zza.zzn();
                zzT(iZzn2);
                int iZzd2 = this.zza.zzd() + iZzn2;
                do {
                    list.add(Float.valueOf(this.zza.zzc()));
                } while (this.zza.zzd() < iZzd2);
                return;
            }
            if (i3 != 5) {
                omc.m();
                return;
            }
            do {
                list.add(Float.valueOf(this.zza.zzc()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    @Deprecated
    public final void zzC(List list, zzqg zzqgVar, zzny zznyVar) throws zzow {
        int iZzm;
        int i = this.zzb;
        if ((i & 7) != 3) {
            omc.m();
            return;
        }
        do {
            Object objZze = zzqgVar.zze();
            zzP(objZze, zzqgVar, zznyVar);
            zzqgVar.zzf(objZze);
            list.add(objZze);
            if (this.zza.zzC() || this.zzd != 0) {
                return;
            } else {
                iZzm = this.zza.zzm();
            }
        } while (iZzm == i);
        this.zzd = iZzm;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzD(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzoo;
        int i = this.zzb;
        if (z) {
            zzoo zzooVar = (zzoo) list;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar = this.zza;
                int iZzd = zzmrVar.zzd() + zzmrVar.zzn();
                do {
                    zzooVar.zzh(this.zza.zzh());
                } while (this.zza.zzd() < iZzd);
                zzR(iZzd);
                return;
            }
            do {
                zzooVar.zzh(this.zza.zzh());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar2 = this.zza;
                int iZzd2 = zzmrVar2.zzd() + zzmrVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzh()));
                } while (this.zza.zzd() < iZzd2);
                zzR(iZzd2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzh()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzE(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzph;
        int i = this.zzb;
        if (z) {
            zzph zzphVar = (zzph) list;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar = this.zza;
                int iZzd = zzmrVar.zzd() + zzmrVar.zzn();
                do {
                    zzphVar.zzg(this.zza.zzp());
                } while (this.zza.zzd() < iZzd);
                zzR(iZzd);
                return;
            }
            do {
                zzphVar.zzg(this.zza.zzp());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar2 = this.zza;
                int iZzd2 = zzmrVar2.zzd() + zzmrVar2.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zzp()));
                } while (this.zza.zzd() < iZzd2);
                zzR(iZzd2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzp()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzF(List list, zzqg zzqgVar, zzny zznyVar) throws zzow {
        int iZzm;
        int i = this.zzb;
        if ((i & 7) != 2) {
            omc.m();
            return;
        }
        do {
            Object objZze = zzqgVar.zze();
            zzQ(objZze, zzqgVar, zznyVar);
            zzqgVar.zzf(objZze);
            list.add(objZze);
            if (this.zza.zzC() || this.zzd != 0) {
                return;
            } else {
                iZzm = this.zza.zzm();
            }
        } while (iZzm == i);
        this.zzd = iZzm;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzG(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzoo;
        int i = this.zzb;
        if (z) {
            zzoo zzooVar = (zzoo) list;
            int i2 = i & 7;
            if (i2 == 2) {
                int iZzn = this.zza.zzn();
                zzT(iZzn);
                int iZzd = this.zza.zzd() + iZzn;
                do {
                    zzooVar.zzh(this.zza.zzk());
                } while (this.zza.zzd() < iZzd);
                return;
            }
            if (i2 != 5) {
                omc.m();
                return;
            }
            do {
                zzooVar.zzh(this.zza.zzk());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iZzn2 = this.zza.zzn();
                zzT(iZzn2);
                int iZzd2 = this.zza.zzd() + iZzn2;
                do {
                    list.add(Integer.valueOf(this.zza.zzk()));
                } while (this.zza.zzd() < iZzd2);
                return;
            }
            if (i3 != 5) {
                omc.m();
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzk()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzH(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzph;
        int i = this.zzb;
        if (z) {
            zzph zzphVar = (zzph) list;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    omc.m();
                    return;
                }
                int iZzn = this.zza.zzn();
                zzU(iZzn);
                int iZzd = this.zza.zzd() + iZzn;
                do {
                    zzphVar.zzg(this.zza.zzt());
                } while (this.zza.zzd() < iZzd);
                return;
            }
            do {
                zzphVar.zzg(this.zza.zzt());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    omc.m();
                    return;
                }
                int iZzn2 = this.zza.zzn();
                zzU(iZzn2);
                int iZzd2 = this.zza.zzd() + iZzn2;
                do {
                    list.add(Long.valueOf(this.zza.zzt()));
                } while (this.zza.zzd() < iZzd2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzt()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzI(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzoo;
        int i = this.zzb;
        if (z) {
            zzoo zzooVar = (zzoo) list;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar = this.zza;
                int iZzd = zzmrVar.zzd() + zzmrVar.zzn();
                do {
                    zzooVar.zzh(this.zza.zzl());
                } while (this.zza.zzd() < iZzd);
                zzR(iZzd);
                return;
            }
            do {
                zzooVar.zzh(this.zza.zzl());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar2 = this.zza;
                int iZzd2 = zzmrVar2.zzd() + zzmrVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzl()));
                } while (this.zza.zzd() < iZzd2);
                zzR(iZzd2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzl()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzJ(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzph;
        int i = this.zzb;
        if (z) {
            zzph zzphVar = (zzph) list;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar = this.zza;
                int iZzd = zzmrVar.zzd() + zzmrVar.zzn();
                do {
                    zzphVar.zzg(this.zza.zzu());
                } while (this.zza.zzd() < iZzd);
                zzR(iZzd);
                return;
            }
            do {
                zzphVar.zzg(this.zza.zzu());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar2 = this.zza;
                int iZzd2 = zzmrVar2.zzd() + zzmrVar2.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zzu()));
                } while (this.zza.zzd() < iZzd2);
                zzR(iZzd2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzu()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzK(List list, boolean z) throws zzow {
        int iZzm;
        int iZzm2;
        if ((this.zzb & 7) != 2) {
            omc.m();
            return;
        }
        if ((list instanceof zzpe) && !z) {
            zzpe zzpeVar = (zzpe) list;
            do {
                zzp();
                zzpeVar.zzb();
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            do {
                list.add(z ? zzs() : zzr());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzL(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzoo;
        int i = this.zzb;
        if (z) {
            zzoo zzooVar = (zzoo) list;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar = this.zza;
                int iZzd = zzmrVar.zzd() + zzmrVar.zzn();
                do {
                    zzooVar.zzh(this.zza.zzn());
                } while (this.zza.zzd() < iZzd);
                zzR(iZzd);
                return;
            }
            do {
                zzooVar.zzh(this.zza.zzn());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar2 = this.zza;
                int iZzd2 = zzmrVar2.zzd() + zzmrVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzn()));
                } while (this.zza.zzd() < iZzd2);
                zzR(iZzd2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzn()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzM(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzph;
        int i = this.zzb;
        if (z) {
            zzph zzphVar = (zzph) list;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar = this.zza;
                int iZzd = zzmrVar.zzd() + zzmrVar.zzn();
                do {
                    zzphVar.zzg(this.zza.zzv());
                } while (this.zza.zzd() < iZzd);
                zzR(iZzd);
                return;
            }
            do {
                zzphVar.zzg(this.zza.zzv());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar2 = this.zza;
                int iZzd2 = zzmrVar2.zzd() + zzmrVar2.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zzv()));
                } while (this.zza.zzd() < iZzd2);
                zzR(iZzd2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzv()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final boolean zzN() throws zzow {
        zzS(0);
        return this.zza.zzD();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final boolean zzO() {
        int i;
        if (this.zza.zzC() || (i = this.zzb) == this.zzc) {
            return false;
        }
        return this.zza.zzE(i);
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final double zza() throws zzow {
        zzS(1);
        return this.zza.zzb();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final float zzb() throws zzow {
        zzS(5);
        return this.zza.zzc();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final int zzc() {
        int iZzm = this.zzd;
        if (iZzm != 0) {
            this.zzb = iZzm;
            this.zzd = 0;
        } else {
            iZzm = this.zza.zzm();
            this.zzb = iZzm;
        }
        if (iZzm == 0 || iZzm == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return iZzm >>> 3;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final int zze() throws zzow {
        zzS(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final int zzf() throws zzow {
        zzS(5);
        return this.zza.zzg();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final int zzg() throws zzow {
        zzS(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final int zzh() throws zzow {
        zzS(5);
        return this.zza.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final int zzi() throws zzow {
        zzS(0);
        return this.zza.zzl();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final int zzj() throws zzow {
        zzS(0);
        return this.zza.zzn();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final long zzk() throws zzow {
        zzS(1);
        return this.zza.zzo();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final long zzl() throws zzow {
        zzS(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final long zzm() throws zzow {
        zzS(1);
        return this.zza.zzt();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final long zzn() throws zzow {
        zzS(0);
        return this.zza.zzu();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final long zzo() throws zzow {
        zzS(0);
        return this.zza.zzv();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final zzmn zzp() throws zzow {
        zzS(2);
        return this.zza.zzw();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final String zzr() throws zzow {
        zzS(2);
        return this.zza.zzx();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final String zzs() throws zzow {
        zzS(2);
        return this.zza.zzy();
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzt(Object obj, zzqg zzqgVar, zzny zznyVar) throws zzow {
        zzS(3);
        zzP(obj, zzqgVar, zznyVar);
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzu(Object obj, zzqg zzqgVar, zzny zznyVar) throws zzow {
        zzS(2);
        zzQ(obj, zzqgVar, zznyVar);
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzv(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzme;
        int i = this.zzb;
        if (z) {
            zzme zzmeVar = (zzme) list;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar = this.zza;
                int iZzd = zzmrVar.zzd() + zzmrVar.zzn();
                do {
                    zzmeVar.zze(this.zza.zzD());
                } while (this.zza.zzd() < iZzd);
                zzR(iZzd);
                return;
            }
            do {
                zzmeVar.zze(this.zza.zzD());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar2 = this.zza;
                int iZzd2 = zzmrVar2.zzd() + zzmrVar2.zzn();
                do {
                    list.add(Boolean.valueOf(this.zza.zzD()));
                } while (this.zza.zzd() < iZzd2);
                zzR(iZzd2);
                return;
            }
            do {
                list.add(Boolean.valueOf(this.zza.zzD()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzw(List list) throws zzow {
        int iZzm;
        if ((this.zzb & 7) != 2) {
            omc.m();
            return;
        }
        do {
            list.add(zzp());
            if (this.zza.zzC()) {
                return;
            } else {
                iZzm = this.zza.zzm();
            }
        } while (iZzm == this.zzb);
        this.zzd = iZzm;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzx(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzns;
        int i = this.zzb;
        if (z) {
            zzns zznsVar = (zzns) list;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    omc.m();
                    return;
                }
                int iZzn = this.zza.zzn();
                zzU(iZzn);
                int iZzd = this.zza.zzd() + iZzn;
                do {
                    zznsVar.zzf(this.zza.zzb());
                } while (this.zza.zzd() < iZzd);
                return;
            }
            do {
                zznsVar.zzf(this.zza.zzb());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    omc.m();
                    return;
                }
                int iZzn2 = this.zza.zzn();
                zzU(iZzn2);
                int iZzd2 = this.zza.zzd() + iZzn2;
                do {
                    list.add(Double.valueOf(this.zza.zzb()));
                } while (this.zza.zzd() < iZzd2);
                return;
            }
            do {
                list.add(Double.valueOf(this.zza.zzb()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzy(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzoo;
        int i = this.zzb;
        if (z) {
            zzoo zzooVar = (zzoo) list;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar = this.zza;
                int iZzd = zzmrVar.zzd() + zzmrVar.zzn();
                do {
                    zzooVar.zzh(this.zza.zzf());
                } while (this.zza.zzd() < iZzd);
                zzR(iZzd);
                return;
            }
            do {
                zzooVar.zzh(this.zza.zzf());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    omc.m();
                    return;
                }
                zzmr zzmrVar2 = this.zza;
                int iZzd2 = zzmrVar2.zzd() + zzmrVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzf()));
                } while (this.zza.zzd() < iZzd2);
                zzR(iZzd2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzf()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    @Override // com.google.android.recaptcha.internal.zzqf
    public final void zzz(List list) throws zzox {
        int iZzm;
        int iZzm2;
        boolean z = list instanceof zzoo;
        int i = this.zzb;
        if (z) {
            zzoo zzooVar = (zzoo) list;
            int i2 = i & 7;
            if (i2 == 2) {
                int iZzn = this.zza.zzn();
                zzT(iZzn);
                int iZzd = this.zza.zzd() + iZzn;
                do {
                    zzooVar.zzh(this.zza.zzg());
                } while (this.zza.zzd() < iZzd);
                return;
            }
            if (i2 != 5) {
                omc.m();
                return;
            }
            do {
                zzooVar.zzh(this.zza.zzg());
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm2 = this.zza.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iZzn2 = this.zza.zzn();
                zzT(iZzn2);
                int iZzd2 = this.zza.zzd() + iZzn2;
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                } while (this.zza.zzd() < iZzd2);
                return;
            }
            if (i3 != 5) {
                omc.m();
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzg()));
                if (this.zza.zzC()) {
                    return;
                } else {
                    iZzm = this.zza.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }
}

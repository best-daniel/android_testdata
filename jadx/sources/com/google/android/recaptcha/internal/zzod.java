package com.google.android.recaptcha.internal;

import defpackage.dwd;
import defpackage.ms4;
import defpackage.oq3;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzod {
    private static final zzod zzb = new zzod(true);
    final zzqo zza = new zzqj();
    private boolean zzc;
    private boolean zzd;

    private zzod(boolean z) {
        zzg();
        zzg();
    }

    public static int zza(zzoc zzocVar, Object obj) {
        int iZzd;
        int iZzA;
        zzrg zzrgVarZzd = zzocVar.zzd();
        int iZza = zzocVar.zza();
        zzocVar.zzg();
        int iZzA2 = zzmw.zzA(iZza << 3);
        if (zzrgVarZzd == zzrg.zzj) {
            byte[] bArr = zzov.zzb;
            if (((zzps) obj) instanceof zzly) {
                throw null;
            }
            iZzA2 += iZzA2;
        }
        zzrh zzrhVar = zzrh.INT;
        int iZzB = 4;
        switch (zzrgVarZzd.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iZzB = 8;
                return iZzA2 + iZzB;
            case 1:
                ((Float) obj).getClass();
                return iZzA2 + iZzB;
            case 2:
                iZzB = zzmw.zzB(((Long) obj).longValue());
                return iZzA2 + iZzB;
            case 3:
                iZzB = zzmw.zzB(((Long) obj).longValue());
                return iZzA2 + iZzB;
            case 4:
                iZzB = zzmw.zzB(((Integer) obj).intValue());
                return iZzA2 + iZzB;
            case 5:
                ((Long) obj).getClass();
                iZzB = 8;
                return iZzA2 + iZzB;
            case 6:
                ((Integer) obj).getClass();
                return iZzA2 + iZzB;
            case 7:
                ((Boolean) obj).getClass();
                iZzB = 1;
                return iZzA2 + iZzB;
            case 8:
                if (obj instanceof zzmn) {
                    iZzd = ((zzmn) obj).zzd();
                    iZzA = zzmw.zzA(iZzd);
                    iZzB = iZzA + iZzd;
                } else {
                    iZzB = zzmw.zzz((String) obj);
                }
                return iZzA2 + iZzB;
            case 9:
                iZzB = ((zzps) obj).zzo();
                return iZzA2 + iZzB;
            case 10:
                if (obj instanceof zzpc) {
                    iZzd = ((zzpc) obj).zza();
                    iZzA = zzmw.zzA(iZzd);
                    iZzB = iZzA + iZzd;
                } else {
                    iZzB = zzmw.zzx((zzps) obj);
                }
                return iZzA2 + iZzB;
            case 11:
                if (obj instanceof zzmn) {
                    iZzd = ((zzmn) obj).zzd();
                    iZzA = zzmw.zzA(iZzd);
                } else {
                    iZzd = ((byte[]) obj).length;
                    iZzA = zzmw.zzA(iZzd);
                }
                iZzB = iZzA + iZzd;
                return iZzA2 + iZzB;
            case 12:
                iZzB = zzmw.zzA(((Integer) obj).intValue());
                return iZzA2 + iZzB;
            case 13:
                iZzB = obj instanceof zzop ? zzmw.zzB(((zzop) obj).zza()) : zzmw.zzB(((Integer) obj).intValue());
                return iZzA2 + iZzB;
            case 14:
                ((Integer) obj).getClass();
                return iZzA2 + iZzB;
            case 15:
                ((Long) obj).getClass();
                iZzB = 8;
                return iZzA2 + iZzB;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iZzB = zzmw.zzA((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iZzA2 + iZzB;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iZzB = zzmw.zzB((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iZzA2 + iZzB;
            default:
                ms4.h("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    public static zzod zzd() {
        return zzb;
    }

    private static Object zzl(Object obj) {
        if (obj instanceof zzpx) {
            return ((zzpx) obj).zzd();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zzm(Map.Entry entry) {
        zzoc zzocVar = (zzoc) entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof zzpc;
        zzocVar.zzg();
        if (zzocVar.zze() != zzrh.MESSAGE) {
            if (z) {
                oq3.j("Lazy fields must be message-valued");
                return;
            } else {
                this.zza.put(zzocVar, zzl(value));
                return;
            }
        }
        Object objZze = zze(zzocVar);
        if (objZze != null) {
            if (z) {
                throw null;
            }
            this.zza.put(zzocVar, objZze instanceof zzpx ? zzocVar.zzc((zzpx) objZze, (zzpx) value) : zzocVar.zzb(((zzps) objZze).zzae(), (zzps) value).zzk());
        } else {
            this.zza.put(zzocVar, zzl(value));
            if (z) {
                this.zzd = true;
            }
        }
    }

    private static boolean zzn(Map.Entry entry) {
        zzoc zzocVar = (zzoc) entry.getKey();
        if (zzocVar.zze() != zzrh.MESSAGE) {
            return true;
        }
        zzocVar.zzg();
        Object value = entry.getValue();
        if (value instanceof zzpt) {
            return ((zzpt) value).zzp();
        }
        if (value instanceof zzpc) {
            return true;
        }
        oq3.n("Wrong object type used with protocol message reflection.");
        return false;
    }

    private static final int zzo(Map.Entry entry) {
        int i;
        int iZzA;
        int iZzx;
        zzoc zzocVar = (zzoc) entry.getKey();
        Object value = entry.getValue();
        if (zzocVar.zze() != zzrh.MESSAGE) {
            return zza(zzocVar, value);
        }
        zzocVar.zzg();
        zzocVar.zzf();
        if (value instanceof zzpc) {
            int iZza = ((zzoc) entry.getKey()).zza();
            int iZzA2 = zzmw.zzA(8);
            i = iZzA2 + iZzA2;
            iZzA = zzmw.zzA(iZza) + zzmw.zzA(16);
            int iZzA3 = zzmw.zzA(24);
            int iZza2 = ((zzpc) value).zza();
            iZzx = dwd.p(iZza2, iZza2, iZzA3);
        } else {
            int iZza3 = ((zzoc) entry.getKey()).zza();
            int iZzA4 = zzmw.zzA(8);
            i = iZzA4 + iZzA4;
            iZzA = zzmw.zzA(iZza3) + zzmw.zzA(16);
            iZzx = zzmw.zzx((zzps) value) + zzmw.zzA(24);
        }
        return i + iZzA + iZzx;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzod) {
            return this.zza.equals(((zzod) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzb() {
        zzqo zzqoVar;
        int iZzc = this.zza.zzc();
        int i = 0;
        int iZzo = 0;
        while (true) {
            zzqoVar = this.zza;
            if (i >= iZzc) {
                break;
            }
            iZzo += zzo(zzqoVar.zzg(i));
            i++;
        }
        Iterator it = zzqoVar.zzd().iterator();
        while (it.hasNext()) {
            iZzo += zzo((Map.Entry) it.next());
        }
        return iZzo;
    }

    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzod clone() {
        zzqo zzqoVar;
        zzod zzodVar = new zzod();
        int iZzc = this.zza.zzc();
        int i = 0;
        while (true) {
            zzqoVar = this.zza;
            if (i >= iZzc) {
                break;
            }
            Map.Entry entryZzg = zzqoVar.zzg(i);
            zzodVar.zzi((zzoc) ((zzqk) entryZzg).zza(), entryZzg.getValue());
            i++;
        }
        for (Map.Entry entry : zzqoVar.zzd()) {
            zzodVar.zzi((zzoc) entry.getKey(), entry.getValue());
        }
        zzodVar.zzd = this.zzd;
        return zzodVar;
    }

    public final Object zze(zzoc zzocVar) {
        Object obj = this.zza.get(zzocVar);
        if (obj instanceof zzpc) {
            throw null;
        }
        return obj;
    }

    public final Iterator zzf() {
        if (this.zza.isEmpty()) {
            return Collections.emptyIterator();
        }
        boolean z = this.zzd;
        zzqo zzqoVar = this.zza;
        return z ? new zzpa(zzqoVar.entrySet().iterator()) : zzqoVar.entrySet().iterator();
    }

    public final void zzg() {
        zzqo zzqoVar;
        if (this.zzc) {
            return;
        }
        int iZzc = this.zza.zzc();
        int i = 0;
        while (true) {
            zzqoVar = this.zza;
            if (i >= iZzc) {
                break;
            }
            Object value = zzqoVar.zzg(i).getValue();
            if (value instanceof zzon) {
                ((zzon) value).zzG();
            }
            i++;
        }
        Iterator it = zzqoVar.zzd().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzon) {
                ((zzon) value2).zzG();
            }
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzh(zzod zzodVar) {
        zzqo zzqoVar;
        int iZzc = zzodVar.zza.zzc();
        int i = 0;
        while (true) {
            zzqoVar = zzodVar.zza;
            if (i >= iZzc) {
                break;
            }
            zzm(zzqoVar.zzg(i));
            i++;
        }
        Iterator it = zzqoVar.zzd().iterator();
        while (it.hasNext()) {
            zzm((Map.Entry) it.next());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if ((r4 instanceof com.google.android.recaptcha.internal.zzop) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r0 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if ((r4 instanceof com.google.android.recaptcha.internal.zzpc) == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzi(com.google.android.recaptcha.internal.zzoc r3, java.lang.Object r4) {
        /*
            r2 = this;
            r3.zzg()
            com.google.android.recaptcha.internal.zzrg r0 = r3.zzd()
            byte[] r1 = com.google.android.recaptcha.internal.zzov.zzb
            r4.getClass()
            com.google.android.recaptcha.internal.zzrg r1 = com.google.android.recaptcha.internal.zzrg.zza
            com.google.android.recaptcha.internal.zzrh r1 = com.google.android.recaptcha.internal.zzrh.INT
            com.google.android.recaptcha.internal.zzrh r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L46;
                case 1: goto L43;
                case 2: goto L40;
                case 3: goto L3d;
                case 4: goto L3a;
                case 5: goto L37;
                case 6: goto L2e;
                case 7: goto L25;
                case 8: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L57
        L1c:
            boolean r0 = r4 instanceof com.google.android.recaptcha.internal.zzps
            if (r0 != 0) goto L4a
            boolean r0 = r4 instanceof com.google.android.recaptcha.internal.zzpc
            if (r0 == 0) goto L57
            goto L4a
        L25:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 != 0) goto L4a
            boolean r0 = r4 instanceof com.google.android.recaptcha.internal.zzop
            if (r0 == 0) goto L57
            goto L4a
        L2e:
            boolean r0 = r4 instanceof com.google.android.recaptcha.internal.zzmn
            if (r0 != 0) goto L4a
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L57
            goto L4a
        L37:
            boolean r0 = r4 instanceof java.lang.String
            goto L48
        L3a:
            boolean r0 = r4 instanceof java.lang.Boolean
            goto L48
        L3d:
            boolean r0 = r4 instanceof java.lang.Double
            goto L48
        L40:
            boolean r0 = r4 instanceof java.lang.Float
            goto L48
        L43:
            boolean r0 = r4 instanceof java.lang.Long
            goto L48
        L46:
            boolean r0 = r4 instanceof java.lang.Integer
        L48:
            if (r0 == 0) goto L57
        L4a:
            boolean r0 = r4 instanceof com.google.android.recaptcha.internal.zzpc
            if (r0 == 0) goto L51
            r0 = 1
            r2.zzd = r0
        L51:
            com.google.android.recaptcha.internal.zzqo r2 = r2.zza
            r2.put(r3, r4)
            return
        L57:
            int r2 = r3.zza()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.google.android.recaptcha.internal.zzrg r3 = r3.zzd()
            com.google.android.recaptcha.internal.zzrh r3 = r3.zza()
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4}
            java.lang.String r3 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            defpackage.omc.k(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzod.zzi(com.google.android.recaptcha.internal.zzoc, java.lang.Object):void");
    }

    public final boolean zzj() {
        return this.zzc;
    }

    public final boolean zzk() {
        int iZzc = this.zza.zzc();
        int i = 0;
        while (true) {
            zzqo zzqoVar = this.zza;
            if (i >= iZzc) {
                Iterator it = zzqoVar.zzd().iterator();
                while (it.hasNext()) {
                    if (!zzn((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (!zzn(zzqoVar.zzg(i))) {
                return false;
            }
            i++;
        }
    }

    private zzod() {
    }
}

package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import defpackage.bb5;
import defpackage.h13;
import defpackage.i13;
import defpackage.iic;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.mwc;
import defpackage.oo9;
import defpackage.sbf;
import defpackage.utb;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzba extends utb implements bb5 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbb zzc;
    final /* synthetic */ zzfm zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzba(zzbb zzbbVar, zzfm zzfmVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.zzc = zzbbVar;
        this.zzd = zzfmVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new zzba(this.zzc, this.zzd, jf3Var);
    }

    @Override // defpackage.bb5
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzba) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        zzbo zzboVar;
        oo9 oo9Var = this.zzb;
        try {
            if (oo9Var != 0) {
                oo9 oo9Var2 = (oo9) this.zza;
                mwc.g(obj);
                oo9Var = oo9Var2;
                this = this;
            } else {
                oo9 oo9VarL = ksb.l(obj);
                zzaz zzazVar = new zzaz(this.zzc, this.zzd, oo9VarL, null);
                this.zza = oo9VarL;
                this.zzb = 1;
                Object objF = sbf.f(60000L, zzazVar, this);
                zh3 zh3Var = zh3.a;
                oo9Var = oo9VarL;
                this = objF;
                if (objF == zh3Var) {
                    return zh3Var;
                }
            }
        } catch (Exception e) {
            h13 h13VarZzf = this.zzc.zzf();
            Throwable th = (Throwable) oo9Var.a;
            if (th == null) {
                th = e;
            }
            ((i13) h13VarZzf).g0(th);
            this.zzc.zzc = zzbc.zza;
            zzfm zzfmVar = this.zzd;
            zzbp zzbpVar = zzbp.zzb;
            Throwable th2 = (Throwable) oo9Var.a;
            if (th2 == null) {
                th2 = e;
            }
            if (th2 instanceof StandardIntegrityException) {
                int errorCode = ((StandardIntegrityException) th2).getErrorCode();
                if (errorCode == -100) {
                    zzboVar = zzbo.zzaV;
                } else if (errorCode == -12) {
                    zzboVar = zzbo.zzaO;
                } else if (errorCode == -3) {
                    zzboVar = zzbo.zzaI;
                } else if (errorCode == -2) {
                    zzboVar = zzbo.zzaH;
                } else if (errorCode != -1) {
                    switch (errorCode) {
                        case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                            zzboVar = zzbo.zzaU;
                            break;
                        case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                            zzboVar = zzbo.zzaT;
                            break;
                        case -17:
                            zzboVar = zzbo.zzaS;
                            break;
                        case -16:
                            zzboVar = zzbo.zzaR;
                            break;
                        case -15:
                            zzboVar = zzbo.zzaQ;
                            break;
                        case -14:
                            zzboVar = zzbo.zzaP;
                            break;
                        default:
                            switch (errorCode) {
                                case -9:
                                    zzboVar = zzbo.zzaN;
                                    break;
                                case -8:
                                    zzboVar = zzbo.zzaM;
                                    break;
                                case -7:
                                    zzboVar = zzbo.zzaL;
                                    break;
                                case -6:
                                    zzboVar = zzbo.zzaK;
                                    break;
                                case -5:
                                    zzboVar = zzbo.zzaJ;
                                    break;
                                default:
                                    zzboVar = zzbo.zza;
                                    break;
                            }
                            break;
                    }
                } else {
                    zzboVar = zzbo.zzaG;
                }
            } else {
                zzboVar = zzbo.zza;
            }
            zzfmVar.zzb(new zzbr(zzbpVar, zzboVar, e.getMessage()));
        }
        return iic.a;
    }
}

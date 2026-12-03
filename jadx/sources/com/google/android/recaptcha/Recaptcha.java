package com.google.android.recaptcha;

import android.app.Application;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.internal.zzdi;
import com.google.android.recaptcha.internal.zzdz;
import defpackage.ev9;
import defpackage.gv9;
import defpackage.jf3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.x24;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class Recaptcha {
    public static final Recaptcha INSTANCE = new Recaptcha();

    private Recaptcha() {
    }

    public static final Task<RecaptchaTasksClient> fetchTaskClient(Application application, String str) {
        return zzdi.zze(application, str);
    }

    /* JADX INFO: renamed from: getClient-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m5getClientBWLJW6A$default(Recaptcha recaptcha, Application application, String str, long j, jf3 jf3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 10000;
        }
        return recaptcha.m6getClientBWLJW6A(application, str, j, jf3Var);
    }

    @x24
    public static final Task<RecaptchaTasksClient> getTasksClient(Application application, String str) {
        return zzdi.zzc(application, str, 10000L);
    }

    public final Object fetchClient(Application application, String str, jf3<? super RecaptchaClient> jf3Var) {
        return zzdi.zzd(application, str, jf3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @x24
    /* JADX INFO: renamed from: getClient-BWLJW6A, reason: not valid java name */
    public final Object m6getClientBWLJW6A(Application application, String str, long j, jf3<? super gv9> jf3Var) {
        Recaptcha$getClient$1 recaptcha$getClient$1;
        if (jf3Var instanceof Recaptcha$getClient$1) {
            recaptcha$getClient$1 = (Recaptcha$getClient$1) jf3Var;
            int i = recaptcha$getClient$1.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                recaptcha$getClient$1.zzc = i - Integer.MIN_VALUE;
            } else {
                recaptcha$getClient$1 = new Recaptcha$getClient$1(this, jf3Var);
            }
        } else {
            recaptcha$getClient$1 = new Recaptcha$getClient$1(this, jf3Var);
        }
        Object objZzb = recaptcha$getClient$1.zza;
        int i2 = recaptcha$getClient$1.zzc;
        try {
            if (i2 == 0) {
                mwc.g(objZzb);
                recaptcha$getClient$1.zzc = 1;
                objZzb = zzdi.zzb(application, str, j, recaptcha$getClient$1);
                zh3 zh3Var = zh3.a;
                if (objZzb == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objZzb);
            }
            return (zzdz) objZzb;
        } catch (Throwable th) {
            return new ev9(th);
        }
    }

    @x24
    public static final Task<RecaptchaTasksClient> getTasksClient(Application application, String str, long j) {
        return zzdi.zzc(application, str, j);
    }
}

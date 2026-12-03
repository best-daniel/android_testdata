package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import defpackage.i13;
import defpackage.jh3;
import defpackage.qm6;
import defpackage.wx3;
import defpackage.zif;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzco {
    public static final wx3 zza(Task task) {
        final i13 i13VarB = zif.b();
        task.addOnCompleteListener(zzcm.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzcl
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                jh3 jh3Var = i13VarB;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((i13) jh3Var).g0(exception);
                } else if (task2.isCanceled()) {
                    ((qm6) jh3Var).cancel(null);
                } else {
                    ((i13) jh3Var).S(task2.getResult());
                }
            }
        });
        return new zzcn(i13VarB);
    }
}

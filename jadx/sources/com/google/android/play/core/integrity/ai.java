package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class ai implements IntegrityManager {
    private final ar a;

    public ai(ar arVar) {
        this.a = arVar;
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task<IntegrityTokenResponse> requestIntegrityToken(IntegrityTokenRequest integrityTokenRequest) {
        return this.a.c(integrityTokenRequest);
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task<Integer> showDialog(IntegrityDialogRequest integrityDialogRequest) {
        return this.a.d(integrityDialogRequest);
    }
}

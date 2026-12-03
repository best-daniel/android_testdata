package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.stytch.sdk.common.ConstantsKt;
import defpackage.u6d;
import defpackage.w6d;
import defpackage.y5d;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class aq extends u6d {
    final /* synthetic */ ar a;
    private final w6d b;
    private final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq(ar arVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
        Objects.requireNonNull(arVar);
        this.a = arVar;
        this.b = new w6d("OnRequestIntegrityTokenCallback");
        this.c = taskCompletionSource;
    }

    @Override // defpackage.u6d
    public final void b(Bundle bundle) {
        ar arVar = this.a;
        y5d y5dVar = arVar.a;
        TaskCompletionSource taskCompletionSource = this.c;
        y5dVar.d(taskCompletionSource);
        this.b.c("onRequestIntegrityToken", new Object[0]);
        ApiException apiExceptionA = arVar.f.a(bundle);
        if (apiExceptionA != null) {
            taskCompletionSource.trySetException(apiExceptionA);
            return;
        }
        String string = bundle.getString(ConstantsKt.QUERY_TOKEN);
        if (string == null) {
            taskCompletionSource.trySetException(new IntegrityServiceException(-100, false, null));
            return;
        }
        long j = bundle.getLong("request.token.sid");
        ap apVar = new ap(this, arVar.c, j);
        a aVar = new a();
        aVar.c(string);
        aVar.a(apVar);
        aVar.b(j);
        taskCompletionSource.trySetResult(aVar.d());
    }
}

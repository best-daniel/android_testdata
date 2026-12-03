package com.linecorp.linesdk.auth.internal;

import android.content.Intent;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.auth.LineLoginResult;
import defpackage.v37;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.a;
        LineAuthenticationStatus lineAuthenticationStatus = dVar.h;
        LineAuthenticationActivity lineAuthenticationActivity = dVar.a;
        if (lineAuthenticationStatus.e == 3 || lineAuthenticationActivity.isFinishing()) {
            return;
        }
        Intent intent = d.i;
        if (intent == null) {
            lineAuthenticationActivity.a(LineLoginResult.a(v37.b, LineApiError.d));
        } else {
            dVar.a(intent);
            d.i = null;
        }
    }
}

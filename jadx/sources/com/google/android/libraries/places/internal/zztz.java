package com.google.android.libraries.places.internal;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.style.URLSpan;
import android.view.View;
import defpackage.kpf;
import defpackage.ppf;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zztz extends URLSpan {
    public final /* synthetic */ kpf a;
    public final /* synthetic */ Uri b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zztz(kpf kpfVar, Uri uri, String str) {
        super(str);
        this.a = kpfVar;
        this.b = uri;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        view.getClass();
        kpf kpfVar = this.a;
        Uri uri = kpf.c;
        try {
            kpfVar.getContext().startActivity(new Intent("android.intent.action.VIEW", this.b));
        } catch (ActivityNotFoundException unused) {
            Context context = kpfVar.getContext();
            context.getClass();
            new ppf(context, kpfVar.a).show();
        }
    }
}

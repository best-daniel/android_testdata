package defpackage;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i1d extends ContentObserver {
    public final /* synthetic */ l21 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1d(l21 l21Var, Handler handler) {
        super(handler);
        this.a = l21Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        this.a.m(iic.a);
    }
}

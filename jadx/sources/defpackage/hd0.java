package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hd0 extends ContentObserver {
    public final ContentResolver a;
    public final Uri b;
    public final /* synthetic */ id0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd0(id0 id0Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.c = id0Var;
        this.a = contentResolver;
        this.b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.c.t();
    }
}

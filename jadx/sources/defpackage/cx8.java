package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cx8 extends ContentObserver {
    public final /* synthetic */ y68 a;
    public final /* synthetic */ ContentResolver b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx8(y68 y68Var, ContentResolver contentResolver, Handler handler) {
        super(handler);
        this.a = y68Var;
        this.b = contentResolver;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        ((tbb) this.a).setValue(Boolean.valueOf(Settings.Global.getFloat(this.b, "animator_duration_scale", 1.0f) == 0.0f));
    }
}

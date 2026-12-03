package defpackage;

import okhttp3.MultipartBody;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ds8 extends rof {
    public static final ds8 c = new ds8();

    @Override // defpackage.rof
    public final void a(xs9 xs9Var, Object obj) {
        MultipartBody.Part part = (MultipartBody.Part) obj;
        if (part != null) {
            xs9Var.i.c.add(part);
        }
    }
}

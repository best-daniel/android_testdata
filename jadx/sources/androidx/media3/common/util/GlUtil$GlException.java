package androidx.media3.common.util;

import defpackage.b66;
import defpackage.f45;
import defpackage.up9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class GlUtil$GlException extends Exception {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GlUtil$GlException(String str) {
        this(str, up9.e);
        f45 f45Var = b66.b;
    }

    public GlUtil$GlException(String str, up9 up9Var) {
        super(str);
        b66.q(up9Var);
    }
}

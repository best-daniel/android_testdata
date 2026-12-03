package com.google.android.gms.internal.play_billing;

import defpackage.emf;
import defpackage.nqf;
import defpackage.qhf;
import defpackage.ynf;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public Object a;
    public ynf b;
    public nqf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        ynf ynfVar = this.b;
        if (ynfVar != null) {
            emf emfVar = ynfVar.b;
            emfVar.getClass();
            if (obj == null) {
                obj = qhf.g;
            }
            if (qhf.f.h(emfVar, null, obj)) {
                qhf.d(emfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        nqf nqfVar;
        ynf ynfVar = this.b;
        if (ynfVar != null && !ynfVar.b.isDone()) {
            ynfVar.c(new zzq("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a))));
        }
        if (this.d || (nqfVar = this.c) == null) {
            return;
        }
        nqfVar.i(null);
    }
}

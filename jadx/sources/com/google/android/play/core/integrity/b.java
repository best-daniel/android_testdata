package com.google.android.play.core.integrity;

import defpackage.oq3;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class b extends bv {
    private String a;
    private long b;
    private ag c;
    private byte d;

    @Override // com.google.android.play.core.integrity.bv
    public final bv a(ag agVar) {
        this.c = agVar;
        return this;
    }

    @Override // com.google.android.play.core.integrity.bv
    public final bv b(long j) {
        this.b = j;
        this.d = (byte) 1;
        return this;
    }

    @Override // com.google.android.play.core.integrity.bv
    public final bv c(String str) {
        if (str != null) {
            this.a = str;
            return this;
        }
        s16.u("Null token");
        return null;
    }

    @Override // com.google.android.play.core.integrity.bv
    public final bw d() {
        String str;
        ag agVar;
        if (this.d == 1 && (str = this.a) != null && (agVar = this.c) != null) {
            return new bw(str, this.b, agVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" token");
        }
        if (this.d == 0) {
            sb.append(" requestTokenSessionId");
        }
        if (this.c == null) {
            sb.append(" integrityDialogWrapper");
        }
        oq3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }
}

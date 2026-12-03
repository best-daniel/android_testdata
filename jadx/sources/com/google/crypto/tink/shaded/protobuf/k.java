package com.google.crypto.tink.shaded.protobuf;

import defpackage.cu2;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public abstract l a(Object obj);

    public final boolean b(Object obj, d dVar) throws InvalidProtocolBufferException {
        cu2 cu2Var = dVar.a;
        int i = dVar.b;
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            dVar.v(0);
            ((l) obj).d(i2 << 3, Long.valueOf(cu2Var.E()));
            return true;
        }
        if (i3 == 1) {
            dVar.v(1);
            ((l) obj).d((i2 << 3) | 1, Long.valueOf(cu2Var.B()));
            return true;
        }
        if (i3 == 2) {
            ((l) obj).d((i2 << 3) | 2, dVar.e());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            dVar.v(5);
            ((l) obj).d(5 | (i2 << 3), Integer.valueOf(cu2Var.z()));
            return true;
        }
        l lVarC = l.c();
        int i4 = i2 << 3;
        int i5 = i4 | 4;
        while (dVar.a() != Integer.MAX_VALUE && b(lVarC, dVar)) {
        }
        if (i5 != dVar.b) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
        lVarC.e = false;
        ((l) obj).d(i4 | 3, lVarC);
        return true;
    }
}

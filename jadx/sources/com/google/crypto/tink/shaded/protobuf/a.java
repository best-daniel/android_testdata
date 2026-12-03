package com.google.crypto.tink.shaded.protobuf;

import defpackage.c51;
import defpackage.ed5;
import defpackage.lb8;
import defpackage.ox7;
import defpackage.z41;
import defpackage.zaa;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements ox7 {
    protected int memoizedHashCode;

    public abstract int a(zaa zaaVar);

    public final String c(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract ed5 d();

    public final byte[] e() {
        try {
            int iA = ((f) this).a(null);
            byte[] bArr = new byte[iA];
            e eVar = new e(bArr, iA);
            g(eVar);
            if (iA - eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            lb8.p(c("byte array"), e);
            return null;
        }
    }

    public final z41 f() {
        try {
            int iA = ((f) this).a(null);
            z41 z41Var = c51.b;
            byte[] bArr = new byte[iA];
            e eVar = new e(bArr, iA);
            g(eVar);
            if (iA - eVar.d == 0) {
                return new z41(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            lb8.p(c("ByteString"), e);
            return null;
        }
    }

    public abstract void g(e eVar);
}

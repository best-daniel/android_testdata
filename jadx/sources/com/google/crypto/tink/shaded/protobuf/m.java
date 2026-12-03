package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends k {
    @Override // com.google.crypto.tink.shaded.protobuf.k
    public final l a(Object obj) {
        f fVar = (f) obj;
        l lVar = fVar.unknownFields;
        if (lVar != l.f) {
            return lVar;
        }
        l lVarC = l.c();
        fVar.unknownFields = lVarC;
        return lVarC;
    }
}

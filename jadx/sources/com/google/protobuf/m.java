package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends k {
    @Override // com.google.protobuf.k
    public final l a(Object obj) {
        e eVar = (e) obj;
        l lVar = eVar.unknownFields;
        if (lVar != l.f) {
            return lVar;
        }
        l lVarC = l.c();
        eVar.unknownFields = lVarC;
        return lVarC;
    }
}

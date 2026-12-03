package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class avb implements wwb {
    public final String a;

    public avb(String str) {
        this.a = str;
    }

    @Override // defpackage.wwb
    public final String a() {
        return "acknowledge_handoff_result";
    }

    @Override // defpackage.wwb
    public final Map b() {
        Map mapSingletonMap = Collections.singletonMap("name", new ip6(this.a));
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof avb) && this.a.equals(((avb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return oe9.m("AcknowledgeHandoffResult(name=", this.a, ")");
    }
}

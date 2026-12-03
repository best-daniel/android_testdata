package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fvb implements wwb {
    public final String a;

    public fvb(String str) {
        this.a = str;
    }

    @Override // defpackage.wwb
    public final String a() {
        return "character_say";
    }

    @Override // defpackage.wwb
    public final Map b() {
        Map mapSingletonMap = Collections.singletonMap("text", new ip6(this.a));
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fvb) && this.a.equals(((fvb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return oe9.m("CharacterSay(text=", this.a, ")");
    }
}

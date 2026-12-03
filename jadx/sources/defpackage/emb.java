package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class emb {
    public static final Map e = jq7.g(new lr8("usage.energy_pct", "status.energy_pct"), new lr8("usage.exhausted", "status.energy_exhausted"), new lr8("usage.jelly_count", "status.jelly_count"), new lr8("usage.jelly_checkin_available", "status.jelly_checkin_available"), new lr8("usage.jelly_checkin_amount", "status.jelly_checkin_amount"), new lr8("usage.jelly_notice_kind", "status.jelly_notice_kind"), new lr8("usage.jelly_notice_amount", "status.jelly_notice_amount"), new lr8("usage.level_milestones", "status.level_milestones"), new lr8("usage.next_level_reward_level", "status.next_level_reward_level"), new lr8("usage.next_level_reward_amount", "status.next_level_reward_amount"));
    public static final LinkedHashMap f = e2b.e(new gbb(4));
    public final vq1 a;
    public final cp4 b;
    public final ml6 c;
    public final bm6 d;

    public emb(vq1 vq1Var, cp4 cp4Var, ml6 ml6Var, bm6 bm6Var) {
        vq1Var.getClass();
        cp4Var.getClass();
        ml6Var.getClass();
        bm6Var.getClass();
        this.a = vq1Var;
        this.b = cp4Var;
        this.c = ml6Var;
        this.d = bm6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof emb)) {
            return false;
        }
        emb embVar = (emb) obj;
        return rg6.d(this.a, embVar.a) && rg6.d(this.b, embVar.b) && rg6.d(this.c, embVar.c) && rg6.d(this.d, embVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "StatusHead(characterStatus=" + this.a + ", energy=" + this.b + ", jellyCount=" + this.c + ", jellyRewards=" + this.d + ")";
    }
}

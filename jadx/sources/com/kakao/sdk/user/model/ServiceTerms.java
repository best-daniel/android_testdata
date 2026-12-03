package com.kakao.sdk.user.model;

import defpackage.d17;
import defpackage.ex6;
import defpackage.if3;
import defpackage.kva;
import defpackage.l53;
import defpackage.mic;
import defpackage.nd5;
import defpackage.oe9;
import defpackage.rg6;
import defpackage.tob;
import defpackage.yo9;
import defpackage.zpf;
import java.util.Date;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class ServiceTerms {
    public static final Companion Companion = new Companion();
    private final boolean agreed;
    private final Date agreedAt;
    private final Referer referer;
    private final boolean required;
    private final boolean revocable;
    private final String tag;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return ServiceTerms$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva(with = RefererSerializer.class)
    public static final class Referer {
        private static final /* synthetic */ Referer[] $VALUES;
        private static final ex6 $cachedSerializer$delegate;
        public static final Companion Companion;
        public static final Referer KAPI;
        public static final Referer KAUTH;

        @mic
        public static final Referer UNKNOWN;

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Companion {
            public final KSerializer serializer() {
                return (KSerializer) Referer.$cachedSerializer$delegate.getValue();
            }
        }

        static {
            Referer referer = new Referer("KAUTH", 0);
            KAUTH = referer;
            Referer referer2 = new Referer("KAPI", 1);
            KAPI = referer2;
            Referer referer3 = new Referer("UNKNOWN", 2);
            UNKNOWN = referer3;
            $VALUES = new Referer[]{referer, referer2, referer3};
            Companion = new Companion();
            $cachedSerializer$delegate = tob.c(d17.a, ServiceTerms$Referer$Companion$$cachedSerializer$delegate$1.INSTANCE);
        }

        public static Referer valueOf(String str) {
            return (Referer) Enum.valueOf(Referer.class, str);
        }

        public static Referer[] values() {
            return (Referer[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class RefererSerializer extends nd5 {
        public static final RefererSerializer INSTANCE = new RefererSerializer(Referer.class);
    }

    public /* synthetic */ ServiceTerms(int i, String str, boolean z, boolean z2, boolean z3, Date date, Referer referer) {
        if (63 != (i & 63)) {
            zpf.b(i, 63, ServiceTerms$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.tag = str;
        this.required = z;
        this.agreed = z2;
        this.revocable = z3;
        this.agreedAt = date;
        this.referer = referer;
    }

    public static final void a(ServiceTerms serviceTerms, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        l53Var.q(pluginGeneratedSerialDescriptor, 0, serviceTerms.tag);
        l53Var.p(pluginGeneratedSerialDescriptor, 1, serviceTerms.required);
        l53Var.p(pluginGeneratedSerialDescriptor, 2, serviceTerms.agreed);
        l53Var.p(pluginGeneratedSerialDescriptor, 3, serviceTerms.revocable);
        l53Var.r(pluginGeneratedSerialDescriptor, 4, new if3(yo9.a(Date.class), new KSerializer[0]), serviceTerms.agreedAt);
        l53Var.r(pluginGeneratedSerialDescriptor, 5, RefererSerializer.INSTANCE, serviceTerms.referer);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceTerms)) {
            return false;
        }
        ServiceTerms serviceTerms = (ServiceTerms) obj;
        return rg6.d(this.tag, serviceTerms.tag) && this.required == serviceTerms.required && this.agreed == serviceTerms.agreed && this.revocable == serviceTerms.revocable && rg6.d(this.agreedAt, serviceTerms.agreedAt) && this.referer == serviceTerms.referer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final int hashCode() {
        int iHashCode = this.tag.hashCode() * 31;
        boolean z = this.required;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.agreed;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.revocable;
        int i3 = (i2 + (z3 ? 1 : z3)) * 31;
        Date date = this.agreedAt;
        int iHashCode2 = (i3 + (date == null ? 0 : date.hashCode())) * 31;
        Referer referer = this.referer;
        return iHashCode2 + (referer != null ? referer.hashCode() : 0);
    }

    public final String toString() {
        String str = this.tag;
        boolean z = this.required;
        boolean z2 = this.agreed;
        boolean z3 = this.revocable;
        Date date = this.agreedAt;
        Referer referer = this.referer;
        StringBuilder sb = new StringBuilder("ServiceTerms(tag=");
        sb.append(str);
        sb.append(", required=");
        sb.append(z);
        sb.append(", agreed=");
        oe9.s(sb, z2, ", revocable=", z3, ", agreedAt=");
        sb.append(date);
        sb.append(", referer=");
        sb.append(referer);
        sb.append(")");
        return sb.toString();
    }
}

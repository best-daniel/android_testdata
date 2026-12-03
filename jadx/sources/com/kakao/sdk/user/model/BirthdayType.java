package com.kakao.sdk.user.model;

import defpackage.d17;
import defpackage.ex6;
import defpackage.jva;
import defpackage.kva;
import defpackage.mic;
import defpackage.tob;
import kotlinx.serialization.KSerializer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva(with = BirthdayTypeSerializer.class)
public final class BirthdayType {
    private static final /* synthetic */ BirthdayType[] $VALUES;
    private static final ex6 $cachedSerializer$delegate;
    public static final Companion Companion;

    @jva("LUNAR")
    public static final BirthdayType LUNAR;

    @jva("SOLAR")
    public static final BirthdayType SOLAR;

    @mic
    public static final BirthdayType UNKNOWN;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return (KSerializer) BirthdayType.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        BirthdayType birthdayType = new BirthdayType("SOLAR", 0);
        SOLAR = birthdayType;
        BirthdayType birthdayType2 = new BirthdayType("LUNAR", 1);
        LUNAR = birthdayType2;
        BirthdayType birthdayType3 = new BirthdayType("UNKNOWN", 2);
        UNKNOWN = birthdayType3;
        $VALUES = new BirthdayType[]{birthdayType, birthdayType2, birthdayType3};
        Companion = new Companion();
        $cachedSerializer$delegate = tob.c(d17.a, BirthdayType$Companion$$cachedSerializer$delegate$1.INSTANCE);
    }

    public static BirthdayType valueOf(String str) {
        return (BirthdayType) Enum.valueOf(BirthdayType.class, str);
    }

    public static BirthdayType[] values() {
        return (BirthdayType[]) $VALUES.clone();
    }
}

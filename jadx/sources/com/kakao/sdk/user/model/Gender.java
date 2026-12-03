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
@kva(with = GenderSerializer.class)
public final class Gender {
    private static final /* synthetic */ Gender[] $VALUES;
    private static final ex6 $cachedSerializer$delegate;
    public static final Companion Companion;

    @jva("female")
    public static final Gender FEMALE;

    @jva("male")
    public static final Gender MALE;

    @mic
    public static final Gender UNKNOWN;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return (KSerializer) Gender.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        Gender gender = new Gender("FEMALE", 0);
        FEMALE = gender;
        Gender gender2 = new Gender("MALE", 1);
        MALE = gender2;
        Gender gender3 = new Gender("UNKNOWN", 2);
        UNKNOWN = gender3;
        $VALUES = new Gender[]{gender, gender2, gender3};
        Companion = new Companion();
        $cachedSerializer$delegate = tob.c(d17.a, Gender$Companion$$cachedSerializer$delegate$1.INSTANCE);
    }

    public static Gender valueOf(String str) {
        return (Gender) Enum.valueOf(Gender.class, str);
    }

    public static Gender[] values() {
        return (Gender[]) $VALUES.clone();
    }
}

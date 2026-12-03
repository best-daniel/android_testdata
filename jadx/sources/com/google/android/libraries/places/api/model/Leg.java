package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import java.time.Duration;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Leg implements Parcelable {
    public static Leg c(Duration duration, int i) {
        return new zzff(duration, i);
    }

    public abstract int a();

    public abstract Duration b();
}

package com.google.android.libraries.places.api.model;

import defpackage.s16;
import java.time.Duration;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzaw extends Leg {
    public final Duration a;
    public final int b;

    public zzaw(Duration duration, int i) {
        if (duration == null) {
            s16.u("Null duration");
            throw null;
        }
        this.a = duration;
        this.b = i;
    }

    @Override // com.google.android.libraries.places.api.model.Leg
    public final int a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.Leg
    public final Duration b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Leg)) {
            return false;
        }
        Leg leg = (Leg) obj;
        return this.a.equals(leg.b()) && this.b == leg.a();
    }

    public final int hashCode() {
        return this.b ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        int i = this.b;
        StringBuilder sb = new StringBuilder(length + 30 + String.valueOf(i).length() + 1);
        sb.append("Leg{duration=");
        sb.append(string);
        sb.append(", distanceMeters=");
        sb.append(i);
        sb.append('}');
        return sb.toString();
    }
}

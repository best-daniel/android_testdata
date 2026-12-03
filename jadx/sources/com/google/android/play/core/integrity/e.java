package com.google.android.play.core.integrity;

import android.app.Activity;
import defpackage.ch0;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class e extends IntegrityDialogRequest {
    private final int a;
    private final Activity b;
    private final IntegrityDialogRequest.IntegrityResponse c;

    public /* synthetic */ e(int i, Activity activity, IntegrityDialogRequest.IntegrityResponse integrityResponse, d dVar) {
        this.a = i;
        this.b = activity;
        this.c = integrityResponse;
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest
    public final Activity activity() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityDialogRequest) {
            IntegrityDialogRequest integrityDialogRequest = (IntegrityDialogRequest) obj;
            if (this.a == integrityDialogRequest.typeCode() && this.b.equals(integrityDialogRequest.activity()) && this.c.equals(integrityDialogRequest.integrityResponse())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
        return this.c.hashCode() ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest
    public final IntegrityDialogRequest.IntegrityResponse integrityResponse() {
        return this.c;
    }

    public final String toString() {
        IntegrityDialogRequest.IntegrityResponse integrityResponse = this.c;
        String string = this.b.toString();
        String string2 = integrityResponse.toString();
        StringBuilder sb = new StringBuilder("IntegrityDialogRequest{typeCode=");
        sb.append(this.a);
        sb.append(", activity=");
        sb.append(string);
        sb.append(", integrityResponse=");
        return ch0.l(sb, string2, "}");
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest
    public final int typeCode() {
        return this.a;
    }
}

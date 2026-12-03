package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fl8 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;

    public fl8(x23 x23Var) {
        this.a = (String) x23Var.a;
        this.b = (String) x23Var.b;
        this.c = (String) x23Var.c;
        this.d = (String) x23Var.d;
        this.e = (ArrayList) x23Var.e;
        this.f = (ArrayList) x23Var.f;
        this.g = (ArrayList) x23Var.g;
    }

    public final String toString() {
        return "OpenIdDiscoveryDocument{issuer='" + this.a + "', authorizationEndpoint='" + this.b + "', tokenEndpoint='" + this.c + "', jwksUri='" + this.d + "', responseTypesSupported=" + this.e + ", subjectTypesSupported=" + this.f + ", idTokenSigningAlgValuesSupported=" + this.g + '}';
    }
}

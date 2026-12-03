package defpackage;

import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hsf extends kf3 {
    public Place a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ssf c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hsf(ssf ssfVar, kf3 kf3Var) {
        super(kf3Var);
        this.c = ssfVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.b(null, this);
    }
}

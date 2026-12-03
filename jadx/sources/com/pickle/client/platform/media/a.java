package com.pickle.client.platform.media;

import defpackage.bb5;
import defpackage.db5;
import defpackage.eb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kpc;
import defpackage.sb0;
import defpackage.utb;
import defpackage.vb0;
import defpackage.xh3;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends utb implements bb5 {
    public final /* synthetic */ eb5 A1;
    public final /* synthetic */ boolean B1;
    public final /* synthetic */ db5 X;
    public final /* synthetic */ kpc Y;
    public final /* synthetic */ sb0 Z;
    public File a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ vb0 d;
    public final /* synthetic */ File e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String y1;
    public final /* synthetic */ File z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(vb0 vb0Var, File file, boolean z, boolean z2, db5 db5Var, kpc kpcVar, sb0 sb0Var, String str, File file2, eb5 eb5Var, boolean z3, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = vb0Var;
        this.e = file;
        this.f = z;
        this.g = z2;
        this.X = db5Var;
        this.Y = kpcVar;
        this.Z = sb0Var;
        this.y1 = str;
        this.z1 = file2;
        this.A1 = eb5Var;
        this.B1 = z3;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        a aVar = new a(this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, this.z1, this.A1, this.B1, jf3Var);
        aVar.c = obj;
        return aVar;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 7221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.platform.media.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

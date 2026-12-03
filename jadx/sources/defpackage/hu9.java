package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hu9 implements rq6 {
    public static final s61 j = new s61(50, 4);
    public final wx6 b;
    public final rq6 c;
    public final rq6 d;
    public final int e;
    public final int f;
    public final Class g;
    public final tm8 h;
    public final lcc i;

    public hu9(wx6 wx6Var, rq6 rq6Var, rq6 rq6Var2, int i, int i2, lcc lccVar, Class cls, tm8 tm8Var) {
        this.b = wx6Var;
        this.c = rq6Var;
        this.d = rq6Var2;
        this.e = i;
        this.f = i2;
        this.i = lccVar;
        this.g = cls;
        this.h = tm8Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.rq6
    public final void b(MessageDigest messageDigest) {
        Object objG;
        wx6 wx6Var = this.b;
        synchronized (wx6Var) {
            bm7 bm7Var = (bm7) wx6Var.d;
            p59 p59VarA0 = (p59) ((ArrayDeque) bm7Var.a).poll();
            if (p59VarA0 == null) {
                p59VarA0 = bm7Var.A0();
            }
            am7 am7Var = (am7) p59VarA0;
            am7Var.b = 8;
            am7Var.c = byte[].class;
            objG = wx6Var.g(am7Var, byte[].class);
        }
        byte[] bArr = (byte[]) objG;
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.b(messageDigest);
        this.c.b(messageDigest);
        messageDigest.update(bArr);
        lcc lccVar = this.i;
        if (lccVar != null) {
            lccVar.b(messageDigest);
        }
        this.h.b(messageDigest);
        s61 s61Var = j;
        Class cls = this.g;
        byte[] bytes = (byte[]) s61Var.b(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(rq6.a);
            s61Var.h(cls, bytes);
        }
        messageDigest.update(bytes);
        this.b.i(bArr);
    }

    @Override // defpackage.rq6
    public final boolean equals(Object obj) {
        if (obj instanceof hu9) {
            hu9 hu9Var = (hu9) obj;
            if (this.f == hu9Var.f && this.e == hu9Var.e && imc.f(this.i, hu9Var.i) && this.g.equals(hu9Var.g) && this.c.equals(hu9Var.c) && this.d.equals(hu9Var.d) && this.h.equals(hu9Var.h)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.rq6
    public final int hashCode() {
        int iHashCode = ((((this.d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.e) * 31) + this.f;
        lcc lccVar = this.i;
        if (lccVar != null) {
            iHashCode = (iHashCode * 31) + lccVar.hashCode();
        }
        int iHashCode2 = this.g.hashCode();
        return this.h.b.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }
}

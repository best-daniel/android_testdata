package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h1c {
    public final su a;
    public su b;
    public boolean c = false;
    public p48 d = null;

    public h1c(su suVar, su suVar2) {
        this.a = suVar;
        this.b = suVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1c)) {
            return false;
        }
        h1c h1cVar = (h1c) obj;
        return rg6.d(this.a, h1cVar.a) && rg6.d(this.b, h1cVar.b) && this.c == h1cVar.c && rg6.d(this.d, h1cVar.d);
    }

    public final int hashCode() {
        int i = ksb.i((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        p48 p48Var = this.d;
        return i + (p48Var == null ? 0 : p48Var.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) this.b) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ')';
    }
}

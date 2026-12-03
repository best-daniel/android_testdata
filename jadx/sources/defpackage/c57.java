package defpackage;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c57 implements Iterator {
    public int b;
    public Map.Entry c;
    public final /* synthetic */ AbstractMap e;
    public final /* synthetic */ int a = 0;
    public Map.Entry d = null;

    public c57(i57 i57Var) {
        this.e = i57Var;
        this.c = i57Var.f.d;
        this.b = i57Var.e;
    }

    public d57 a() {
        d57 d57Var = (d57) this.c;
        e57 e57Var = (e57) this.e;
        if (d57Var == e57Var.c) {
            g8a.t();
            return null;
        }
        if (e57Var.e != this.b) {
            oq3.e();
            return null;
        }
        this.c = d57Var.d;
        this.d = d57Var;
        return d57Var;
    }

    public h57 b() {
        h57 h57Var = (h57) this.c;
        i57 i57Var = (i57) this.e;
        if (h57Var == i57Var.f) {
            g8a.t();
            return null;
        }
        if (i57Var.e != this.b) {
            oq3.e();
            return null;
        }
        this.c = h57Var.d;
        this.d = h57Var;
        return h57Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a;
        AbstractMap abstractMap = this.e;
        switch (i) {
            case 0:
                return ((d57) this.c) != ((e57) abstractMap).c;
            default:
                return ((h57) this.c) != ((i57) abstractMap).f;
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.a) {
            case 0:
                return a();
            default:
                return b();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.a;
        AbstractMap abstractMap = this.e;
        switch (i) {
            case 0:
                e57 e57Var = (e57) abstractMap;
                d57 d57Var = (d57) this.d;
                if (d57Var == null) {
                    g8a.p();
                } else {
                    e57Var.c(d57Var, true);
                    this.d = null;
                    this.b = e57Var.e;
                }
                break;
            default:
                i57 i57Var = (i57) abstractMap;
                h57 h57Var = (h57) this.d;
                if (h57Var == null) {
                    g8a.p();
                } else {
                    i57Var.c(h57Var, true);
                    this.d = null;
                    this.b = i57Var.e;
                }
                break;
        }
    }

    public c57(e57 e57Var) {
        this.e = e57Var;
        this.c = e57Var.c.d;
        this.b = e57Var.e;
    }
}

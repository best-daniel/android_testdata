package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d55 {
    public static final d55 b = new d55();
    public static final d55 c = new d55();
    public static final d55 d = new d55();
    public final d78 a = new d78(new f55[16]);

    public final boolean a() {
        if (this == b) {
            oq3.j("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        if (this == c) {
            oq3.j("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return false;
        }
        d78 d78Var = this.a;
        int i = d78Var.c;
        if (i == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        Object[] objArr = d78Var.a;
        boolean z = false;
        for (int i2 = 0; i2 < i; i2++) {
            r14 r14Var = (f55) objArr[i2];
            if (!((t08) r14Var).a.B1) {
                o86.b("visitChildren called on an unattached node");
            }
            d78 d78Var2 = new d78(new t08[16]);
            t08 t08Var = ((t08) r14Var).a;
            t08 t08Var2 = t08Var.f;
            if (t08Var2 == null) {
                anf.c(d78Var2, t08Var);
            } else {
                d78Var2.b(t08Var2);
            }
            while (true) {
                int i3 = d78Var2.c;
                if (i3 == 0) {
                    break;
                }
                t08 t08VarF = (t08) d78Var2.l(i3 - 1);
                if ((t08VarF.d & 1024) == 0) {
                    anf.c(d78Var2, t08VarF);
                } else {
                    while (t08VarF != null) {
                        if ((t08VarF.c & 1024) != 0) {
                            d78 d78Var3 = null;
                            while (t08VarF != null) {
                                if (t08VarF instanceof l55) {
                                    if (((l55) t08VarF).h1(7)) {
                                        z = true;
                                        break;
                                    }
                                } else if ((t08VarF.c & 1024) != 0 && (t08VarF instanceof u14)) {
                                    int i4 = 0;
                                    for (t08 t08Var3 = ((u14) t08VarF).D1; t08Var3 != null; t08Var3 = t08Var3.f) {
                                        if ((t08Var3.c & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                t08VarF = t08Var3;
                                            } else {
                                                if (d78Var3 == null) {
                                                    d78Var3 = new d78(new t08[16]);
                                                }
                                                if (t08VarF != null) {
                                                    d78Var3.b(t08VarF);
                                                    t08VarF = null;
                                                }
                                                d78Var3.b(t08Var3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                t08VarF = anf.f(d78Var3);
                            }
                            break;
                        }
                        t08VarF = t08VarF.f;
                    }
                }
            }
        }
        return z;
    }
}

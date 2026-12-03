package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d60 implements k08 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public d60(Context context, r74 r74Var) {
        this.a = 1;
        this.b = context.getApplicationContext();
        this.c = r74Var;
    }

    @Override // defpackage.k08
    public final j08 a(Object obj, int i, int i2, tm8 tm8Var) {
        j08 j08VarA;
        Uri uri;
        int i3 = this.a;
        j08 j08VarA2 = null;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (i3) {
            case 0:
                Uri uri2 = (Uri) obj;
                return new j08(new zg8(uri2), ((b60) obj3).a((AssetManager) obj2, uri2.toString().substring(22)));
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) tm8Var.c(ku9.b);
                return new j08(new zg8(num), new q74(theme, theme != null ? theme.getResources() : ((Context) obj2).getResources(), (r74) obj3, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                rq6 rq6Var = null;
                for (int i4 = 0; i4 < size; i4++) {
                    k08 k08Var = (k08) arrayList.get(i4);
                    if (k08Var.b(obj) && (j08VarA = k08Var.a(obj, i, i2, tm8Var)) != null) {
                        rq6Var = j08VarA.a;
                        arrayList2.add(j08VarA.c);
                    }
                }
                if (arrayList2.isEmpty() || rq6Var == null) {
                    return null;
                }
                return new j08(rq6Var, new k48(arrayList2, (zr2) obj3));
            case 3:
                Integer num2 = (Integer) obj;
                Resources resources = (Resources) obj3;
                try {
                    uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + '/' + resources.getResourceTypeName(num2.intValue()) + '/' + resources.getResourceEntryName(num2.intValue()));
                    break;
                } catch (Resources.NotFoundException e) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        Log.w("ResourceLoader", "Received invalid resource id: " + num2, e);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((k08) obj2).a(uri, i, i2, tm8Var);
            default:
                Uri uri3 = (Uri) obj;
                k08 k08Var2 = (k08) obj3;
                List<String> pathSegments = uri3.getPathSegments();
                if (pathSegments.size() == 1) {
                    try {
                        int i5 = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (i5 != 0) {
                            j08VarA2 = k08Var2.a(Integer.valueOf(i5), i, i2, tm8Var);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return j08VarA2;
                    } catch (NumberFormatException e2) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return j08VarA2;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e2);
                        return j08VarA2;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                Context context = (Context) obj2;
                int identifier = context.getResources().getIdentifier(pathSegments2.get(1), pathSegments2.get(0), context.getPackageName());
                if (identifier != 0) {
                    return k08Var2.a(Integer.valueOf(identifier), i, i2, tm8Var);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
    }

    @Override // defpackage.k08
    public final boolean b(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                return true;
            case 2:
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    if (((k08) obj3).b(obj)) {
                        return true;
                    }
                }
                return false;
            case 3:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) obj2).getPackageName().equals(uri2.getAuthority());
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.b).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public d60(Resources resources, k08 k08Var) {
        this.a = 3;
        this.c = resources;
        this.b = k08Var;
    }

    public /* synthetic */ d60(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public d60(Context context, k08 k08Var) {
        this.a = 4;
        this.b = context.getApplicationContext();
        this.c = k08Var;
    }
}

/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsnet.downloader.util.DocumentsUtils$DocumentsPermissionTransActivityImpl;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.downloader.util.e;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import k1.a;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

public final class DocumentsUtils {
    public static final DocumentsUtils a;
    private static final String b;
    private static final List c;
    private static Function1 d;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        b = DocumentsUtils.class.getSimpleName();
        c = arrayList = new ArrayList();
    }

    private DocumentsUtils() {
    }

    public static /* synthetic */ Unit a(Function1 function1, Uri uri) {
        return DocumentsUtils.l(function1, uri);
    }

    public static final /* synthetic */ Function1 b() {
        return d;
    }

    private final String f(File file, Context stringArray) {
        stringArray = this.g();
        int n8 = stringArray.length;
        for (int i8 = 0; i8 < n8; ++i8) {
            String string2;
            String string3;
            try {
                string3 = file.getCanonicalPath();
                string2 = "getCanonicalPath(...)";
            }
            catch (IOException iOException) {}
            Intrinsics.g(string3, string2);
            string2 = stringArray[i8];
            int n9 = 2;
            boolean bl = StringsKt.W(string3, string2, false, n9, null);
            if (!bl) continue;
            return stringArray[i8];
            break;
        }
        return null;
    }

    private final String[] g() {
        Object object;
        Object object2 = c;
        int n8 = object2.size();
        if (n8 > 0) {
            object2 = (Collection)object2;
            String[] stringArray = new String[]{};
            return object2.toArray(stringArray);
        }
        object2 = DownloadSDCardUtil.a.b().iterator();
        while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
            object = (String[])object2.next();
            List list2 = c;
            object = object.b();
            list2.add(object);
        }
        object2 = c;
        object = new String[]{};
        return object2.toArray((T[])object);
    }

    private static final Unit l(Function1 function1, Uri uri) {
        function1.invoke(uri);
        d = null;
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean c(File file) {
        boolean bl;
        boolean bl2;
        block7: {
            block8: {
                String string2 = "file";
                Intrinsics.h(file, string2);
                bl2 = file.exists();
                bl = true;
                float f9 = Float.MIN_VALUE;
                boolean bl3 = false;
                if (bl2 && (bl2 = file.canWrite())) {
                    bl2 = bl;
                } else {
                    bl2 = false;
                    string2 = null;
                }
                if (bl2) return bl2;
                boolean bl4 = file.exists();
                if (bl4) return bl2;
                try {
                    bl2 = file.isDirectory();
                    if (bl2) break block7;
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                    return bl2;
                }
                try {}
                catch (Throwable throwable) {}
                break block8;
                return bl3;
            }
            bl2 = file.createNewFile();
            if (!bl2) return false;
            boolean bl5 = file.delete();
            if (!bl5) return false;
            return bl;
        }
        bl2 = file.mkdirs();
        if (!bl2) return false;
        boolean bl6 = file.delete();
        if (!bl6) return false;
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final boolean d(Context object, String object2) {
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "rootPath");
        Object object3 = new File((String)object2);
        boolean bl = ((File)object3).canWrite();
        boolean bl2 = false;
        if (bl) return bl2;
        bl = this.j((File)object3, (Context)object);
        boolean bl3 = true;
        if (bl) {
            if ((object = this.e((File)object3, bl3, (Context)object)) == null) return bl3;
            boolean bl4 = ((a)object).a();
            if (bl4) return bl2;
            return bl3;
        } else {
            String string2;
            object3 = com.transsion.baselib.report.launch.b.a.b();
            object2 = ((MMKV)object3).getString((String)object2, string2 = "");
            if (object2 == null) return bl3;
            int n8 = object2.length();
            if (n8 == 0) return bl3;
            if ((object = k1.a.h((Context)object, (Uri)(object2 = Uri.parse((String)object2)))) == null) return bl3;
            boolean bl5 = ((a)object).a();
            if (bl5) return bl2;
        }
        return bl3;
    }

    /*
     * Loose catch block
     */
    public final a e(File object, boolean bl, Context object2) {
        int n8;
        int n9;
        int n10;
        Object object3;
        CharSequence charSequence;
        int n11;
        int n12;
        Object object4;
        int n13;
        String[] stringArray;
        block27: {
            block26: {
                Intrinsics.h(object, "file");
                Intrinsics.h(object2, "context");
                stringArray = this.f((File)object, (Context)object2);
                n13 = 0;
                object4 = null;
                if (stringArray == null) {
                    return null;
                }
                n12 = 1;
                n11 = 0;
                object = object.getCanonicalPath();
                charSequence = new StringBuilder();
                object3 = "getDocumentFile, fullPath = ";
                ((StringBuilder)charSequence).append((String)object3);
                ((StringBuilder)charSequence).append((String)object);
                object3 = ", baseFolder = ";
                ((StringBuilder)charSequence).append((String)object3);
                ((StringBuilder)charSequence).append((String)stringArray);
                n10 = Intrinsics.c(stringArray, object);
                if (n10 != 0) break block26;
                Intrinsics.e(object);
                n10 = stringArray.length() + n12;
                object = object.substring(n10);
                charSequence = "substring(...)";
                try {
                    Intrinsics.g(object, (String)charSequence);
                    n10 = 0;
                    charSequence = null;
                    break block27;
                }
                catch (Exception exception) {}
            }
            object = null;
            n10 = n12;
        }
        object3 = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "";
        stringArray = ((MMKV)object3).getString((String)stringArray, string2);
        if (stringArray != null && (n9 = stringArray.length()) > 0) {
            stringArray = Uri.parse((String)stringArray);
        } else {
            n8 = 0;
            stringArray = null;
        }
        if (stringArray == null) {
            return null;
        }
        object2 = k1.a.h((Context)object2, (Uri)stringArray);
        if (n10 != 0) {
            object = new StringBuilder();
            object.append("originalDirectory, treeUri = ");
            object.append(stringArray);
            return object2;
        }
        Intrinsics.e(object);
        object4 = "/";
        stringArray = new Regex((String)object4);
        object = stringArray.split((CharSequence)object, 0);
        n8 = object.isEmpty();
        if (n8 == 0) {
            n8 = object.size();
            stringArray = object.listIterator(n8);
            while ((n13 = stringArray.hasPrevious()) != 0) {
                object4 = (String)stringArray.previous();
                n13 = object4.length();
                if (n13 == 0) continue;
                object = (Iterable)object;
                n8 = stringArray.nextIndex() + n12;
                object = CollectionsKt.K0((Iterable)object, n8);
                break;
            }
        } else {
            object = CollectionsKt.l();
        }
        object = (Collection)object;
        stringArray = new String[]{};
        object = object.toArray(stringArray);
        n8 = ((String[])object).length;
        while (n11 < n8) {
            object4 = object[n11];
            charSequence = new StringBuilder();
            object3 = "----- = ";
            ((StringBuilder)charSequence).append((String)object3);
            ((StringBuilder)charSequence).append((String)object4);
            Intrinsics.e(object2);
            object4 = object[n11];
            object4 = ((a)object2).f((String)object4);
            if (object4 == null) {
                n13 = ((String[])object).length - n12;
                if (n11 >= n13 && !bl) {
                    object4 = object[n11];
                    charSequence = new StringBuilder();
                    object3 = "createFile DES = ";
                    ((StringBuilder)charSequence).append((String)object3);
                    ((StringBuilder)charSequence).append((String)object4);
                    object4 = "video";
                    charSequence = object[n11];
                    object2 = ((a)object2).c((String)object4, (String)charSequence);
                } else {
                    object4 = object[n11];
                    charSequence = new StringBuilder();
                    object3 = "createDirector DES = ";
                    ((StringBuilder)charSequence).append((String)object3);
                    ((StringBuilder)charSequence).append((String)object4);
                    object4 = object[n11];
                    object2 = ((a)object2).b((String)object4);
                }
            } else {
                object2 = object4;
            }
            ++n11;
        }
        return object2;
        catch (IOException iOException) {
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final InputStream h(Context object, File object2) {
        Intrinsics.h(object, "context");
        String string2 = "destFile";
        Intrinsics.h(object2, string2);
        try {
            boolean bl = this.c((File)object2);
            if (bl) return new FileInputStream((File)object2);
            bl = this.j((File)object2, (Context)object);
            if (!bl) return new FileInputStream((File)object2);
            bl = false;
            string2 = null;
            if ((object2 = this.e((File)object2, false, (Context)object)) == null) return null;
            bl = ((a)object2).a();
            if (!bl) return null;
            object = ((Context)object).getContentResolver();
            object2 = ((a)object2).j();
            return ((ContentResolver)object).openInputStream((Uri)object2);
        }
        catch (FileNotFoundException fileNotFoundException) {}
        fileNotFoundException.printStackTrace();
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final OutputStream i(Context object, File object2, Function1 function1) {
        FileNotFoundException fileNotFoundException2;
        block3: {
            block2: {
                Intrinsics.h(object, "context");
                Object object3 = "destFile";
                Intrinsics.h(object2, (String)object3);
                try {
                    boolean bl = this.c((File)object2);
                    if (bl) return new FileOutputStream((File)object2);
                    bl = this.j((File)object2, (Context)object);
                    if (!bl) return new FileOutputStream((File)object2);
                    bl = false;
                    object3 = null;
                    if ((object2 = this.e((File)object2, false, (Context)object)) == null) return null;
                    bl = ((a)object2).a();
                    if (!bl) return null;
                    object3 = ((a)object2).j();
                    CharSequence charSequence = new StringBuilder();
                    String string2 = "getOutputStream, file.uri = ";
                    charSequence.append(string2);
                    charSequence.append(object3);
                    if (function1 == null) break block2;
                    object3 = ((a)object2).j();
                    object3 = ((Uri)object3).toString();
                    charSequence = "toString(...)";
                    Intrinsics.g(object3, (String)charSequence);
                    function1.invoke(object3);
                }
                catch (FileNotFoundException fileNotFoundException2) {
                    break block3;
                }
            }
            object = ((Context)object).getContentResolver();
            object2 = ((a)object2).j();
            return ((ContentResolver)object).openOutputStream((Uri)object2);
        }
        fileNotFoundException2.printStackTrace();
        return null;
    }

    public final boolean j(File object, Context context) {
        boolean bl;
        Intrinsics.h(object, "file");
        String string2 = "c";
        Intrinsics.h(context, string2);
        object = this.f((File)object, context);
        if (object != null) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final void k(String string2, Function1 function1) {
        Intrinsics.h(string2, "rootPath");
        Intrinsics.h(function1, "callback");
        e e9 = new e(function1);
        d = e9;
        DocumentsUtils$DocumentsPermissionTransActivityImpl.Companion.c(string2);
    }

    public final boolean m(Context object, String string2, Uri object2) {
        boolean bl;
        Intrinsics.h(string2, "rootPath");
        CharSequence charSequence = "uri";
        Intrinsics.h(object2, (String)charSequence);
        Intrinsics.e(object);
        object = k1.a.h((Context)object, (Uri)object2);
        if (object != null && (bl = ((a)object).a())) {
            object = b;
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("saveTreeUri: rootPath = ");
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append("\uff0c uri = ");
            ((StringBuilder)charSequence).append(object2);
            charSequence = ((StringBuilder)charSequence).toString();
            Log.e((String)object, (String)charSequence);
            object = com.transsion.baselib.report.launch.b.a.b();
            object2 = ((Uri)object2).toString();
            ((MMKV)object).putString(string2, (String)object2);
            return true;
        }
        object = b;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("no write permission: ");
        ((StringBuilder)object2).append(string2);
        string2 = ((StringBuilder)object2).toString();
        Log.e((String)object, string2);
        return false;
    }
}


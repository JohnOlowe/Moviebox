/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import com.tencent.mmkv.MMKV;
import com.transsion.player.longvideo.helper.w$a;
import com.transsion.player.longvideo.member.k;
import go.a;
import go.b;
import go.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;

public final class w {
    public static final w$a b;
    private String a = "";

    static {
        w$a w$a;
        b = w$a = new w$a(null);
    }

    private final boolean b(c object, String object2) {
        int n8;
        int n9;
        object2 = StringsKt.v((String)object2);
        boolean bl = false;
        if (object2 != null) {
            n9 = (Integer)object2;
        } else {
            n9 = 0;
            object2 = null;
        }
        object = StringsKt.v(((c)object).e());
        if (object != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 > 0 && n9 > 0 && n8 > n9) {
            bl = true;
        }
        return bl;
    }

    private final Object c(a object, Continuation object2) {
        int n8;
        Iterator iterator;
        Object object3;
        object = ((a)object).j();
        boolean bl = object.isEmpty();
        String string2 = null;
        if (bl) {
            return null;
        }
        object2 = this.a;
        int n9 = object2.length();
        if (n9 == 0) {
            object2 = com.transsion.baselib.report.launch.b.a.b();
            object3 = "key_stream_resolution";
            iterator = "";
            if ((object2 = ((MMKV)object2).getString((String)object3, (String)((Object)iterator))) == null) {
                object2 = iterator;
            }
            this.a = object2;
        }
        object3 = lg.a.a;
        iterator = this.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("getMp4DefaultPlayBean, savedResolution\uff1a ");
        ((StringBuilder)object4).append((String)((Object)iterator));
        object4 = ((StringBuilder)object4).toString();
        int n10 = 4;
        boolean bl2 = false;
        c c9 = null;
        a$a.f((a$a)object3, "LongVodPlayerView", (String)object4, false, n10, null);
        object3 = object;
        object3 = (Iterable)object;
        iterator = object3.iterator();
        boolean bl3 = false;
        object4 = null;
        while (bl2 = iterator.hasNext()) {
            c9 = (c)iterator.next();
            n10 = c9.j() ? 1 : 0;
            if (n10 != 0) continue;
            object4 = c9;
        }
        if (object4 != null) {
            return object4;
        }
        int n11 = object2.length();
        if (n11 == 0) {
            iterator = object3.iterator();
            bl = iterator.hasNext();
            if (!bl) {
                bl = false;
                object2 = null;
            } else {
                object2 = iterator.next();
                n9 = iterator.hasNext() ? 1 : 0;
                if (n9 != 0) {
                    object3 = object2;
                    object3 = StringsKt.v(((c)object2).e());
                    bl2 = false;
                    c9 = null;
                    if (object3 != null) {
                        n9 = (Integer)object3;
                    } else {
                        n9 = 0;
                        object3 = null;
                    }
                    do {
                        Object object5 = object4 = iterator.next();
                        object5 = StringsKt.v(((c)object4).e());
                        if (object5 != null) {
                            n10 = (Integer)object5;
                        } else {
                            n10 = 0;
                            object5 = null;
                        }
                        if (n9 >= n10) continue;
                        object2 = object4;
                        n9 = n10;
                    } while (bl3 = iterator.hasNext());
                }
            }
        } else {
            iterator = object3.iterator();
            while (bl2 = iterator.hasNext()) {
                c9 = (c)iterator.next();
                String string3 = c9.e();
                n10 = Intrinsics.c(string3, object2) ? 1 : 0;
                if (n10 == 0) continue;
                object4 = c9;
            }
            if (object4 == null) {
                block23: {
                    object3 = object3.iterator();
                    while ((n11 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                        iterator = object3.next();
                        object4 = iterator;
                        object4 = (c)((Object)iterator);
                        bl3 = this.b((c)object4, (String)object2);
                        if (!bl3) continue;
                        break block23;
                    }
                    n11 = 0;
                    iterator = null;
                }
                object2 = iterator;
                object2 = (c)((Object)iterator);
            } else {
                object2 = object4;
            }
        }
        if (object2 == null) {
            object2 = CollectionsKt.u0((List)object);
        }
        if ((n8 = (object = this.a).length()) == 0) {
            object = object2;
            object = (c)object2;
            if (object != null) {
                object = ((c)object).e();
                this.f((String)object);
            }
        }
        object3 = lg.a.a;
        object = object2;
        object = (c)object2;
        if (object != null) {
            string2 = ((c)object).e();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("getMp4DefaultPlayBean, bean.resolutions\uff1a ");
        ((StringBuilder)object).append(string2);
        object4 = ((StringBuilder)object).toString();
        a$a.f((a$a)object3, "LongVodPlayerView", (String)object4, false, 4, null);
        return object2;
    }

    public final Object a(a a9, Continuation continuation) {
        Object object = a9.j();
        boolean bl = object.isEmpty();
        if (bl) {
            return null;
        }
        object = (c)CollectionsKt.i0(a9.j());
        k k8 = k.a;
        boolean bl2 = a9.w();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "LongVodResolutionHelper --> getDefaultPlayStream() --> \u662fMP4\u683c\u5f0f = ";
        stringBuilder.append(string2);
        stringBuilder.append(bl2);
        String string3 = stringBuilder.toString();
        k8.a(string3);
        boolean bl3 = a9.w();
        if (bl3) {
            return this.c(a9, continuation);
        }
        return object;
    }

    public final c d(a object, b b9) {
        block1: {
            int n8;
            String string2;
            String string3;
            boolean bl;
            Intrinsics.h(object, "bean");
            Object object2 = "config";
            Intrinsics.h(b9, (String)object2);
            object = ((Iterable)((a)object).j()).iterator();
            do {
                boolean bl2 = object.hasNext();
                bl = false;
                if (!bl2) break block1;
                object2 = (c)object.next();
            } while (!(bl = StringsKt.c0(string3 = b9.d(), string2 = ((c)object2).e(), false, n8 = 2, null)));
            return object2;
        }
        return null;
    }

    public final List e(c c9, List object) {
        boolean bl;
        Intrinsics.h(c9, "playStream");
        Intrinsics.h(object, "mp4Streams");
        ArrayList<b> arrayList = new ArrayList<b>();
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            b b9;
            Object object2 = (c)object.next();
            Object object3 = ((c)object2).e();
            String string2 = c9.e();
            boolean bl2 = Intrinsics.c(object3, string2);
            object2 = ((c)object2).e();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            object2 = "P";
            ((StringBuilder)object3).append((String)object2);
            String string3 = ((StringBuilder)object3).toString();
            int n8 = 4;
            object3 = b9;
            b9 = new b(bl2, string3, null, n8, null);
            arrayList.add(b9);
        }
        return arrayList;
    }

    public final void f(String string2) {
        Intrinsics.h(string2, "resolution");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("save, resolution\uff1a ");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, "LongVodPlayerView", string3, false, 4, null);
        this.a = string2;
        com.transsion.baselib.report.launch.b.a.b().putString("key_stream_resolution", string2);
    }
}


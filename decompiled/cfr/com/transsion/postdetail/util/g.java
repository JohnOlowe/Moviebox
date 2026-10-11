/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.bean.Video;
import dk.a;
import ej.f;
import ej.f$a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class g {
    public static final g a;
    private static boolean b;

    static {
        g g9;
        a = g9 = new g();
    }

    private g() {
    }

    private final void a(PostSubjectItem postSubjectItem) {
        Object object = postSubjectItem.getMedia();
        if (object != null && (object = ((Media)object).getImage()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                String string2 = ((Image)object.next()).getUrl();
                if (string2 == null) continue;
                f$a f$a = f.a;
                int n8 = f$a.c();
                Object object2 = f$a;
                String string3 = string2;
                string3 = f$a.e(f$a, string2, n8, false, true, 4, null);
                a$a a$a = lg.a.a;
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("3----preloadImage:");
                ((StringBuilder)object2).append(string3);
                object2 = ((StringBuilder)object2).toString();
                String[] stringArray = new String[]{object2};
                int n9 = 4;
                String string4 = "PostImage";
                a$a.r(a$a, string4, stringArray, false, n9, null);
                int n10 = f$a.c();
                int n11 = 8;
                object2 = f$a;
                f$a.j(f$a, string3, string2, n10, null, n11, null);
            }
        }
    }

    private final void c(PostSubjectItem postSubjectItem) {
        Object object = postSubjectItem.getMedia();
        if (object != null && (object = ((Media)object).getVideo()) != null && (object = (Video)CollectionsKt.k0((List)object)) != null) {
            String string2;
            int n8;
            int n9;
            Object object2 = ((Video)object).getHeight();
            boolean bl = false;
            String string3 = null;
            if (object2 != null) {
                n9 = (Integer)object2;
            } else {
                n9 = 0;
                object2 = null;
            }
            object = ((Video)object).getWidth();
            if (object != null) {
                n8 = (Integer)object;
            } else {
                n8 = 0;
                object = null;
            }
            if (n9 > n8) {
                bl = true;
            }
            n8 = 280;
            if (bl) {
                dk.a.b(n8);
            } else {
                n9 = 162;
                dk.a.b(n9);
            }
            if (bl) {
                n8 = 218;
            }
            n8 = dk.a.b(n8);
            object2 = postSubjectItem.getMedia();
            if (object2 != null && (object2 = ((Media)object2).getFirstFrame()) != null && (string2 = ((FirstFrame)object2).getUrl()) != null) {
                f$a f$a = f.a;
                object2 = f$a;
                string3 = string2;
                string3 = f$a.e(f$a, string2, n8, false, true, 4, null);
                a$a a$a = lg.a.a;
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("4-----preloadVideoImage:");
                ((StringBuilder)object2).append(string3);
                object2 = ((StringBuilder)object2).toString();
                String[] stringArray = new String[]{object2};
                int n10 = 4;
                String string4 = "PostImage";
                a$a.r(a$a, string4, stringArray, false, n10, null);
                int n11 = 8;
                object2 = f$a;
                f$a.j(f$a, string3, string2, n8, null, n11, null);
            }
        }
    }

    public final void b(List list2) {
        boolean bl;
        Object object = list2;
        Object object2 = "dataList";
        Intrinsics.h(list2, (String)object2);
        object = ((Iterable)list2).iterator();
        while (bl = object.hasNext()) {
            boolean bl2;
            Object object3;
            int n8;
            int n9;
            Object object4;
            Object object5;
            String[] stringArray;
            int n10;
            int n11;
            f$a f$a;
            object2 = (PostSubjectItem)object.next();
            Object object6 = ((PostSubjectItem)object2).getGroup();
            if (object6 != null && (object6 = ((Group)object6).getAvatar()) != null) {
                f$a = f.a;
                n11 = 36;
                n10 = dk.a.b(n11);
                stringArray = null;
                object5 = f$a;
                object4 = object6;
                object4 = f$a.e(f$a, (String)object6, n10, false, true, 4, null);
                a$a a$a = lg.a.a;
                object5 = new StringBuilder();
                ((StringBuilder)object5).append("1--preloadRoomAvatar:");
                ((StringBuilder)object5).append((String)object4);
                object5 = ((StringBuilder)object5).toString();
                String[] stringArray2 = new String[]{object5};
                int n12 = 4;
                String string2 = "PostImage";
                a$a.r(a$a, string2, stringArray2, false, n12, null);
                n9 = dk.a.b(n11);
                n8 = 8;
                object5 = f$a;
                object3 = object6;
                f$a.j(f$a, (String)object4, (String)object6, n9, null, n8, null);
            }
            if ((object6 = ((PostSubjectItem)object2).getUser()) != null && (object6 = ((User)object6).getAvatar()) != null) {
                f$a = f.a;
                n11 = 16;
                n10 = dk.a.b(n11);
                n8 = 4;
                object5 = f$a;
                object4 = object6;
                object5 = f$a.e(f$a, (String)object6, n10, false, true, n8, null);
                object4 = lg.a.a;
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("2---preloadUserAvatar:");
                ((StringBuilder)object3).append((String)object5);
                object5 = ((StringBuilder)object3).toString();
                stringArray = new String[]{object5};
                a$a.r((a$a)object4, "PostImage", stringArray, false, n8, null);
                n10 = dk.a.b(n11);
                stringArray = null;
                object5 = f$a;
                object4 = object6;
                object4 = f$a.e(f$a, (String)object6, n10, false, true, n8, null);
                n9 = dk.a.b(n11);
                n8 = 8;
                object3 = object6;
                f$a.j(f$a, (String)object4, (String)object6, n9, null, n8, null);
            }
            if ((object6 = ((PostSubjectItem)object2).getMedia()) != null) {
                object6 = ((Media)object6).getMediaType();
            } else {
                bl2 = false;
                object6 = null;
            }
            object5 = MediaType.IMAGE.getValue();
            boolean bl3 = Intrinsics.c(object6, object5);
            if (bl3) {
                object6 = a;
                super.a((PostSubjectItem)object2);
                continue;
            }
            object5 = MediaType.VIDEO.getValue();
            bl2 = Intrinsics.c(object6, object5);
            if (!bl2) continue;
            object6 = a;
            super.c((PostSubjectItem)object2);
        }
    }

    public final void d(boolean bl) {
        b = bl;
    }
}


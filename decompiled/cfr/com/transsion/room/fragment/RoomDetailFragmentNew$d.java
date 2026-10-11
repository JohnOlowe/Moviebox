/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.transsion.baseui.util.c;
import com.transsion.room.fragment.RoomDetailFragmentNew;
import com.transsion.room.viewmodel.RoomDetailViewModel;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.a;
import com.transsion.share.share.a$a;
import kotlin.jvm.internal.Intrinsics;

public final class RoomDetailFragmentNew$d
implements a {
    final /* synthetic */ RoomDetailFragmentNew a;

    RoomDetailFragmentNew$d(RoomDetailFragmentNew roomDetailFragmentNew) {
        this.a = roomDetailFragmentNew;
    }

    public void a(String string2, PostType postType) {
        Intrinsics.h(string2, "id");
    }

    public void b(String string2) {
        a$a.b(this, string2);
    }

    public void c(String string2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "url");
        Intrinsics.h(string3, "fileName");
        Intrinsics.h(string4, "fileSize");
        Intrinsics.h(string5, "fileImage");
    }

    public void d(String object) {
        Object object2 = "id";
        Intrinsics.h(object, (String)object2);
        object = c.a;
        int n8 = 2;
        long l8 = 2000L;
        boolean bl = ((c)object).a(n8, l8);
        if (bl) {
            return;
        }
        object = RoomDetailFragmentNew.O0(this.a);
        if (object != null) {
            object2 = this.a.p0();
            ((RoomDetailViewModel)object2).x((String)object);
        }
    }

    public void e(String string2) {
        a$a.c(this, string2);
    }
}


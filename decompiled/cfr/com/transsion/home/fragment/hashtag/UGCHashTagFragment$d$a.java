/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import com.transsion.home.fragment.hashtag.HashTagPageFragment$b;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment;
import com.transsion.home.hashtag.model.HashTagTab;
import hj.b;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class UGCHashTagFragment$d$a
implements HashTagPageFragment$b {
    final /* synthetic */ List a;
    final /* synthetic */ UGCHashTagFragment b;

    UGCHashTagFragment$d$a(List list2, UGCHashTagFragment uGCHashTagFragment) {
        this.a = list2;
        this.b = uGCHashTagFragment;
    }

    public void a(String object, Long object2, String object3) {
        boolean bl;
        Intrinsics.h(object, "tabId");
        Object object4 = this.a;
        String string2 = null;
        object4 = (HashTagTab)CollectionsKt.l0((List)object4, 0);
        if (object4 != null) {
            object4 = ((HashTagTab)object4).getId();
        } else {
            bl = false;
            object4 = null;
        }
        boolean bl2 = Intrinsics.c(object, object4);
        if (!bl2) {
            return;
        }
        object = this.b;
        bl2 = UGCHashTagFragment.c0((UGCHashTagFragment)object);
        if (bl2) {
            return;
        }
        object = this.b;
        bl = true;
        UGCHashTagFragment.g0((UGCHashTagFragment)object, bl);
        object = this.b.getLogViewConfig();
        if (object != null) {
            ((b)object).k(bl);
        }
        if ((object = this.b.getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
            object4 = "";
            if (object2 == null || (object2 = ((Long)object2).toString()) == null) {
                object2 = object4;
            }
            string2 = "load_duration";
            ((HashMap)object).put(string2, object2);
            if (object3 == null) {
                object3 = object4;
            }
            object2 = "ops";
            ((HashMap)object).put(object2, object3);
        }
    }
}


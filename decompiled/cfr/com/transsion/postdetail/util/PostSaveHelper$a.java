/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.R$string;
import com.transsion.postdetail.util.PostSaveHelper;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import uh.b;
import uh.b$a;

public final class PostSaveHelper$a
implements RequestListener {
    final /* synthetic */ Ref$IntRef a;
    final /* synthetic */ Image b;
    final /* synthetic */ Ref$ObjectRef c;

    PostSaveHelper$a(Ref$IntRef ref$IntRef, Image image, Ref$ObjectRef ref$ObjectRef) {
        this.a = ref$IntRef;
        this.b = image;
        this.c = ref$ObjectRef;
    }

    public boolean a(File file, Object object, Target object2, DataSource dataSource, boolean n8) {
        Intrinsics.h(file, "resource");
        Intrinsics.h(object, "model");
        Intrinsics.h(object2, "target");
        Intrinsics.h((Object)dataSource, "dataSource");
        object = this.a;
        int n9 = ((Ref$IntRef)object).element;
        int n10 = 1;
        ((Ref$IntRef)object).element = n9 += n10;
        object = PostSaveHelper.a;
        object2 = this.b.getUrl();
        Ref$IntRef ref$IntRef = this.a;
        n8 = ref$IntRef.element;
        List list2 = (List)this.c.element;
        int n11 = list2.size();
        if (n8 != n11) {
            n10 = 0;
            dataSource = null;
        }
        PostSaveHelper.a((PostSaveHelper)object, file, (String)object2, n10 != 0);
        return false;
    }

    public boolean onLoadFailed(GlideException object, Object object2, Target target, boolean bl) {
        Intrinsics.h(target, "target");
        object = uh.b.a;
        int n8 = R$string.download_failed;
        ((b$a)object).d(n8);
        return false;
    }
}


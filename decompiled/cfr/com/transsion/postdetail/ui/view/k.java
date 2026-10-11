/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.tn.lib.view.expand.ExpandView;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class k
implements Function2 {
    public final /* synthetic */ ExpandView a;
    public final /* synthetic */ Ref$BooleanRef b;
    public final /* synthetic */ Ref$ObjectRef c;
    public final /* synthetic */ PostSubjectItem d;
    public final /* synthetic */ ImmVideoItemView e;

    public /* synthetic */ k(ExpandView expandView, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, PostSubjectItem postSubjectItem, ImmVideoItemView immVideoItemView) {
        this.a = expandView;
        this.b = ref$BooleanRef;
        this.c = ref$ObjectRef;
        this.d = postSubjectItem;
        this.e = immVideoItemView;
    }

    public final Object invoke(Object object, Object object2) {
        ExpandView expandView = this.a;
        Ref$BooleanRef ref$BooleanRef = this.b;
        Ref$ObjectRef ref$ObjectRef = this.c;
        PostSubjectItem postSubjectItem = this.d;
        ImmVideoItemView immVideoItemView = this.e;
        Object object3 = object;
        object3 = (View)object;
        Object object4 = object2;
        object4 = (String)object2;
        return ImmVideoItemView.q(expandView, ref$BooleanRef, ref$ObjectRef, postSubjectItem, immVideoItemView, (View)object3, (String)object4);
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.tn.lib.view.expand.ExpandView;
import com.tn.lib.view.expand.ExpandView$c;
import kotlin.jvm.internal.Ref$BooleanRef;

public final class ImmVideoItemView$g
implements ExpandView$c {
    final /* synthetic */ Ref$BooleanRef a;

    ImmVideoItemView$g(Ref$BooleanRef ref$BooleanRef) {
        this.a = ref$BooleanRef;
    }

    public void a(ExpandView expandView) {
        this.a.element = true;
    }

    public void b(ExpandView expandView) {
        this.a.element = false;
    }
}


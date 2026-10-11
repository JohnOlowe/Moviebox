/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.dialog;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv_pugc.ui.adapter.r;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvEpisodeListDialog;
import java.util.List;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class d
implements p6.d {
    public final /* synthetic */ List a;
    public final /* synthetic */ Ref$ObjectRef b;
    public final /* synthetic */ r c;
    public final /* synthetic */ ShortTvEpisodeListDialog d;
    public final /* synthetic */ Ref$ObjectRef e;

    public /* synthetic */ d(List list2, Ref$ObjectRef ref$ObjectRef, r r8, ShortTvEpisodeListDialog shortTvEpisodeListDialog, Ref$ObjectRef ref$ObjectRef2) {
        this.a = list2;
        this.b = ref$ObjectRef;
        this.c = r8;
        this.d = shortTvEpisodeListDialog;
        this.e = ref$ObjectRef2;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        List list2 = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        r r8 = this.c;
        ShortTvEpisodeListDialog shortTvEpisodeListDialog = this.d;
        Ref$ObjectRef ref$ObjectRef2 = this.e;
        ShortTvEpisodeListDialog.i0(list2, ref$ObjectRef, r8, shortTvEpisodeListDialog, ref$ObjectRef2, baseQuickAdapter, view, n8);
    }
}


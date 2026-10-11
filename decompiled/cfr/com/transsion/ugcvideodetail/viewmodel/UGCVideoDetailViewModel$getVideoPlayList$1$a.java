/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class UGCVideoDetailViewModel$getVideoPlayList$1$a
implements c {
    final /* synthetic */ boolean a;
    final /* synthetic */ int b;
    final /* synthetic */ UGCVideoDetailViewModel c;
    final /* synthetic */ String d;
    final /* synthetic */ int e;

    UGCVideoDetailViewModel$getVideoPlayList$1$a(boolean bl, int n8, UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, int n9) {
        this.a = bl;
        this.b = n8;
        this.c = uGCVideoDetailViewModel;
        this.d = string2;
        this.e = n9;
    }

    public final Object a(UGCVideoList uGCVideoList, Continuation object) {
        Object object2;
        int n8;
        Object object3;
        int n9;
        if (uGCVideoList != null) {
            n9 = this.a;
            uGCVideoList.setLoadDown(n9 != 0);
        }
        n9 = this.b;
        if (uGCVideoList != null && (object3 = uGCVideoList.getItems()) != null) {
            object3 = ((Iterable)object3).iterator();
            while ((n8 = object3.hasNext()) != 0) {
                object2 = (UGCVideo)object3.next();
                ((UGCVideo)object2).setPlayListPosition(n9);
                ++n9;
            }
        }
        if (uGCVideoList != null && (object = (Collection)uGCVideoList.getItems()) != null && (n9 = object.isEmpty()) == 0) {
            int n10;
            object = this.c;
            object3 = this.d;
            UGCVideoDetailViewModel.p((UGCVideoDetailViewModel)object, (String)object3);
            object = this.c;
            n9 = UGCVideoDetailViewModel.g((UGCVideoDetailViewModel)object);
            if (n9 != 0 && (n9 = UGCVideoDetailViewModel.f((UGCVideoDetailViewModel)(object = this.c))) != 0) {
                object = this.c;
                n10 = UGCVideoDetailViewModel.g((UGCVideoDetailViewModel)object);
                n8 = this.b;
                n10 = Math.min(n10, n8);
                UGCVideoDetailViewModel.r((UGCVideoDetailViewModel)object, n10);
                object = this.c;
                n10 = UGCVideoDetailViewModel.f((UGCVideoDetailViewModel)object);
                n8 = this.e;
                n10 = Math.max(n10, n8);
                UGCVideoDetailViewModel.q((UGCVideoDetailViewModel)object, n10);
            } else {
                object = this.c;
                n10 = this.b;
                UGCVideoDetailViewModel.r((UGCVideoDetailViewModel)object, n10);
                object = this.c;
                n10 = this.e;
                UGCVideoDetailViewModel.q((UGCVideoDetailViewModel)object, n10);
            }
            object2 = lg.a.a;
            object = this.d;
            object3 = this.c;
            n10 = UGCVideoDetailViewModel.g((UGCVideoDetailViewModel)object3);
            int n11 = UGCVideoDetailViewModel.f(this.c);
            CharSequence charSequence = new StringBuilder();
            charSequence.append("Updated loaded playList range: collectionId=");
            charSequence.append((String)object);
            charSequence.append(", range[");
            charSequence.append(n10);
            charSequence.append("-");
            charSequence.append(n11);
            object = "]";
            charSequence.append((String)object);
            charSequence = charSequence.toString();
            int n12 = 4;
            String string2 = "UGCVideoDetailViewModel";
            a$a.f((a$a)object2, string2, (String)charSequence, false, n12, null);
        }
        if (uGCVideoList != null && (object = uGCVideoList.getPager()) != null && (object = ((Pager)object).getTotalCount()) != null) {
            object3 = this.c;
            n9 = ((Number)object).intValue();
            object3 = UGCVideoDetailViewModel.n((UGCVideoDetailViewModel)object3);
            object = Boxing.d(n9);
            ((b0)object3).q(object);
        }
        UGCVideoDetailViewModel.m(this.c).q(uGCVideoList);
        return Unit.a;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideoContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;
import ov.e;

final class UGCImmVideoDetailViewModel$getImmVideoList$1$a
implements c {
    final /* synthetic */ boolean a;
    final /* synthetic */ int b;
    final /* synthetic */ UGCImmVideoDetailViewModel c;
    final /* synthetic */ String d;
    final /* synthetic */ int e;
    final /* synthetic */ boolean f;

    UGCImmVideoDetailViewModel$getImmVideoList$1$a(boolean bl, int n8, UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, int n9, boolean bl2) {
        this.a = bl;
        this.b = n8;
        this.c = uGCImmVideoDetailViewModel;
        this.d = string2;
        this.e = n9;
        this.f = bl2;
    }

    public final Object a(UGCVideoList uGCVideoList, Continuation object) {
        int n8;
        int n9;
        int n10;
        Object object2;
        int n11;
        Object object3;
        int n12;
        Object object4;
        Object object5;
        int n13;
        Object object6;
        Object object7;
        Object object8;
        int n14;
        int n15 = 1;
        if (uGCVideoList != null) {
            n14 = this.a;
            uGCVideoList.setLoadDown(n14 != 0);
        }
        n14 = this.b;
        Object object9 = null;
        if (uGCVideoList != null && (object8 = uGCVideoList.getItems()) != null) {
            object8 = (Iterable)object8;
            object7 = this.c;
            object6 = this.d;
            object8 = object8.iterator();
            while ((n13 = (int)(object8.hasNext() ? 1 : 0)) != 0) {
                object5 = (UGCVideo)object8.next();
                ((UGCVideo)object5).setPlayListPosition(n14);
                object4 = ((UGCVideo)object5).getOps();
                if (object4 == null || (n12 = object4.length()) == 0) {
                    object4 = object7.W0();
                    ((UGCVideo)object5).setOps((String)object4);
                }
                object4 = (UGCImmVideo)UGCImmVideoDetailViewModel.w0((UGCImmVideoDetailViewModel)object7).f();
                object3 = ((UGCVideo)object5).getBelongToCollection();
                if (object3 == null) {
                    if (object4 != null && (object3 = ((UGCImmVideo)object4).getUgcVideo()) != null && (object3 = ((UGCVideo)object3).getBelongToCollection()) != null) {
                        object3 = ((UGCVideoBelongToCollection)object3).getCollectionId();
                    } else {
                        n11 = 0;
                        object3 = null;
                    }
                    n11 = Intrinsics.c(object3, object6);
                    if (n11 != 0) {
                        if ((object4 = ((UGCImmVideo)object4).getUgcVideo()) != null && (object4 = ((UGCVideo)object4).getBelongToCollection()) != null) {
                            object4 = ov.e.a((UGCVideoBelongToCollection)object4);
                        } else {
                            n12 = 0;
                            object4 = null;
                        }
                        if (object4 != null) {
                            object3 = Boxing.d(n14);
                            ((UGCVideoBelongToCollection)object4).setPosition((Integer)object3);
                        }
                        ((UGCVideo)object5).setBelongToCollection((UGCVideoBelongToCollection)object4);
                    }
                }
                n14 += n15;
            }
        }
        if (uGCVideoList != null && (object2 = (Collection)uGCVideoList.getItems()) != null && (n14 = object2.isEmpty()) == 0) {
            object2 = this.c;
            object8 = this.d;
            UGCImmVideoDetailViewModel.A0((UGCImmVideoDetailViewModel)object2, (String)object8);
            object2 = this.c;
            n14 = UGCImmVideoDetailViewModel.s0((UGCImmVideoDetailViewModel)object2);
            if (n14 != 0 && (n14 = UGCImmVideoDetailViewModel.r0((UGCImmVideoDetailViewModel)(object2 = this.c))) != 0) {
                object2 = this.c;
                n10 = UGCImmVideoDetailViewModel.s0((UGCImmVideoDetailViewModel)object2);
                n9 = this.b;
                n10 = Math.min(n10, n9);
                UGCImmVideoDetailViewModel.C0((UGCImmVideoDetailViewModel)object2, n10);
                object2 = this.c;
                n10 = UGCImmVideoDetailViewModel.r0((UGCImmVideoDetailViewModel)object2);
                n9 = this.e;
                n10 = Math.max(n10, n9);
                UGCImmVideoDetailViewModel.B0((UGCImmVideoDetailViewModel)object2, n10);
            } else {
                object2 = this.c;
                n10 = this.b;
                UGCImmVideoDetailViewModel.C0((UGCImmVideoDetailViewModel)object2, n10);
                object2 = this.c;
                n10 = this.e;
                UGCImmVideoDetailViewModel.B0((UGCImmVideoDetailViewModel)object2, n10);
            }
            object7 = lg.a.a;
            object2 = this.d;
            object8 = this.c;
            n10 = UGCImmVideoDetailViewModel.s0((UGCImmVideoDetailViewModel)object8);
            n8 = UGCImmVideoDetailViewModel.r0(this.c);
            object5 = new StringBuilder();
            ((StringBuilder)object5).append("Updated loaded playList range: collectionId=");
            ((StringBuilder)object5).append((String)object2);
            ((StringBuilder)object5).append(", range[");
            ((StringBuilder)object5).append(n10);
            ((StringBuilder)object5).append("-");
            ((StringBuilder)object5).append(n8);
            object2 = "]";
            ((StringBuilder)object5).append((String)object2);
            object5 = ((StringBuilder)object5).toString();
            n11 = 4;
            object6 = "UGCImmVideoDetailViewModel";
            n12 = 0;
            object4 = null;
            a$a.f((a$a)object7, (String)object6, (String)object5, false, n11, null);
        }
        if (uGCVideoList != null && (object2 = uGCVideoList.getPager()) != null && (object2 = ((Pager)object2).getTotalCount()) != null) {
            object8 = this.c;
            object7 = this.d;
            n14 = ((Number)object2).intValue();
            object8 = UGCImmVideoDetailViewModel.x0((UGCImmVideoDetailViewModel)object8);
            object2 = Boxing.d(n14);
            object2 = TuplesKt.a(object7, object2);
            object7 = new Pair[n15];
            n8 = 0;
            object6 = null;
            object7[0] = object2;
            object2 = MapsKt.m(object7);
            ((b0)object8).q(object2);
        }
        if ((n14 = this.f) != 0) {
            object2 = new ArrayList();
            if (uGCVideoList != null) {
                object8 = uGCVideoList.getItems();
            } else {
                n10 = 0;
                object8 = null;
            }
            object7 = object8;
            object7 = (Collection)object8;
            if (object7 != null && (n9 = object7.isEmpty()) == 0) {
                object8 = ((Iterable)object8).iterator();
                while ((n9 = object8.hasNext()) != 0) {
                    object7 = (UGCVideo)object8.next();
                    object6 = new UGCImmVideo((UGCVideo)object7, null);
                    ((UGCImmVideo)object6).setCollectionList(n15 != 0);
                    ((UGCImmVideo)object6).isCollectionList();
                    object2.add(object6);
                }
            }
            object = UGCImmVideoDetailViewModel.y0(this.c);
            n10 = object2.isEmpty();
            if (n10 == 0) {
                n9 = this.a;
                if (uGCVideoList != null) {
                    object9 = uGCVideoList.getPager();
                }
                object9 = object8 = new UGCImmVideoContent((List)object2, n9 != 0, (Pager)object9);
            }
            ((b0)object).q(object9);
        } else {
            object8 = this.c;
            n13 = this.b;
            n12 = this.a;
            if (uGCVideoList != null) {
                object9 = uGCVideoList.getPager();
            }
            object3 = object9;
            n9 = 1;
            object6 = uGCVideoList;
            UGCImmVideoDetailViewModel.p0((UGCImmVideoDetailViewModel)object8, n9 != 0, uGCVideoList, n13, n12 != 0, (Pager)object9);
        }
        return Unit.a;
    }
}


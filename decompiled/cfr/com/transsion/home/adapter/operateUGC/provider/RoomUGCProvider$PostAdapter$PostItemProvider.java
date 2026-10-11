/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import aq.h;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.adapter.operateUGC.provider.RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH;
import com.transsion.home.adapter.operateUGC.provider.b0;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.bean.Video;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import gl.k0;
import hj.i;
import il.b;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class RoomUGCProvider$PostAdapter$PostItemProvider
extends BaseItemProvider {
    private final int e;
    private final OperateItem f;
    private final int g;
    private final int h;

    public RoomUGCProvider$PostAdapter$PostItemProvider(int n8, OperateItem operateItem) {
        this.e = n8;
        this.f = operateItem;
        n8 = y.e();
        int n9 = dk.a.b(40);
        this.g = n8 = (n8 - n9) / 3;
        this.h = n8 = n8 * 150 / 107;
    }

    private static final void A(RoomUGCProvider$PostAdapter$PostItemProvider roomUGCProvider$PostAdapter$PostItemProvider, PostSubjectItem postSubjectItem, RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH roomUGCProvider$PostAdapter$PostItemProvider$PostItemVH, View view) {
        int n8 = roomUGCProvider$PostAdapter$PostItemProvider$PostItemVH.getAdapterPosition();
        roomUGCProvider$PostAdapter$PostItemProvider.C(postSubjectItem, n8);
    }

    private final void C(PostSubjectItem postSubjectItem, int n8) {
        OperateItem operateItem = this.f;
        this.D(n8, operateItem, postSubjectItem);
        h h9 = aq.h.a;
        String string2 = postSubjectItem.getOps();
        aq.h.k(h9, postSubjectItem, string2, "UgcTrending", false, 8, null);
    }

    private final void D(int n8, OperateItem operateItem, PostSubjectItem object) {
        Object object2 = ((PostSubjectItem)object).getPostId();
        Pair[] pairArray = "";
        if (object2 == null) {
            object2 = pairArray;
        }
        object2 = TuplesKt.a("post_id", object2);
        Object object3 = String.valueOf(n8);
        object3 = TuplesKt.a("position", object3);
        Pair pair = TuplesKt.a("module_name", "item");
        boolean bl = ((PostSubjectItem)object).isRoomCache();
        Object object4 = String.valueOf(bl);
        object4 = TuplesKt.a("is_cache_post", object4);
        Object object5 = ((PostSubjectItem)object).getUser();
        if (object5 == null || (object5 = ((User)object5).getUserId()) == null) {
            object5 = pairArray;
        }
        object5 = TuplesKt.a("user_id", object5);
        Object object6 = ((PostSubjectItem)object).getGroup();
        if (object6 == null || (object6 = ((Group)object6).getGroupId()) == null) {
            object6 = pairArray;
        }
        object6 = TuplesKt.a("group_id", object6);
        Object object7 = ((PostSubjectItem)object).getSubject();
        if (object7 == null || (object7 = ((Subject)object7).getSubjectId()) == null) {
            object7 = pairArray;
        }
        object7 = TuplesKt.a("subject_id", object7);
        Object object8 = ((PostSubjectItem)object).getSubject();
        if (object8 == null || (object8 = ((Subject)object8).getSubjectType()) == null || (object8 = ((Integer)object8).toString()) == null) {
            object8 = pairArray;
        }
        Object object9 = "subject_type";
        object8 = TuplesKt.a(object9, object8);
        boolean bl2 = ((PostSubjectItem)object).getBuiltIn();
        object9 = bl2 ? "1" : "0";
        object9 = TuplesKt.a("builtin", object9);
        Object object10 = ((PostSubjectItem)object).getMedia();
        if (object10 == null || (object10 = ((Media)object10).getMediaType()) == null) {
            object10 = MediaType.TEXT.getValue();
        }
        object10 = TuplesKt.a("post_media_type", object10);
        int n9 = this.e;
        Object object11 = String.valueOf(n9);
        String string2 = "tabId";
        object11 = TuplesKt.a(string2, object11);
        if (operateItem != null && (string2 = operateItem.getOps()) != null) {
            pairArray = string2;
        } else if ((object = ((PostSubjectItem)object).getOps()) != null) {
            pairArray = object;
        }
        object = TuplesKt.a("ops", pairArray);
        int n10 = 12;
        pairArray = new Pair[n10];
        string2 = null;
        pairArray[0] = object2;
        int n11 = 1;
        pairArray[n11] = object3;
        pairArray[2] = pair;
        pairArray[3] = object4;
        pairArray[4] = object5;
        pairArray[5] = object6;
        pairArray[6] = object7;
        pairArray[7] = object8;
        pairArray[8] = object9;
        pairArray[9] = object10;
        pairArray[10] = object11;
        n8 = 11;
        pairArray[n8] = object;
        object3 = MapsKt.m(pairArray);
        if (operateItem != null) {
            b.a(operateItem, (Map)object3);
        }
        i.a.p("UgcTrending", (Map)object3);
    }

    public static /* synthetic */ void y(RoomUGCProvider$PostAdapter$PostItemProvider roomUGCProvider$PostAdapter$PostItemProvider, PostSubjectItem postSubjectItem, RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH roomUGCProvider$PostAdapter$PostItemProvider$PostItemVH, View view) {
        RoomUGCProvider$PostAdapter$PostItemProvider.A(roomUGCProvider$PostAdapter$PostItemProvider, postSubjectItem, roomUGCProvider$PostAdapter$PostItemProvider$PostItemVH, view);
    }

    public RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH B(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = k0.c(LayoutInflater.from(this.k()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        Object object2 = ((k0)object).b;
        Intrinsics.g(object2, "ivCover");
        ViewGroup.LayoutParams layoutParams = ((View)object2).getLayoutParams();
        if (layoutParams != null) {
            int n9;
            layoutParams.height = n9 = this.h;
            ((View)object2).setLayoutParams(layoutParams);
            object2 = new RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH((k0)object);
            return object2;
        }
        object = new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        throw object;
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.item_ugc_vertical_content;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void z(BaseViewHolder object, PostSubjectItem object2) {
        int n8;
        int n9;
        Object object3;
        Object object4;
        int n10;
        Object object5;
        Object object6;
        block22: {
            block21: {
                block20: {
                    Intrinsics.h(object, "helper");
                    Intrinsics.h(object2, "item");
                    object = (RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH)object;
                    object6 = ((RecyclerView$b0)object).itemView;
                    object5 = new b0(this, (PostSubjectItem)object2, (RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH)object);
                    ((View)object6).setOnClickListener((View.OnClickListener)object5);
                    object6 = ((PostSubjectItem)object2).getContent();
                    object5 = "";
                    if (object6 != null && (n10 = object6.length()) != 0) {
                        object6 = ((PostSubjectItem)object2).getContent();
                    } else {
                        object6 = ((PostSubjectItem)object2).getTitle();
                        if (object6 == null) {
                            object6 = object5;
                        }
                    }
                    ((RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().e.setText((CharSequence)object6);
                    object6 = ((PostSubjectItem)object2).getMedia();
                    object4 = null;
                    if (object6 != null) {
                        object6 = ((Media)object6).getMediaType();
                    } else {
                        n10 = 0;
                        object6 = null;
                    }
                    object3 = MediaType.IMAGE.getValue();
                    n9 = Intrinsics.c(object6, object3);
                    if (n9 == 0) break block20;
                    object3 = ((PostSubjectItem)object2).getMedia();
                    if (object3 != null && (object3 = ((Media)object3).getImage()) != null && (object3 = (Image)CollectionsKt.k0((List)object3)) != null) {
                        object3 = ((Image)object3).getUrl();
                    } else {
                        n9 = 0;
                        object3 = null;
                    }
                    Object object7 = ((PostSubjectItem)object2).getMedia();
                    if (object7 != null && (object7 = ((Media)object7).getImage()) != null && (object7 = (Image)CollectionsKt.k0((List)object7)) != null) {
                        object4 = ((Image)object7).getThumbnail();
                    }
                    object6 = new Pair(object3, object4);
                    break block21;
                }
                object3 = MediaType.VIDEO.getValue();
                n10 = Intrinsics.c(object6, object3) ? 1 : 0;
                if (n10 == 0) break block22;
                object3 = ((PostSubjectItem)object2).getMedia();
                if (object3 != null && (object3 = ((Media)object3).getCover()) != null && (object3 = ((Cover)object3).getUrl()) != null) {
                    object4 = object3;
                } else {
                    object3 = ((PostSubjectItem)object2).getMedia();
                    if (object3 != null && (object3 = ((Media)object3).getFirstFrame()) != null) {
                        object4 = ((FirstFrame)object3).getUrl();
                    }
                }
                object3 = ((PostSubjectItem)object2).getMedia();
                if (object3 == null || (object3 = ((Media)object3).getCover()) == null || (object3 = ((Cover)object3).getThumbnail()) == null) {
                    object3 = object5;
                }
                object6 = new Pair(object4, object3);
            }
            object4 = object6;
        }
        object6 = ej.f.a;
        object3 = this.k();
        object6 = ((f$a)object6).m((Context)object3);
        if (object4 == null || (object3 = (String)((Pair)object4).getFirst()) == null) {
            object3 = object5;
        }
        object6 = ((f$b)object6).g((String)object3);
        n9 = this.g;
        object6 = ((f$b)object6).m(n9);
        if (object4 != null && (object4 = (String)((Pair)object4).getSecond()) != null) {
            object5 = object4;
        }
        object6 = ((f$b)object6).l((String)object5);
        object5 = ((RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().b;
        object4 = "ivCover";
        Intrinsics.g(object5, (String)object4);
        ((f$b)object6).d((ImageView)object5);
        n10 = ((PostSubjectItem)object2).isVideo() ? 1 : 0;
        if (n10 == 0) {
            object = ((RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().d;
            object2 = Utils.a();
            n10 = R$string.pic;
            object2 = ((Context)object2).getString(n10);
            ((TextView)object).setText((CharSequence)object2);
            return;
        }
        if ((object2 = ((PostSubjectItem)object2).getMedia()) != null && (object2 = ((Media)object2).getVideo()) != null && (object2 = (Video)CollectionsKt.k0((List)object2)) != null && (object2 = ((Video)object2).getDuration()) != null) {
            n8 = (Integer)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        object = ((RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().d;
        object2 = TimeUtilKt.a(n8);
        ((TextView)object).setText((CharSequence)object2);
    }
}


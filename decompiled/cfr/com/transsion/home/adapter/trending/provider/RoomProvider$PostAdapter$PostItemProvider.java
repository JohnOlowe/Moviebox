/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView$b0;
import aq.h;
import aq.i;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.provider.RoomProvider;
import com.transsion.home.adapter.trending.provider.RoomProvider$PostAdapter$PostItemProvider$PostItemVH;
import com.transsion.home.adapter.trending.provider.RoomProvider$a;
import com.transsion.home.adapter.trending.provider.x;
import com.transsion.home.adapter.trending.provider.y;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.helper.a;
import com.transsion.room.helper.l;
import ej.f;
import ej.f$a;
import ej.f$b;
import gl.i0;
import java.util.List;
import jg.c;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class RoomProvider$PostAdapter$PostItemProvider
extends BaseItemProvider {
    private final String e;
    private final i f;
    private final int g;
    private final int h;

    public RoomProvider$PostAdapter$PostItemProvider(String string2, i i8) {
        Intrinsics.h(i8, "trendingRoomsViewModel");
        this.e = string2;
        this.f = i8;
        int n8 = com.blankj.utilcode.util.y.e();
        int n9 = com.blankj.utilcode.util.y.c();
        float f9 = (float)(a0.b(RangesKt.i(n8, n9)) + -60) * 1.0f;
        float f10 = 3;
        this.g = n8 = a0.a(f9 / f10);
        this.h = n8 = dk.a.b(112);
    }

    private static final void B(RoomProvider$PostAdapter$PostItemProvider roomProvider$PostAdapter$PostItemProvider, PostSubjectItem postSubjectItem, RoomProvider$PostAdapter$PostItemProvider$PostItemVH roomProvider$PostAdapter$PostItemProvider$PostItemVH, View view) {
        int n8 = roomProvider$PostAdapter$PostItemProvider$PostItemVH.getAdapterPosition();
        roomProvider$PostAdapter$PostItemProvider.E(postSubjectItem, n8);
    }

    private static final void C(PostSubjectItem postSubjectItem, View object) {
        Object object2 = postSubjectItem.getGroup();
        String string2 = null;
        object2 = object2 != null ? ((com.transsion.moviedetailapi.bean.Group)object2).getGroupId() : null;
        object2 = TheRouter.c("/room/detail").K("id", (String)object2).z("need_start_room_home", false);
        object = ((View)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
        object = l.a;
        object2 = RoomProvider.F();
        string2 = RoomProvider.E();
        ((l)object).c((String)object2, string2, postSubjectItem);
    }

    private final void E(PostSubjectItem postSubjectItem, int n8) {
        a a9 = com.transsion.postdetail.helper.a.a;
        String string2 = this.e;
        String string3 = RoomProvider.F();
        com.transsion.postdetail.helper.a.z(a9, string2, string3, "", n8, "item", postSubjectItem, null, 64, null);
        h h9 = aq.h.a;
        String string4 = postSubjectItem.getOps();
        String string5 = RoomProvider.F();
        aq.h.k(h9, postSubjectItem, string4, string5, false, 8, null);
    }

    public static /* synthetic */ void y(RoomProvider$PostAdapter$PostItemProvider roomProvider$PostAdapter$PostItemProvider, PostSubjectItem postSubjectItem, RoomProvider$PostAdapter$PostItemProvider$PostItemVH roomProvider$PostAdapter$PostItemProvider$PostItemVH, View view) {
        RoomProvider$PostAdapter$PostItemProvider.B(roomProvider$PostAdapter$PostItemProvider, postSubjectItem, roomProvider$PostAdapter$PostItemProvider$PostItemVH, view);
    }

    public static /* synthetic */ void z(PostSubjectItem postSubjectItem, View view) {
        RoomProvider$PostAdapter$PostItemProvider.C(postSubjectItem, view);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void A(BaseViewHolder object, PostSubjectItem object2) {
        int n8;
        boolean bl;
        int n9;
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        object = (RoomProvider$PostAdapter$PostItemProvider$PostItemVH)object;
        Object object3 = ((RecyclerView$b0)object).itemView;
        Object object4 = new x(this, (PostSubjectItem)object2, (RoomProvider$PostAdapter$PostItemProvider$PostItemVH)object);
        ((View)object3).setOnClickListener((View.OnClickListener)object4);
        object3 = ((RoomProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().e;
        Intrinsics.g(object3, "ivVideoPlay");
        object4 = ((PostSubjectItem)object2).getMedia();
        int n10 = 0;
        Object object5 = null;
        if (object4 != null) {
            object4 = ((Media)object4).getMediaType();
        } else {
            n9 = 0;
            object4 = null;
        }
        Object object6 = MediaType.VIDEO;
        String string2 = ((MediaType)((Object)object6)).getValue();
        n9 = Intrinsics.c(object4, string2);
        int n11 = 8;
        if (n9 != 0) {
            n9 = 0;
            object4 = null;
        } else {
            n9 = n11;
        }
        ((View)object3).setVisibility(n9);
        object3 = ((PostSubjectItem)object2).getMedia();
        if (object3 != null) {
            object3 = ((Media)object3).getMediaType();
        } else {
            bl = false;
            object3 = null;
        }
        object4 = MediaType.IMAGE.getValue();
        n9 = Intrinsics.c(object3, object4) ? 1 : 0;
        Object object7 = "";
        if (n9 != 0) {
            object4 = ((PostSubjectItem)object2).getMedia();
            if (object4 != null && (object4 = ((Media)object4).getImage()) != null && (object4 = (Image)CollectionsKt.k0((List)object4)) != null) {
                object4 = ((Image)object4).getUrl();
            } else {
                n9 = 0;
                object4 = null;
            }
            object6 = ((PostSubjectItem)object2).getMedia();
            if (object6 != null && (object6 = ((Media)object6).getImage()) != null && (object6 = (Image)CollectionsKt.k0((List)object6)) != null) {
                object6 = ((Image)object6).getThumbnail();
            } else {
                n8 = 0;
                object6 = null;
            }
            object3 = new Pair(object4, object6);
        } else {
            object4 = ((MediaType)((Object)object6)).getValue();
            bl = Intrinsics.c(object3, object4);
            if (bl) {
                object4 = ((PostSubjectItem)object2).getMedia();
                if (object4 == null || (object4 = ((Media)object4).getCover()) == null || (object4 = ((Cover)object4).getUrl()) == null) {
                    object4 = ((PostSubjectItem)object2).getMedia();
                    if (object4 != null && (object4 = ((Media)object4).getFirstFrame()) != null) {
                        object4 = ((FirstFrame)object4).getUrl();
                    } else {
                        n9 = 0;
                        object4 = null;
                    }
                }
                if ((object6 = ((PostSubjectItem)object2).getMedia()) == null || (object6 = ((Media)object6).getCover()) == null || (object6 = ((Cover)object6).getThumbnail()) == null) {
                    object6 = object7;
                }
                object3 = new Pair(object4, object6);
            } else {
                bl = false;
                object3 = null;
            }
        }
        object4 = "ivCover";
        if (object3 != null && (object6 = (CharSequence)((Pair)object3).getFirst()) != null && (n8 = object6.length()) != 0) {
            object6 = ((RoomProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().c;
            Intrinsics.g(object6, (String)object4);
            c.k((View)object6);
            object6 = ej.f.a;
            Object object8 = this.k();
            object6 = ((f$a)object6).m((Context)object8);
            object8 = ((Pair)object3).getFirst();
            Intrinsics.e(object8);
            object8 = (String)object8;
            object6 = ((f$b)object6).g((String)object8);
            object3 = (String)((Pair)object3).getSecond();
            if (object3 == null) {
                object3 = object7;
            }
            object3 = ((f$b)object6).l((String)object3);
            object6 = ((RoomProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().c;
            Intrinsics.g(object6, (String)object4);
            ((f$b)object3).d((ImageView)object6);
        } else {
            object3 = ((RoomProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().c;
            Intrinsics.g(object3, (String)object4);
            c.g((View)object3);
        }
        object3 = RoomProvider.p;
        n9 = ((RoomProvider$a)object3).a() ? 1 : 0;
        if (n9 == 0) {
            object4 = ((RoomProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().f;
            object6 = ((PostSubjectItem)object2).getGroup();
            if (object6 != null) {
                object5 = ((com.transsion.moviedetailapi.bean.Group)object6).getName();
            }
            ((TextView)object4).setText((CharSequence)object5);
            object4 = ej.f.a;
            object5 = this.k();
            object4 = ((f$a)object4).m((Context)object5);
            object5 = ((PostSubjectItem)object2).getGroup();
            if (object5 != null && (object5 = ((com.transsion.moviedetailapi.bean.Group)object5).getAvatar()) != null) {
                object7 = object5;
            }
            object4 = ((f$b)object4).g((String)object7);
            n10 = 24;
            n8 = dk.a.b(n10);
            object4 = ((f$b)object4).m(n8);
            n10 = dk.a.b(n10);
            object4 = ((f$b)object4).c(n10);
            object5 = ((RoomProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().d;
            object6 = "ivRoomCover";
            Intrinsics.g(object5, (String)object6);
            ((f$b)object4).d((ImageView)object5);
            object4 = ((RoomProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().g;
            object5 = new y((PostSubjectItem)object2);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        }
        object2 = ((RoomProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().b;
        n9 = ((RoomProvider$a)object3).a() ? 1 : 0;
        if (n9 == 0) {
            n11 = 0;
            string2 = null;
        }
        ((Group)object2).setVisibility(n11);
        object = ((RoomProvider$PostAdapter$PostItemProvider$PostItemVH)object).f().b().getLayoutParams();
        int n12 = ((RoomProvider$a)object3).a();
        n12 = n12 != 0 ? 182 : 168;
        n12 = dk.a.b(n12);
        ((ViewGroup.LayoutParams)object).height = n12;
    }

    public RoomProvider$PostAdapter$PostItemProvider$PostItemVH D(ViewGroup object, int n8) {
        int n9;
        Intrinsics.h(object, "parent");
        object = i0.c(LayoutInflater.from(this.k()), (ViewGroup)object, false);
        Intrinsics.g(object, "inflate(...)");
        Object object2 = ((i0)object).b().getLayoutParams();
        ((ViewGroup.LayoutParams)object2).width = n9 = this.g;
        object2 = new RoomProvider$PostAdapter$PostItemProvider$PostItemVH((i0)object);
        return object2;
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.item_adapter_room_entrance_post;
    }
}


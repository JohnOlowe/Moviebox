/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.target.Target;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.baseui.util.j;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.adapter.g$a;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lj.i1;
import r6.i;
import r6.l;

public final class g
extends BaseQuickAdapter
implements i,
l {
    private final boolean F;

    public g() {
        this(false, 1, null);
    }

    public g(boolean bl) {
        int n8 = bl ? R$layout.item_ugc_video_detail_play_list_dialog_item : R$layout.item_ugc_video_detail_play_list;
        super(n8, null, 2, null);
        this.F = bl;
    }

    public /* synthetic */ g(boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl);
    }

    private final void D1(BaseViewHolder object, i1 object2, boolean bl) {
        String string2;
        block9: {
            block8: {
                string2 = object2.videoEpTitle();
                if (string2 == null) break block8;
                boolean bl2 = StringsKt.q0(string2);
                if (bl2) {
                    string2 = null;
                }
                if (string2 != null) break block9;
            }
            string2 = object2.videoTitle();
        }
        if (bl) {
            int n8 = R$id.tvTitle;
            c.g(((BaseViewHolder)object).getView(n8));
            n8 = R$id.tvTitleGradient;
            object2 = (TextView)((BaseViewHolder)object).getView(n8);
            c.k((View)object2);
            boolean bl3 = this.F;
            if (bl3) {
                ((TextView)object2).setText(string2);
            } else {
                object = Glide.with(((RecyclerView$b0)object).itemView.getContext());
                int n9 = R$mipmap.base_ic_brand_color_playing;
                Object object3 = n9;
                object = ((RequestManager)object).load((Integer)object3);
                object3 = new g$a((TextView)object2, string2);
                object = ((RequestBuilder)object).into((Target)object3);
                Intrinsics.e(object);
            }
        } else {
            int n10 = R$id.tvTitle;
            object2 = (TextView)((BaseViewHolder)object).getView(n10);
            c.k((View)object2);
            ((TextView)object2).setText(string2);
            n10 = R$id.tvTitleGradient;
            object = ((BaseViewHolder)object).getView(n10);
            c.g((View)object);
        }
    }

    public static /* synthetic */ void F1(g g9, String string2, String string3, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        g9.E1(string2, string3);
    }

    protected void B1(BaseViewHolder baseViewHolder, i1 i12) {
        Object object;
        int n8;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(i12, "item");
        Object object2 = f.a;
        Object object3 = this.getContext();
        object2 = ((f$a)object2).m((Context)object3);
        object3 = i12.videoCoverUrl();
        Object object4 = "";
        if (object3 == null) {
            object3 = object4;
        }
        object2 = ((f$b)object2).g((String)object3);
        int n9 = a.b(120);
        object2 = ((f$b)object2).m(n9);
        n9 = a.b(68);
        object2 = ((f$b)object2).c(n9);
        object3 = i12.videoThumbnail();
        if (object3 != null) {
            object4 = object3;
        }
        object2 = ((f$b)object2).l((String)object4);
        n9 = R$id.ivCover;
        object3 = (ImageView)baseViewHolder.getView(n9);
        ((f$b)object2).d((ImageView)object3);
        object2 = i12.videoCorner();
        n9 = 0;
        object3 = null;
        int n10 = 1;
        if (object2 != null && (n8 = object2.length()) != 0) {
            n8 = R$id.tvTag;
            baseViewHolder.setVisible(n8, n10 != 0);
            n8 = R$id.tvTag;
            object = i12.videoCorner();
            baseViewHolder.setText(n8, (CharSequence)object);
        } else {
            n8 = R$id.tvTag;
            baseViewHolder.setVisible(n8, false);
        }
        object2 = i12.videoDuration();
        long l8 = 0L;
        long l9 = object2 != null ? (Long)object2 : l8;
        n8 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (n8 > 0) {
            n8 = R$id.vDurationBg;
            baseViewHolder.setVisible(n8, n10 != 0);
            n8 = R$id.tvDuration;
            object3 = TimeUtilKt.q(l9);
            baseViewHolder.setText(n8, (CharSequence)object3);
            n8 = R$id.ivTypeIcon;
            object3 = object2 = baseViewHolder.getView(n8);
            object3 = (ImageView)object2;
            n8 = i12 instanceof UGCVideo;
            if (n8 != 0) {
                object2 = i12;
                object2 = (UGCVideo)i12;
                n10 = 4;
                object = null;
                UGCVideoTypeKt.i((ImageView)object3, (UGCVideo)object2, null, n10, null);
            } else {
                n8 = i12 instanceof DownloadBean;
                if (n8 != 0) {
                    object2 = i12;
                    object2 = (DownloadBean)i12;
                    object4 = ((DownloadBean)object2).getUgcCateLev1Id();
                    object = ((DownloadBean)object2).getUgcCateLev2Id();
                    Integer n11 = ((DownloadBean)object2).getUgcCateLev3Id();
                    Integer n12 = ((DownloadBean)object2).getUgcCateLev4Id();
                    String string2 = ((DownloadBean)object2).getUgcVideoType();
                    UGCVideoTypeKt.j((ImageView)object3, (Integer)object4, (Integer)object, n11, n12, string2);
                } else {
                    object2 = i12.videoUGCType();
                    n8 = UGCVideoTypeKt.e((String)object2);
                    ((ImageView)object3).setImageResource(n8);
                }
            }
        } else {
            n8 = R$id.vDurationBg;
            baseViewHolder.setVisible(n8, false);
        }
        n8 = this.F ? 1 : 0;
        if (n8 != 0 && (object2 = i12.videoUGCWatchNum()) != null && (n8 = object2.length()) != 0) {
            n8 = R$id.tvVideoViews;
            object3 = i12.videoUGCWatchNum();
            object4 = this.getContext();
            object3 = j.c((String)object3, (Context)object4);
            baseViewHolder.setText(n8, (CharSequence)object3);
        }
        n8 = i12.isVideoPlaying() ? 1 : 0;
        this.D1(baseViewHolder, i12, n8 != 0);
    }

    protected void C1(BaseViewHolder baseViewHolder, i1 i12, List object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(i12, "item");
        Intrinsics.h(object, "payloads");
        super.G(baseViewHolder, i12, (List)object);
        Collection collection = object;
        collection = (Collection)object;
        boolean bl = collection.isEmpty();
        if (!bl && (bl = (object = CollectionsKt.v0((List)object)) instanceof Boolean)) {
            object = (Boolean)object;
            boolean bl2 = (Boolean)object;
            this.D1(baseViewHolder, i12, bl2);
        }
    }

    public final void E1(String object, String object2) {
        boolean bl;
        if (object != null && (bl = object.length())) {
            int n8;
            int n9;
            Object object3;
            int n10;
            Object object4;
            int n11;
            bl = false;
            Object object5 = null;
            int n12 = -1;
            int n13 = 0;
            if (object2 != null && (n11 = object2.length()) != 0 && (n11 = (int)(Intrinsics.c(object2, object) ? 1 : 0)) == 0) {
                block14: {
                    object4 = this.getData().iterator();
                    n10 = 0;
                    object3 = null;
                    while ((n9 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                        String string2 = ((i1)object4.next()).videoUGCId();
                        n9 = Intrinsics.c(string2, object2) ? 1 : 0;
                        if (n9 == 0) {
                            ++n10;
                            continue;
                        }
                        break block14;
                    }
                    n10 = n12;
                }
                object2 = n10;
                n11 = ((Number)object2).intValue();
                if (n11 < 0) {
                    n8 = 0;
                    object2 = null;
                }
                if (object2 != null) {
                    n8 = ((Number)object2).intValue();
                    ((i1)this.getData().get(n8)).setVideoIsPlaying(false);
                    object4 = Boolean.FALSE;
                    this.notifyItemChanged(n8, object4);
                }
            } else {
                object2 = ((Iterable)this.getData()).iterator();
                n11 = 0;
                object4 = null;
                while ((n10 = object2.hasNext()) != 0) {
                    boolean bl2;
                    object3 = object2.next();
                    n9 = n11 + 1;
                    if (n11 < 0) {
                        CollectionsKt.u();
                    }
                    if (bl2 = (object3 = (i1)object3).isVideoPlaying()) {
                        object3.setVideoIsPlaying(false);
                        object3 = Boolean.FALSE;
                        this.notifyItemChanged(n11, object3);
                    }
                    n11 = n9;
                }
            }
            object2 = this.getData().iterator();
            while ((n11 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object4 = ((i1)object2.next()).videoUGCId();
                n11 = Intrinsics.c(object4, object) ? 1 : 0;
                if (n11 != 0) {
                    n12 = n13;
                    break;
                }
                ++n13;
            }
            if ((n8 = ((Number)(object = Integer.valueOf(n12))).intValue()) >= 0) {
                object5 = object;
            }
            if (object5 != null) {
                int n14 = ((Number)object5).intValue();
                object2 = (i1)this.getData().get(n14);
                bl = true;
                object2.setVideoIsPlaying(bl);
                object2 = Boolean.TRUE;
                this.notifyItemChanged(n14, object2);
            }
        }
    }
}


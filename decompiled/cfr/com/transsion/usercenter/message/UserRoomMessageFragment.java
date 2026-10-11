/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message;

import android.content.Context;
import android.os.BaseBundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.message.UserMessageType;
import com.transsion.usercenter.message.UserRoomMessageFragment$a;
import com.transsion.usercenter.message.UserRoomMessageFragment$b;
import com.transsion.usercenter.message.adapter.b;
import com.transsion.usercenter.message.bean.MessageEntity;
import com.transsion.usercenter.message.model.PagerEntity;
import com.transsion.usercenter.message.model.ResponseMessage;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import rw.j;
import rw.k;
import rw.l;
import sw.d;

public final class UserRoomMessageFragment
extends BaseListFragment {
    public static final UserRoomMessageFragment$a f;
    private final Lazy b;
    private String c;
    private String d;
    private String e;

    static {
        UserRoomMessageFragment$a userRoomMessageFragment$a;
        f = userRoomMessageFragment$a = new UserRoomMessageFragment$a(null);
    }

    public UserRoomMessageFragment() {
        Object object = new j();
        this.b = object = LazyKt.b((Function0)object);
        this.c = "ALL";
        this.d = "1";
    }

    public static /* synthetic */ d O0() {
        return UserRoomMessageFragment.U0();
    }

    public static /* synthetic */ void P0(UserRoomMessageFragment userRoomMessageFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UserRoomMessageFragment.S0(userRoomMessageFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit Q0(UserRoomMessageFragment userRoomMessageFragment, ResponseMessage responseMessage) {
        return UserRoomMessageFragment.T0(userRoomMessageFragment, responseMessage);
    }

    private final d R0() {
        return (d)this.b.getValue();
    }

    private static final void S0(UserRoomMessageFragment object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        Intrinsics.h(object3, "view");
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        Object object4 = "null cannot be cast to non-null type com.transsion.usercenter.message.bean.MessageEntity";
        Intrinsics.f(object2, (String)object4);
        object2 = (MessageEntity)object2;
        int n9 = ((View)object3).getId();
        int n10 = R$id.clLayout;
        String string2 = "SYSTEM";
        int n11 = 2;
        if (n9 == n10) {
            object3 = ((BaseListFragment)object).p0();
            if (object3 != null && (object3 = (MessageEntity)((BaseQuickAdapter)object3).getItem(n8)) != null) {
                int n12 = Intrinsics.c(object2 = ((MessageEntity)object2).getType(), string2);
                if (n12) {
                    object2 = TheRouter.c("/profile/message_detail");
                    object4 = ((MessageEntity)object3).getContent();
                    object2 = ((Navigator)object2).K("msg_content", (String)object4);
                    object4 = ((MessageEntity)object3).getNickname();
                    object2 = ((Navigator)object2).K("msg_nickname", (String)object4);
                    String string3 = "msg_create_time";
                    object3 = ((MessageEntity)object3).getCreatedAt();
                    object2 = ((Navigator)object2).K(string3, (String)object3);
                    object = ((Fragment)object).requireContext();
                    Navigator.x((Navigator)object2, (Context)object, null, n11, null);
                } else {
                    String string4;
                    object2 = ((MessageEntity)object3).getCommentId();
                    n12 = object2.length();
                    n8 = 0;
                    String string5 = null;
                    n10 = 1;
                    if (!n12) {
                        n12 = n10;
                    } else {
                        n12 = 0;
                        object2 = null;
                    }
                    string2 = ((MessageEntity)object3).getCommentId();
                    int n13 = string2.length();
                    if (n13 > 0 && (n13 = (int)(Intrinsics.c(string2 = ((MessageEntity)object3).getCommentStatus(), string4 = "DELETED") ? 1 : 0)) != 0) {
                        object2 = h.a;
                        n9 = R$string.comment_deleted_tips;
                        object = ((Fragment)object).getString(n9);
                        ((h)object2).l((CharSequence)object);
                        return;
                    }
                    string2 = ((MessageEntity)object3).getTopicType();
                    n13 = Intrinsics.c(string2, "UGC_VIDEO") ? 1 : 0;
                    string4 = "id";
                    if (n13 != 0) {
                        object2 = TheRouter.c("/ugc_video/detail");
                        object3 = ((MessageEntity)object3).getTopicId();
                        object2 = ((Navigator)object2).K(string4, (String)object3).F("ugc_bottom_fragment_selected", n10);
                        object = ((Fragment)object).requireContext();
                        Navigator.x((Navigator)object2, (Context)object, null, n11, null);
                        return;
                    }
                    object4 = TheRouter.c("/post/detail");
                    string2 = ((MessageEntity)object3).getTopicId();
                    object4 = ((Navigator)object4).K(string4, string2);
                    string4 = "system_message";
                    object4 = ((Navigator)object4).K("page_from", string4);
                    string2 = "comment_id";
                    object3 = ((MessageEntity)object3).getCommentId();
                    object3 = ((Navigator)object4).K(string2, (String)object3);
                    object4 = "video_load_more";
                    object3 = ((Navigator)object3).z((String)object4, false);
                    string5 = "from_comment";
                    object2 = ((Navigator)object3).z(string5, n12 != 0);
                    object = ((Fragment)object).requireContext();
                    Navigator.x((Navigator)object2, (Context)object, null, n11, null);
                }
            }
        } else {
            n8 = R$id.iv_avatar;
            if (n9 == n8) {
                object3 = ((MessageEntity)object2).getType();
                n9 = Intrinsics.c(object3, string2) ? 1 : 0;
                if (n9 != 0) {
                    return;
                }
                object3 = TheRouter.c("/profile/user_profile");
                String string6 = "userId";
                object2 = ((MessageEntity)object2).getSendUid();
                object2 = ((Navigator)object3).K(string6, (String)object2);
                object = ((Fragment)object).requireContext();
                Navigator.x((Navigator)object2, (Context)object, null, n11, null);
            }
        }
    }

    private static final Unit T0(UserRoomMessageFragment object, ResponseMessage object2) {
        Object object3;
        int n8 = 1;
        boolean bl = false;
        if (object2 != null && (object3 = ((ResponseMessage)object2).getPager()) != null) {
            boolean bl2 = ((PagerEntity)object3).getHasMore();
            if (bl2) {
                ((UserRoomMessageFragment)object).d = object3 = ((PagerEntity)object3).getNextPage();
                ((BaseListFragment)object).B0();
            } else {
                BaseListFragment.D0((BaseListFragment)object, false, n8, null);
            }
        }
        if (object2 != null && (object2 = ((ResponseMessage)object2).getList()) != null) {
            boolean bl3 = ((BaseListFragment)object).A0();
            if (bl3) {
                ((BaseListFragment)object).I0(false);
                bl = object2.isEmpty();
                if (bl) {
                    BaseListFragment.K0((BaseListFragment)object, null, n8, null);
                } else if ((object = ((BaseListFragment)object).p0()) != null) {
                    object2 = (Collection)object2;
                    ((BaseQuickAdapter)object).n1((Collection)object2);
                }
            } else if ((object = ((BaseListFragment)object).p0()) != null) {
                object2 = (Collection)object2;
                ((BaseQuickAdapter)object).q((Collection)object2);
            }
        } else {
            ((BaseListFragment)object).N0();
        }
        return Unit.a;
    }

    private static final d U0() {
        d d9 = new d();
        return d9;
    }

    private final String getPageName() {
        boolean bl;
        String string2 = this.e;
        String string3 = "like";
        boolean bl2 = Intrinsics.c(string2, string3);
        String string4 = "like_message";
        if (!bl2 && (bl = Intrinsics.c(string2, string3 = "comment"))) {
            string4 = "comment_message";
        }
        return string4;
    }

    public void G0() {
        this.I0(true);
        this.d = "1";
        this.lazyLoadData();
    }

    public String getPageStateLayoutTitle() {
        int n8 = R$string.user_messaeg_title;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public void initListener() {
        Object object;
        super.initListener();
        BaseQuickAdapter baseQuickAdapter = this.p0();
        if (baseQuickAdapter != null) {
            int n8 = R$id.clLayout;
            int n9 = R$id.iv_avatar;
            object = new int[]{n8, n9};
            baseQuickAdapter.l((int[])object);
        }
        if ((baseQuickAdapter = this.p0()) != null) {
            object = new l(this);
            baseQuickAdapter.s1((p6.b)object);
        }
    }

    public void initViewData() {
        super.initViewData();
        boolean bl = true;
        BaseListFragment.K0(this, null, bl ? 1 : 0, null);
        this.I0(bl);
    }

    public void initViewModel() {
        b0 b02 = this.R0().d();
        k k8 = new k(this);
        UserRoomMessageFragment$b userRoomMessageFragment$b = new UserRoomMessageFragment$b(k8);
        b02.j(this, userRoomMessageFragment$b);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void lazyLoadData() {
        d d9 = this.R0();
        String string2 = this.d;
        Object object = this.e;
        String string3 = "like";
        boolean bl = Intrinsics.c(object, string3);
        object = bl ? UserMessageType.LIKE : UserMessageType.COMMENT;
        object = ((UserMessageType)((Object)object)).getValue();
        d9.f(string2, (String)object);
    }

    public void loadMore() {
        String string2 = this.d;
        String string3 = "1";
        int n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            this.lazyLoadData();
        } else {
            n8 = 1;
            string3 = null;
            BaseListFragment.D0(this, false, n8, null);
        }
    }

    public BaseQuickAdapter m0() {
        b b9 = new b(0, 1, null);
        return b9;
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void receiveArguments() {
        String string2;
        super.receiveArguments();
        Object object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "msgType")) == null) {
            object = "like";
        }
        this.e = object;
    }

    public void retryLoadData() {
        this.loadMore();
    }

    public String s0() {
        String string2 = this.e;
        String string3 = "like";
        boolean bl = Intrinsics.c(string2, string3);
        string2 = bl ? "Likes" : "Comments";
        return string2;
    }
}


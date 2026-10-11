/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b0;
import androidx.lifecycle.v0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$mipmap;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.message.UserMessageFragment$a;
import com.transsion.usercenter.message.UserMessageFragment$b;
import com.transsion.usercenter.message.UserMessageType;
import com.transsion.usercenter.message.adapter.a;
import com.transsion.usercenter.message.bean.MessageEntity;
import com.transsion.usercenter.message.model.PagerEntity;
import com.transsion.usercenter.message.model.ResponseMessage;
import com.transsion.usercenter.profile.bean.ProfileNewMessage;
import hj.b;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rw.c;
import rw.d;
import rw.e;
import rw.f;
import rw.g;
import rw.h;
import rw.i;

public final class UserMessageFragment
extends BaseListFragment {
    public static final UserMessageFragment$a k;
    private final Lazy b;
    private final Lazy c;
    private String d;
    private String e;
    private View f;
    private LinearLayoutCompat g;
    private LinearLayoutCompat h;
    private AppCompatTextView i;
    private AppCompatTextView j;

    static {
        UserMessageFragment$a userMessageFragment$a;
        k = userMessageFragment$a = new UserMessageFragment$a(null);
    }

    public UserMessageFragment() {
        Object object = new d(this);
        this.b = object = LazyKt.b((Function0)object);
        object = new e(this);
        this.c = object = LazyKt.b((Function0)object);
        this.d = "ALL";
        this.e = "1";
    }

    public static /* synthetic */ com.transsion.usercenter.profile.f O0(UserMessageFragment userMessageFragment) {
        return UserMessageFragment.b1(userMessageFragment);
    }

    public static /* synthetic */ sw.d P0(UserMessageFragment userMessageFragment) {
        return UserMessageFragment.a1(userMessageFragment);
    }

    public static /* synthetic */ Unit Q0(UserMessageFragment userMessageFragment, ProfileNewMessage profileNewMessage) {
        return UserMessageFragment.Y0(userMessageFragment, profileNewMessage);
    }

    public static /* synthetic */ void R0(UserMessageFragment userMessageFragment, View view) {
        UserMessageFragment.e1(userMessageFragment, view);
    }

    public static /* synthetic */ void S0(UserMessageFragment userMessageFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UserMessageFragment.X0(userMessageFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void T0(UserMessageFragment userMessageFragment, View view) {
        UserMessageFragment.d1(userMessageFragment, view);
    }

    public static /* synthetic */ Unit U0(UserMessageFragment userMessageFragment, ResponseMessage responseMessage) {
        return UserMessageFragment.Z0(userMessageFragment, responseMessage);
    }

    private final sw.d V0() {
        return (sw.d)this.b.getValue();
    }

    private final com.transsion.usercenter.profile.f W0() {
        return (com.transsion.usercenter.profile.f)this.c.getValue();
    }

    private static final void X0(UserMessageFragment object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        Intrinsics.h(object3, "view");
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        String string2 = "null cannot be cast to non-null type com.transsion.usercenter.message.bean.MessageEntity";
        Intrinsics.f(object2, string2);
        object2 = (MessageEntity)object2;
        int n9 = ((View)object3).getId();
        int n10 = R$id.rlLayout;
        String string3 = "SYSTEM";
        int n11 = 2;
        if (n9 == n10) {
            object3 = ((BaseListFragment)object).p0();
            if (object3 != null && (object3 = (MessageEntity)((BaseQuickAdapter)object3).getItem(n8)) != null) {
                boolean bl = Intrinsics.c(object2 = ((MessageEntity)object2).getType(), string3);
                if (bl) {
                    object2 = TheRouter.c("/profile/message_detail");
                    string2 = ((MessageEntity)object3).getContent();
                    object2 = ((Navigator)object2).K("msg_content", string2);
                    string2 = ((MessageEntity)object3).getNickname();
                    object2 = ((Navigator)object2).K("msg_nickname", string2);
                    String string4 = "msg_create_time";
                    object3 = ((MessageEntity)object3).getCreatedAt();
                    object2 = ((Navigator)object2).K(string4, (String)object3);
                    object = ((Fragment)object).requireContext();
                    Navigator.x((Navigator)object2, (Context)object, null, n11, null);
                } else {
                    object2 = TheRouter.c("/post/detail");
                    object3 = ((MessageEntity)object3).getTopicId();
                    object2 = ((Navigator)object2).K("id", (String)object3).K("page_from", "system_message");
                    object3 = "video_load_more";
                    n8 = 0;
                    Object var10_11 = null;
                    object2 = ((Navigator)object2).z((String)object3, false);
                    object = ((Fragment)object).requireContext();
                    Navigator.x((Navigator)object2, (Context)object, null, n11, null);
                }
            }
        } else {
            n8 = R$id.imAvatar;
            if (n9 == n8 || n9 == (n8 = R$id.tvNickName)) {
                object3 = ((MessageEntity)object2).getType();
                n9 = Intrinsics.c(object3, string3) ? 1 : 0;
                if (n9 != 0) {
                    return;
                }
                object3 = TheRouter.c("/profile/user_profile");
                String string5 = "userId";
                object2 = ((MessageEntity)object2).getSendUid();
                object2 = ((Navigator)object3).K(string5, (String)object2);
                object = ((Fragment)object).requireContext();
                Navigator.x((Navigator)object2, (Context)object, null, n11, null);
            }
        }
    }

    private static final Unit Y0(UserMessageFragment object, ProfileNewMessage profileNewMessage) {
        if (profileNewMessage != null) {
            int n8;
            String string2;
            int n9;
            AppCompatTextView appCompatTextView;
            int n10 = profileNewMessage.getLikeCnt();
            String string3 = ")";
            String string4 = "(";
            String string5 = "99+";
            int n11 = 99;
            if (n10 > 0 && (appCompatTextView = ((UserMessageFragment)object).i) != null) {
                String string6;
                n9 = R$string.profile_like;
                string2 = ((Fragment)object).getString(n9);
                n8 = profileNewMessage.getLikeCnt();
                if (n8 < n11) {
                    n8 = profileNewMessage.getLikeCnt();
                    string6 = String.valueOf(n8);
                } else {
                    string6 = string5;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(string4);
                stringBuilder.append(string6);
                stringBuilder.append(string3);
                string2 = stringBuilder.toString();
                appCompatTextView.setText(string2);
            }
            if ((n10 = profileNewMessage.getCommentCnt()) > 0 && (appCompatTextView = ((UserMessageFragment)object).j) != null) {
                n9 = com.transsion.baseui.R$string.name_comments;
                string2 = ((Fragment)object).getString(n9);
                n8 = profileNewMessage.getCommentCnt();
                if (n8 < n11) {
                    int n12 = profileNewMessage.getCommentCnt();
                    string5 = String.valueOf(n12);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(string4);
                stringBuilder.append(string5);
                stringBuilder.append(string3);
                string3 = stringBuilder.toString();
                appCompatTextView.setText(string3);
            }
            if ((object = (bk.b)((PageStatusFragment)object).getMViewBinding()) != null && (object = ((bk.b)object).e) != null && (object = ((TitleLayout)object).getTitleView()) != null) {
                n10 = profileNewMessage.getSystemCnt();
                int n13 = profileNewMessage.getLikeCnt();
                n10 += n13;
                int n14 = profileNewMessage.getCommentCnt();
                n10 += n14;
                n14 = 0;
                profileNewMessage = null;
                if (n10 > 0) {
                    n10 = R$mipmap.user_message_icon_new;
                    ((AppCompatTextView)object).setCompoundDrawablesWithIntrinsicBounds(0, 0, n10, 0);
                    n14 = 8;
                    ((TextView)object).setCompoundDrawablePadding(n14);
                } else {
                    ((AppCompatTextView)object).setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                }
            }
        }
        return Unit.a;
    }

    private static final Unit Z0(UserMessageFragment object, ResponseMessage object2) {
        Object object3;
        int n8 = 1;
        boolean bl = false;
        if (object2 != null && (object3 = ((ResponseMessage)object2).getPager()) != null) {
            boolean bl2 = ((PagerEntity)object3).getHasMore();
            if (bl2) {
                ((UserMessageFragment)object).e = object3 = ((PagerEntity)object3).getNextPage();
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

    private static final sw.d a1(UserMessageFragment userMessageFragment) {
        v0 v02 = new v0(userMessageFragment);
        return (sw.d)v02.a(sw.d.class);
    }

    private static final com.transsion.usercenter.profile.f b1(UserMessageFragment userMessageFragment) {
        v0 v02 = new v0(userMessageFragment);
        return (com.transsion.usercenter.profile.f)v02.a(com.transsion.usercenter.profile.f.class);
    }

    private final void c1() {
        Object object;
        Object object2 = LayoutInflater.from(this.getContext());
        int bl = R$layout.user_message_header_layout;
        Object object3 = null;
        this.f = object2 = ((LayoutInflater)object2).inflate(bl, null);
        if (object2 != null) {
            int n8 = R$id.ll_like;
            object2 = (LinearLayoutCompat)((View)object2).findViewById(n8);
        } else {
            object2 = null;
        }
        this.g = object2;
        object2 = this.f;
        if (object2 != null) {
            int n9 = R$id.ll_comment;
            object2 = (LinearLayoutCompat)((View)object2).findViewById(n9);
        } else {
            object2 = null;
        }
        this.h = object2;
        object2 = this.f;
        if (object2 != null) {
            int n10 = R$id.tv_like;
            object2 = (AppCompatTextView)((View)object2).findViewById(n10);
        } else {
            object2 = null;
        }
        this.i = object2;
        object2 = this.f;
        if (object2 != null) {
            int n11 = R$id.tv_comment;
            object3 = object2 = ((View)object2).findViewById(n11);
            object3 = (AppCompatTextView)object2;
        }
        this.j = object3;
        object2 = this.g;
        if (object2 != null) {
            object = new f(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.h) != null) {
            object = new g(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.f) != null) {
            object = this.p0();
            if (object != null) {
                object3 = this.f;
                Intrinsics.e(object3);
                int n12 = 6;
                BaseQuickAdapter.k1((BaseQuickAdapter)object, (View)object3, 0, 0, n12, null);
            }
            if ((object2 = this.p0()) != null) {
                boolean bl2 = true;
                ((BaseQuickAdapter)object2).m1(bl2);
            }
        }
    }

    private static final void d1(UserMessageFragment object, View object2) {
        object2 = TheRouter.c("/profile/user_room_message").K("msgType", "like");
        Context context = ((Fragment)object).requireContext();
        int n8 = 2;
        Navigator.x((Navigator)object2, context, null, n8, null);
        object2 = ((UserMessageFragment)object).i;
        if (object2 != null) {
            int n9 = R$string.profile_like;
            object = ((Fragment)object).getString(n9);
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    private static final void e1(UserMessageFragment object, View object2) {
        object2 = TheRouter.c("/profile/user_room_message").K("msgType", "comment");
        Context context = ((Fragment)object).requireContext();
        int n8 = 2;
        Navigator.x((Navigator)object2, context, null, n8, null);
        object2 = ((UserMessageFragment)object).j;
        if (object2 != null) {
            int n9 = com.transsion.baseui.R$string.name_comments;
            object = ((Fragment)object).getString(n9);
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    public void G0() {
        this.I0(true);
        this.e = "1";
        this.lazyLoadData();
    }

    public String getPageStateLayoutTitle() {
        int n8 = R$string.messages_title_name;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }

    public void initListener() {
        Object object;
        super.initListener();
        BaseQuickAdapter baseQuickAdapter = this.p0();
        if (baseQuickAdapter != null) {
            int n8 = R$id.rlLayout;
            int n9 = R$id.imAvatar;
            int n10 = R$id.tvNickName;
            object = new int[]{n8, n9, n10};
            baseQuickAdapter.l((int[])object);
        }
        if ((baseQuickAdapter = this.p0()) != null) {
            object = new c(this);
            baseQuickAdapter.s1((p6.b)object);
        }
    }

    public void initViewData() {
        super.initViewData();
        this.c1();
        boolean bl = true;
        BaseListFragment.K0(this, null, bl ? 1 : 0, null);
        this.I0(bl);
    }

    public void initViewModel() {
        b0 b02 = this.V0().d();
        Function1 function1 = new h(this);
        UserMessageFragment$b userMessageFragment$b = new UserMessageFragment$b(function1);
        b02.j(this, userMessageFragment$b);
        b02 = this.W0().g();
        function1 = new i(this);
        userMessageFragment$b = new UserMessageFragment$b(function1);
        b02.j(this, userMessageFragment$b);
    }

    public void lazyLoadData() {
        Object object = this.e;
        String string2 = "1";
        boolean bl = Intrinsics.c(object, string2);
        if (bl) {
            object = this.W0();
            ((com.transsion.usercenter.profile.f)object).d();
        }
        object = this.V0();
        string2 = this.e;
        String string3 = UserMessageType.SYSTEM.getValue();
        ((sw.d)object).f(string2, string3);
    }

    public void loadMore() {
        String string2 = this.e;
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
        a a9 = new a(0, 1, null);
        return a9;
    }

    public b newLogViewConfig() {
        b b9 = new b("system_message", false, 2, null);
        return b9;
    }

    public void retryLoadData() {
        this.loadMore();
    }

    public String s0() {
        int n8 = R$string.messages_title_name;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, "getString(...)");
        return string2;
    }
}


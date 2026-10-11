/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.w;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.f0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.DefaultView$DefaultViewStyle;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.CommentBody;
import com.transsion.postdetail.bean.CommentLikeBean;
import com.transsion.postdetail.bean.CommentLikeBody;
import com.transsion.postdetail.bean.CommentListBean;
import com.transsion.postdetail.bean.Pager;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment$a;
import com.transsion.postdetail.comment.CommentDeleteDialogFragment$b;
import com.transsion.postdetail.comment.SocialStatus;
import com.transsion.postdetail.comment.g$a;
import com.transsion.postdetail.comment.g0;
import com.transsion.postdetail.comment.i0;
import com.transsion.postdetail.comment.i0$a;
import com.transsion.postdetail.ui.fragment.CommentFragment$a;
import com.transsion.postdetail.ui.fragment.CommentFragment$b;
import com.transsion.postdetail.ui.fragment.CommentFragment$c;
import com.transsion.postdetail.ui.fragment.CommentFragment$d;
import com.transsion.postdetail.ui.fragment.CommentFragment$e;
import com.transsion.postdetail.ui.fragment.CommentFragment$f;
import com.transsion.postdetail.ui.fragment.CommentFragment$g;
import com.transsion.postdetail.ui.fragment.b;
import com.transsion.postdetail.ui.fragment.c;
import com.transsion.postdetail.ui.fragment.d;
import com.transsion.postdetail.ui.fragment.e;
import com.transsion.postdetail.ui.fragment.f;
import com.transsion.postdetail.ui.fragment.g;
import com.transsion.postdetail.ui.fragment.h;
import com.transsion.postdetail.ui.fragment.i;
import com.transsion.postdetail.ui.fragment.j;
import com.transsion.postdetail.ui.fragment.k;
import com.transsion.postdetail.ui.fragment.l;
import com.transsion.postdetail.ui.fragment.m;
import com.transsion.postdetail.ui.fragment.n;
import com.transsion.postdetail.ui.fragment.o;
import com.transsion.postdetail.viewmodel.CommentViewModel;
import com.transsion.postdetailapi.CommentTopicType;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.ui.SelectImageActivity;
import com.transsion.publish.ui.SelectImageActivity$a;
import com.transsion.upload.bean.UploadFileType;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import ro.a;
import uh.b$a;

public final class CommentFragment
extends BaseFragment
implements i0,
g0,
ep.a {
    public static final CommentFragment$a O;
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private androidx.activity.result.b I;
    private boolean J;
    private Editable K;
    private long L;
    private Function2 M;
    private CommentDeleteDialogFragment N;
    private RecyclerView a;
    private boolean b;
    private com.transsion.postdetail.comment.n c;
    private com.transsion.postdetail.comment.m d;
    private com.transsion.postdetail.util.m e;
    private com.transsion.postdetail.comment.g f;
    private CommentListBean g;
    private CommentViewModel h;
    private Function1 i;
    private String j;
    private String k;
    private int l;
    private int m;
    private long n;
    private boolean o;
    private boolean p;
    private boolean q;
    private CommentBean r;
    private boolean s;
    private int t;
    private long u;
    private final Lazy v;
    private String w;
    private CommentFragment$b x;
    private sj.b y;
    private final Set z;

    static {
        CommentFragment$a commentFragment$a;
        O = commentFragment$a = new CommentFragment$a(null);
    }

    public CommentFragment() {
        int n8;
        LinkedHashSet linkedHashSet = CommentTopicType.POST.getValue();
        this.k = linkedHashSet;
        this.l = n8 = 1;
        this.m = 10;
        this.o = n8;
        linkedHashSet = new LinkedHashSet();
        linkedHashSet = LazyKt.b((Function0)((Object)linkedHashSet));
        this.v = linkedHashSet;
        this.z = linkedHashSet = new LinkedHashSet();
    }

    public static final /* synthetic */ void A0(CommentFragment commentFragment, String string2, String string3) {
        commentFragment.X0(string2, string3);
    }

    private final void B0(CommentListBean iterator) {
        int n8;
        boolean bl;
        Object object;
        Object object2 = this.g;
        this.k1((CommentListBean)object2);
        int n9 = iterator != null && (object2 = ((CommentListBean)((Object)iterator)).getPager()) != null && (object2 = ((Pager)object2).getPerPage()) != null ? (Integer)object2 : 10;
        this.m = n9;
        object2 = this.c;
        int n10 = 0;
        if (object2 != null) {
            object = ((BaseQuickAdapter)object2).h0();
            bl = ((r6.f)object).r();
            if (bl) {
                object = ((BaseQuickAdapter)object2).h0();
                ((r6.f)object).s();
            }
            if (iterator != null && (object = ((CommentListBean)((Object)iterator)).getPager()) != null) {
                object = ((Pager)object).getHasMore();
                Boolean bl2 = Boolean.FALSE;
                bl = Intrinsics.c(object, bl2);
            } else {
                bl = false;
                object = null;
            }
            if (bl) {
                object2 = ((BaseQuickAdapter)object2).h0();
                ((r6.f)object2).t(false);
            }
        }
        n9 = 1;
        if (iterator != null && (iterator = ((CommentListBean)((Object)iterator)).getCommentList()) != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                object = (CommentBean)iterator.next();
                int n11 = this.t;
                int n12 = ((CommentBean)object).getSubCommentCnt() + n9;
                this.t = n11 += n12;
                long l8 = (object = ((CommentBean)object).getCreatedAt()) != null ? (Long)object : 0L;
                this.u = l8;
            }
        }
        if ((iterator = this.c) != null && (n8 = ((BaseQuickAdapter)((Object)iterator)).getItemCount()) == 0) {
            n10 = n9;
        }
        if (n10 != 0) {
            this.showEmpty();
        } else {
            this.F0();
        }
    }

    private final void C0(fp.a object) {
        if ((object = ((fp.a)object).h()) != null) {
            String string2;
            boolean bl = object.isEmpty();
            if (bl) {
                return;
            }
            bl = false;
            this.w = string2 = ((PhotoEntity)object.get(0)).getLocalPath();
            object = (PhotoEntity)object.get(0);
            Object object2 = this.f;
            if (object2 != null && (object2 = ((com.transsion.postdetail.comment.g)object2).h()) != null) {
                ((com.transsion.postdetail.comment.m)object2).w((PhotoEntity)object);
            }
        }
    }

    private final void D0(ArrayList arrayList) {
        boolean bl;
        boolean bl2;
        CommentFragment commentFragment = this;
        Object object = this.g;
        if (!(object == null || object != null && (object = ((CommentListBean)object).getCommentList()) != null && (bl2 = (object = (Collection)object).isEmpty()) == (bl = true) || arrayList == null || (bl2 = arrayList.isEmpty()))) {
            boolean bl3;
            object = arrayList.iterator();
            bl = false;
            int n8 = 0;
            Object object2 = null;
            while (bl3 = object.hasNext()) {
                Object object3;
                Object object4;
                String string2;
                int n9;
                Object object5;
                boolean bl4;
                int n10;
                int n11;
                String string3;
                Object object6 = object.next();
                int n12 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object6 = (CommentBean)object6;
                object2 = commentFragment.g;
                int n13 = -1;
                String string4 = null;
                if (object2 != null && (object2 = ((CommentListBean)object2).getCommentList()) != null) {
                    object2 = ((Iterable)object2).iterator();
                    int n14 = 0;
                    string3 = null;
                    n11 = n13;
                    n10 = n13;
                    while (bl4 = object2.hasNext()) {
                        object5 = object2.next();
                        n9 = n14 + 1;
                        if (n14 < 0) {
                            CollectionsKt.u();
                        }
                        object5 = (CommentBean)object5;
                        string2 = ((CommentBean)object6).getCommentId();
                        object4 = ((CommentBean)object5).getCommentId();
                        int n15 = TextUtils.equals((CharSequence)object4, string2) ? 1 : 0;
                        if (n15 != 0) {
                            n11 = n14;
                        } else if ((object5 = ((CommentBean)object5).getSubComments()) != null) {
                            boolean bl5;
                            object5 = ((Iterable)object5).iterator();
                            n15 = 0;
                            object4 = null;
                            while (bl5 = object5.hasNext()) {
                                object3 = object5.next();
                                int n16 = n15 + 1;
                                if (n15 < 0) {
                                    CollectionsKt.u();
                                }
                                if ((object3 = (CommentBean)object3) != null) {
                                    object3 = ((CommentBean)object3).getCommentId();
                                } else {
                                    bl5 = false;
                                    object3 = null;
                                }
                                bl5 = TextUtils.equals(string2, (CharSequence)object3);
                                if (bl5) {
                                    n11 = n14;
                                    n10 = n15;
                                }
                                n15 = n16;
                            }
                        }
                        n14 = n9;
                    }
                } else {
                    n11 = n13;
                    n10 = n13;
                }
                if (n11 != n13 || n10 != n13) {
                    String string5;
                    int n17;
                    String string6;
                    a$a a$a;
                    if (n11 != n13 && n10 == n13) {
                        object2 = commentFragment.g;
                        if (object2 != null && (object2 = ((CommentListBean)object2).getCommentList()) != null) {
                            n8 = object2.size();
                            object2 = n8;
                        } else {
                            n8 = 0;
                            object2 = null;
                        }
                        Intrinsics.e(object2);
                        n8 = (Integer)object2;
                        if (n8 >= n11) {
                            object2 = commentFragment.g;
                            if (object2 != null && (object2 = ((CommentListBean)object2).getCommentList()) != null) {
                                object2 = (CommentBean)object2.remove(n11);
                            } else {
                                n8 = 0;
                                object2 = null;
                            }
                            a$a = lg.a.a;
                            if (object2 != null) {
                                string4 = ((CommentBean)object2).getContent();
                            }
                            object2 = new StringBuilder();
                            object6 = "remove parentsMsg:";
                            ((StringBuilder)object2).append((String)object6);
                            ((StringBuilder)object2).append(string4);
                            string3 = ((StringBuilder)object2).toString();
                            n9 = 4;
                            string2 = null;
                            string6 = "deleteComment list:";
                            bl4 = false;
                            object5 = null;
                            a$a.f(a$a, string6, string3, false, n9, null);
                        } else {
                            object4 = lg.a.a;
                            n17 = 4;
                            object3 = "deleteComment list:";
                            string5 = "remove parentsMsg: index ";
                            a$a.f((a$a)object4, (String)object3, string5, false, n17, null);
                        }
                    } else {
                        object2 = commentFragment.g;
                        if (object2 != null && (object2 = ((CommentListBean)object2).getCommentList()) != null) {
                            n8 = object2.size();
                            object2 = n8;
                        } else {
                            n8 = 0;
                            object2 = null;
                        }
                        Intrinsics.e(object2);
                        n8 = (Integer)object2;
                        if (n8 >= n11) {
                            object2 = commentFragment.g;
                            if (object2 != null && (object2 = ((CommentListBean)object2).getCommentList()) != null) {
                                object2 = (CommentBean)object2.get(n11);
                            } else {
                                n8 = 0;
                                object2 = null;
                            }
                            if (object2 != null && (object2 = ((CommentBean)object2).getSubComments()) != null) {
                                object2 = (CommentBean)object2.remove(n10);
                            } else {
                                n8 = 0;
                                object2 = null;
                            }
                            a$a = lg.a.a;
                            if (object2 != null) {
                                string4 = ((CommentBean)object2).getContent();
                            }
                            object2 = new StringBuilder();
                            object6 = "remove childMsg:";
                            ((StringBuilder)object2).append((String)object6);
                            ((StringBuilder)object2).append(string4);
                            string3 = ((StringBuilder)object2).toString();
                            n9 = 4;
                            string2 = null;
                            string6 = "deleteComment list:";
                            bl4 = false;
                            object5 = null;
                            a$a.f(a$a, string6, string3, false, n9, null);
                        } else {
                            object4 = lg.a.a;
                            n17 = 4;
                            object3 = "deleteComment list:";
                            string5 = "remove childMsg: index ";
                            a$a.f((a$a)object4, (String)object3, string5, false, n17, null);
                        }
                    }
                }
                n8 = n12;
            }
        }
    }

    private final void F0() {
        Object object = (so.j)this.getMViewBinding();
        if (object != null && (object = ((so.j)object).d) != null) {
            jg.c.g((View)object);
        }
    }

    private static final void H0(CommentFragment commentFragment) {
        commentFragment.R0();
    }

    private final void I0() {
        CommentFragment$d commentFragment$d = new CommentFragment$d(this);
        this.setNetListener(commentFragment$d);
    }

    private static final void J0(CommentFragment object, ActivityResult object2) {
        Object object3 = "it";
        Intrinsics.h(object2, (String)object3);
        int n8 = ((ActivityResult)object2).getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            a$a a$a = lg.a.a;
            int n10 = 4;
            String string2 = "loginStatus";
            String string3 = "\u767b\u5f55\u6210\u529f";
            boolean bl = false;
            a$a.f(a$a, string2, string3, false, n10, null);
            object2 = com.tn.lib.widget.toast.core.h.a;
            object = ((CommentFragment)object).getLoginApi();
            object = object != null ? object.b() : null;
            ((com.tn.lib.widget.toast.core.h)object2).l((CharSequence)object);
        } else {
            object3 = lg.a.a;
            int n11 = 4;
            boolean bl = false;
            String string4 = "loginStatus";
            String string5 = "\u767b\u5f55\u5931\u8d25\u6216\u8005\u53d6\u6d88";
            Object var8_12 = null;
            a$a.f((a$a)object3, string4, string5, false, n11, null);
        }
    }

    private static final Unit K0(CommentFragment commentFragment, qo.b object) {
        boolean bl;
        Serializable serializable;
        commentFragment.hideLoading();
        if (object == null) {
            object = commentFragment.g;
            commentFragment.k1((CommentListBean)object);
            return Unit.a;
        }
        Object object2 = commentFragment.g;
        if (object2 == null) {
            commentFragment.k1((CommentListBean)object2);
            return Unit.a;
        }
        List list2 = null;
        if (object2 != null) {
            serializable = ((qo.b)object).b();
            if (serializable != null) {
                serializable = ((CommentListBean)serializable).getPager();
            } else {
                bl = false;
                serializable = null;
            }
            ((CommentListBean)object2).setPager((Pager)serializable);
        }
        if ((object2 = commentFragment.g) != null && (object2 = ((CommentListBean)object2).getCommentList()) != null) {
            object2 = ((Iterable)object2).iterator();
            while (bl = object2.hasNext()) {
                String string2;
                serializable = (CommentBean)object2.next();
                String string3 = ((CommentBean)serializable).getCommentId();
                boolean bl2 = Intrinsics.c(string3, string2 = ((qo.b)object).a().a());
                if (!bl2) continue;
                if ((object = ((qo.b)object).b()) == null || (object = ((CommentListBean)object).getCommentList()) == null) break;
                object2 = ((CommentBean)serializable).getSubComments();
                if (object2 != null) {
                    object2 = (Collection)object2;
                    list2 = CollectionsKt.U0((Collection)object2);
                }
                if (list2 != null) {
                    object = (Collection)object;
                    list2.addAll(object);
                }
                ((CommentBean)serializable).setSubComments(list2);
                break;
            }
        }
        object = commentFragment.g;
        commentFragment.k1((CommentListBean)object);
        return Unit.a;
    }

    private static final Unit L0(CommentFragment object, CommentBean object2) {
        int n8 = 1;
        int n9 = 0;
        Object object3 = null;
        ((CommentFragment)object).s = false;
        Object object4 = ((CommentFragment)object).f;
        if (object4 != null) {
            ((com.transsion.postdetail.comment.g)object4).f();
        }
        if (object2 == null) {
            object = uh.b.a;
            int n10 = R$string.comment_failed;
            ((b$a)object).d(n10);
            return Unit.a;
        }
        object4 = uh.b.a;
        int n11 = R$string.comment_success;
        ((b$a)object4).d(n11);
        object4 = ((CommentFragment)object).f;
        if (object4 != null && (object4 = ((com.transsion.postdetail.comment.g)object4).h()) != null && (object4 = ((com.transsion.postdetail.comment.m)object4).h()) != null) {
            object4.clear();
        }
        if ((object4 = ((CommentFragment)object).f) != null && (object4 = ((com.transsion.postdetail.comment.g)object4).h()) != null) {
            ((com.transsion.postdetail.comment.m)object4).u();
        }
        if ((object4 = ((CommentFragment)object).f) != null) {
            ((w)object4).dismiss();
        }
        object4 = ((CommentFragment)object).r;
        long l8 = 1L;
        if (object4 == null) {
            object4 = ((CommentFragment)object).g;
            if (object4 == null) {
                Pager pager;
                Object object5 = new CommentBean[n8];
                object5[0] = object2;
                object3 = CollectionsKt.h(object5);
                Boolean bl = Boolean.FALSE;
                n11 = 10;
                Integer n12 = n11;
                Integer n13 = n8;
                String string2 = "2";
                String string3 = "1";
                object5 = pager;
                pager = new Pager(bl, string2, string3, n12, n13);
                ((CommentFragment)object).g = object4 = new CommentListBean((List)object3, pager);
            } else {
                long l9;
                if (object4 != null) {
                    List<CommentBean> list2;
                    if (object4 == null || (list2 = ((CommentListBean)object4).getCommentList()) == null) {
                        list2 = new List<CommentBean>();
                    }
                    list2.add(0, (CommentBean)object2);
                    ((CommentListBean)object4).setCommentList(list2);
                }
                ((CommentFragment)object).n = l9 = ((CommentFragment)object).n + l8;
            }
            super.j1();
            object3 = ((CommentFragment)object).g;
            super.k1((CommentListBean)object3);
            object3 = ((CommentFragment)object).a;
            if (object3 != null) {
                object4 = new c((CommentFragment)object);
                ((View)object3).post((Runnable)object4);
            }
        } else {
            long l10;
            ((CommentFragment)object).n = l10 = ((CommentFragment)object).n + l8;
            object4 = ((CommentFragment)object).g;
            if (object4 != null && (object4 = ((CommentListBean)object4).getCommentList()) != null) {
                object4 = ((Iterable)object4).iterator();
                block0: while ((n11 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                    String string4;
                    Object object6 = (CommentBean)object4.next();
                    String string5 = ((CommentBean)object6).getCommentId();
                    int n14 = Intrinsics.c(string5, string4 = ((CommentBean)object2).getRootCommentId());
                    if (n14 == 0) continue;
                    object4 = ((CommentBean)object6).getSubComments();
                    if (object4 != null) {
                        object4.add(object2);
                    }
                    int n15 = ((CommentBean)object6).getSubCommentCnt() + n8;
                    ((CommentBean)object6).setSubCommentCnt(n15);
                    super.j1();
                    object4 = ((CommentFragment)object).g;
                    super.k1((CommentListBean)object4);
                    object4 = ((CommentFragment)object).c;
                    if (object4 == null || (object4 = ((BaseQuickAdapter)object4).getData()) == null) break;
                    object4 = ((Iterable)object4).iterator();
                    while ((n11 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                        object6 = object4.next();
                        n14 = n9 + 1;
                        if (n9 < 0) {
                            CollectionsKt.u();
                        }
                        if ((n11 = (int)(Intrinsics.c(object6 = (n6.a)object6, object2) ? 1 : 0)) != 0) {
                            object4 = ((CommentFragment)object).a;
                            if (object4 == null) break block0;
                            object6 = new d((CommentFragment)object, n9);
                            ((View)object4).post((Runnable)object6);
                            break block0;
                        }
                        n9 = n14;
                    }
                    break block0;
                }
            }
        }
        object3 = ty.b.a.a();
        if ((object2 = ((CommentBean)object2).getCommentId()) == null) {
            object2 = "";
        }
        object4 = String.valueOf(((CommentFragment)object).n);
        object = ((CommentFragment)object).j;
        ((ty.b)object3).d(n8, (String)object2, (String)object4, (String)object);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void M0(CommentFragment object) {
        try {
            object = ((CommentFragment)object).a;
            if (object == null) return;
            if ((object = ((RecyclerView)object).getLayoutManager()) == null) return;
            ((RecyclerView$m)object).scrollToPosition(0);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void N0(CommentFragment object, int n8) {
        try {
            object = ((CommentFragment)object).a;
            if (object == null) return;
            if ((object = ((RecyclerView)object).getLayoutManager()) == null) return;
            ((RecyclerView$m)object).scrollToPosition(n8);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static final Unit O0(CommentLikeBean commentLikeBean) {
        return Unit.a;
    }

    private static final Unit P0(CommentFragment commentFragment, BaseDto object) {
        object = object != null ? (String)((BaseDto)object).getData() : null;
        commentFragment.E0((String)object);
        return Unit.a;
    }

    private static final Unit Q0(CommentFragment object, CommentListBean object2) {
        int n8;
        Object object3;
        ((CommentFragment)object).hideLoading();
        if (object2 == null && ((object3 = ((CommentFragment)object).c) == null || object3 != null && (n8 = ((BaseQuickAdapter)object3).getItemCount()) == 0) && (n8 = (int)(((nh.m)(object3 = nh.m.a)).e() ? 1 : 0)) == 0) {
            ((CommentFragment)object).f1();
            object2 = ((CommentFragment)object).c;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).h0()) != null) {
                ((r6.f)object2).s();
            }
            if ((object = ((CommentFragment)object).i) != null) {
                object2 = Boolean.FALSE;
                object.invoke(object2);
            }
            return Unit.a;
        }
        object3 = ((CommentFragment)object).j;
        ((CommentFragment)object).a1((String)object3, (CommentListBean)object2);
        ((CommentFragment)object).B0((CommentListBean)object2);
        object = ((CommentFragment)object).i;
        if (object != null) {
            object2 = Boolean.TRUE;
            object.invoke(object2);
        }
        return Unit.a;
    }

    private final void R0() {
        CommentViewModel commentViewModel = this.h;
        if (commentViewModel != null) {
            int n8;
            String string2 = this.j;
            if (string2 == null) {
                string2 = "";
            }
            String string3 = this.k;
            this.l = n8 = this.l + 1;
            String string4 = String.valueOf(n8);
            int n9 = this.m;
            String string5 = "";
            String string6 = "0";
            commentViewModel.h(string2, string3, string6, string4, n9, string5);
        }
    }

    private final void S0(String string2) {
    }

    private static final ILoginApi T0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final Unit U0(CommentFragment commentFragment, fp.a a9) {
        int n8;
        Intrinsics.h(a9, "it");
        Integer n9 = a9.e();
        if (n9 != null && (n8 = n9.intValue()) == 0) {
            commentFragment.C0(a9);
        }
        return Unit.a;
    }

    private static final Unit V0(CommentBody commentBody, CommentFragment object, String object2, String string2) {
        Intrinsics.h(object2, "data");
        Object object3 = "bucket";
        Intrinsics.h(string2, (String)object3);
        int n8 = object2.length();
        if (n8 > 0) {
            object3 = commentBody.getImageList();
            if (object3 != null) {
                object3.clear();
            }
            if ((object3 = commentBody.getImageList()) != null) {
                object3.add(object2);
            }
            commentBody.setBucket(string2);
            object2 = ((CommentFragment)object).h;
            if (object2 != null) {
                object = ((CommentFragment)object).k;
                ((CommentViewModel)object2).s((String)object, commentBody);
            }
        }
        return Unit.a;
    }

    private final void W0() {
        com.transsion.postdetail.util.m m8 = this.e;
        if (m8 == null) {
            this.e = m8 = new com.transsion.postdetail.util.m();
        }
        if ((m8 = this.e) != null) {
            FragmentActivity fragmentActivity = this.getActivity();
            CommentFragment$e commentFragment$e = new CommentFragment$e(this);
            m8.d(fragmentActivity, commentFragment$e);
        }
    }

    private final void X0(String string2, String string3) {
        int n8;
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("module_name", string2);
        string2 = this.j;
        String string4 = "";
        if (string2 == null) {
            string2 = string4;
        }
        String string5 = "post_id";
        hashMap.put(string5, string2);
        if (string3 == null) {
            string3 = string4;
        }
        hashMap.put("comment_id", string3);
        string2 = this.B;
        if (string2 != null && (n8 = string2.length()) != 0) {
            string2 = this.B;
            Intrinsics.e(string2);
            string3 = "page_from";
            hashMap.put(string3, string2);
        }
        if ((string2 = this.C) != null) {
            string3 = "track_id";
            hashMap.put(string3, string2);
        }
        if ((string2 = this.D) != null) {
            string3 = "parent_track_id";
            hashMap.put(string3, string2);
        }
        if ((string2 = this.E) != null) {
            string3 = "parent_content_id";
            hashMap.put(string3, string2);
        }
        if ((string2 = this.F) != null) {
            string3 = "content_id";
            hashMap.put(string3, string2);
        }
        if ((string2 = this.G) == null) {
            n8 = this.p ? 1 : 0;
            string2 = n8 != 0 ? "post_detail" : "postdetail_video";
        }
        com.transsion.baselib.helper.a.a.i(string2, hashMap);
    }

    static /* synthetic */ void Y0(CommentFragment commentFragment, String string2, String string3, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string3 = "";
        }
        commentFragment.X0(string2, string3);
    }

    public static /* synthetic */ Unit a0(CommentFragment commentFragment, CommentListBean commentListBean) {
        return CommentFragment.Q0(commentFragment, commentListBean);
    }

    private final void a1(String iterator, CommentListBean serializable) {
        Object object = this.g;
        if (object == null) {
            this.j = iterator;
            this.g = serializable;
        } else if (serializable != null && (iterator = ((CommentListBean)serializable).getCommentList()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                serializable = (CommentBean)iterator.next();
                object = this.c;
                if (object != null && (object = ((com.transsion.postdetail.comment.n)object).G1()) != null) {
                    boolean bl2;
                    boolean bl3;
                    String string2;
                    if (serializable != null) {
                        string2 = ((CommentBean)serializable).getCommentId();
                    } else {
                        bl3 = false;
                        string2 = null;
                    }
                    if ((bl2 = object.containsKey(string2)) == (bl3 = true)) continue;
                }
                if ((object = this.g) == null || (object = ((CommentListBean)object).getCommentList()) == null) continue;
                object.add(serializable);
            }
        }
    }

    public static /* synthetic */ void b0(CommentFragment commentFragment, int n8) {
        CommentFragment.N0(commentFragment, n8);
    }

    public static /* synthetic */ void c0(CommentFragment commentFragment, View view) {
        CommentFragment.g1(commentFragment, view);
    }

    private final boolean checkLogin() {
        int n8;
        Object object = this.getLoginApi();
        boolean bl = true;
        if (object != null && (n8 = object.a()) == 0) {
            Object object2 = this.I;
            if (object2 == null) {
                this.J = bl;
            }
            if ((n8 = this.isAdded()) != 0 && (n8 = this.isDetached()) == 0 && (n8 = this.isRemoving()) == 0) {
                androidx.activity.result.b b9 = this.I;
                if (b9 != null) {
                    object2 = this.requireContext();
                    Intrinsics.g(object2, "requireContext(...)");
                    object = object.o((Context)object2);
                    n8 = R$string.comment_login_title;
                    object2 = this.getString(n8);
                    String string2 = "title_name";
                    ((Intent)object).putExtra(string2, (String)object2);
                    b9.a(object);
                }
                return false;
            }
        }
        return bl;
    }

    public static /* synthetic */ void d0(CommentFragment commentFragment, ActivityResult activityResult) {
        CommentFragment.J0(commentFragment, activityResult);
    }

    public static /* synthetic */ void e0(CommentFragment commentFragment) {
        CommentFragment.M0(commentFragment);
    }

    private static final void e1(CommentFragment object, DialogInterface object2) {
        boolean bl = object2 instanceof com.transsion.postdetail.comment.g;
        if (bl) {
            object2 = (object2 = ((com.transsion.postdetail.comment.g)object2).h()) != null ? ((com.transsion.postdetail.comment.m)object2).h() : null;
            ((CommentFragment)object).K = object2;
            a$a a$a = lg.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("text=");
            ((StringBuilder)object).append(object2);
            String string2 = ((StringBuilder)object).toString();
            int n8 = 4;
            String string3 = "CommentFragment";
            a$a.f(a$a, string3, string2, false, n8, null);
        }
    }

    public static /* synthetic */ Unit f0(CommentFragment commentFragment, qo.b b9) {
        return CommentFragment.K0(commentFragment, b9);
    }

    private final void f1() {
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            int n8;
            Object object = LayoutInflater.from(this.requireContext());
            int n9 = R$layout.post_detail_no_comment;
            int n10 = 0;
            TextView textView = null;
            object = ((LayoutInflater)object).inflate(n9, null);
            n9 = 0;
            Object object2 = null;
            if (object != null && (textView = (TextView)((View)object).findViewById(n10 = R$id.tv_status)) != null) {
                n8 = R$string.base_net_err;
                textView.setText(n8);
                n8 = 0x41400000;
                float f9 = 12.0f;
                textView.setTextSize(f9);
                textView.setVisibility(0);
            }
            if (object != null && (textView = (TextView)((View)object).findViewById(n10 = R$id.tv_retry)) != null) {
                n8 = R$string.comment_retry;
                textView.setText(n8);
                textView.setVisibility(0);
                object2 = new h(this);
                textView.setOnClickListener((View.OnClickListener)object2);
            }
            if ((object2 = this.c) != null) {
                Intrinsics.e(object);
                ((BaseQuickAdapter)object2).Y0((View)object);
            }
        }
    }

    public static /* synthetic */ Unit g0(CommentFragment commentFragment, CommentBean commentBean) {
        return CommentFragment.L0(commentFragment, commentBean);
    }

    private static final void g1(CommentFragment object, View object2) {
        object2 = nh.m.a;
        boolean n8 = ((nh.m)object2).e();
        if (!n8) {
            object = uh.b.a;
            int n9 = R$string.base_net_err;
            ((b$a)object).d(n9);
        } else {
            super.loadData();
            object2 = "retry";
            int n10 = 2;
            CommentFragment.Y0((CommentFragment)object, (String)object2, null, n10, null);
        }
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.v.getValue();
    }

    public static /* synthetic */ Unit h0(CommentFragment commentFragment, fp.a a9) {
        return CommentFragment.U0(commentFragment, a9);
    }

    private final void h1() {
        f0.b(300L);
    }

    public static /* synthetic */ Unit i0(CommentBody commentBody, CommentFragment commentFragment, String string2, String string3) {
        return CommentFragment.V0(commentBody, commentFragment, string2, string3);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void i1(String string2) {
        Object object;
        Object object2;
        Object object3;
        String string3;
        CommentFragment commentFragment;
        block10: {
            long l8;
            int n8;
            block12: {
                a$a a$a;
                String string4;
                boolean bl;
                block13: {
                    block11: {
                        Object object4;
                        Object object5;
                        commentFragment = this;
                        string3 = string2;
                        object3 = new ArrayList();
                        object2 = this.c;
                        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                            object2 = ((Iterable)object2).iterator();
                            while (bl = object2.hasNext()) {
                                object = (n6.a)object2.next();
                                n8 = object instanceof CommentBean;
                                if (n8 == 0) continue;
                                object5 = object;
                                object5 = (CommentBean)object;
                                object4 = ((CommentBean)object5).getCommentId();
                                boolean bl2 = TextUtils.equals((CharSequence)object4, string3);
                                if (bl2) {
                                    ((ArrayList)object3).add(object);
                                }
                                if ((n8 = TextUtils.equals((CharSequence)(object5 = ((CommentBean)object5).getRootCommentId()), string3)) == 0) continue;
                                ((ArrayList)object3).add(object);
                            }
                        }
                        object4 = lg.a.a;
                        String string5 = object3.toString();
                        object2 = "toString(...)";
                        Intrinsics.g(string5, object2);
                        int n9 = 4;
                        string4 = null;
                        String string6 = "deleteComment list:";
                        a$a = null;
                        a$a.f((a$a)object4, string6, string5, false, n9, null);
                        boolean bl3 = object3.isEmpty();
                        if (bl3) break block10;
                        commentFragment.b = bl3 = true;
                        object2 = object3.iterator();
                        while (bl = object2.hasNext()) {
                            object = (CommentBean)object2.next();
                            object5 = commentFragment.c;
                            if (object5 == null || (object5 = ((BaseQuickAdapter)object5).getData()) == null) continue;
                            object5.remove(object);
                        }
                        object2 = commentFragment.c;
                        bl = false;
                        object = null;
                        if (object2 != null) {
                            object2 = ((BaseQuickAdapter)object2).getData();
                        } else {
                            bl3 = false;
                            object2 = null;
                        }
                        l8 = 0L;
                        if (object2 == null) break block11;
                        object2 = commentFragment.c;
                        if (object2 != null) {
                            object = ((BaseQuickAdapter)object2).getData();
                        }
                        if ((object = (Collection)object) == null || (bl3 = object.isEmpty())) break block11;
                        object2 = commentFragment.c;
                        if (object2 == null || (object2 = ((BaseQuickAdapter)object2).getData()) == null) break block12;
                        object2 = ((Iterable)object2).iterator();
                        break block13;
                    }
                    commentFragment.u = l8;
                    a$a a$a2 = lg.a.a;
                    int n10 = 4;
                    String string7 = "deleteComment list:";
                    String string8 = "mCommentExpandAdapter null";
                    a$a.f(a$a2, string7, string8, false, n10, null);
                    break block12;
                }
                while (bl = object2.hasNext()) {
                    object = (n6.a)object2.next();
                    boolean bl4 = object instanceof CommentBean;
                    if (!bl4) continue;
                    long l9 = (object = ((CommentBean)object).getCreatedAt()) != null ? (Long)object : l8;
                    commentFragment.u = l9;
                    a$a = lg.a.a;
                    object = new StringBuilder();
                    ((StringBuilder)object).append("mCommentExpandAdapter createdTime:");
                    ((StringBuilder)object).append(l9);
                    string4 = ((StringBuilder)object).toString();
                    int n11 = 4;
                    String string9 = "deleteComment list:";
                    a$a.f(a$a, string9, string4, false, n11, null);
                }
            }
            if ((object2 = commentFragment.c) != null) {
                ((RecyclerView$Adapter)object2).notifyDataSetChanged();
            }
            long l10 = commentFragment.n;
            n8 = ((ArrayList)object3).size();
            l8 = n8;
            commentFragment.n = l10 -= l8;
            this.j1();
            commentFragment.D0((ArrayList)object3);
        }
        object3 = ty.b.a.a();
        if (string3 == null) {
            string3 = "";
        }
        object2 = String.valueOf(commentFragment.n);
        object = commentFragment.j;
        ((ty.b)object3).d(2, string3, (String)object2, (String)object);
    }

    private final void initAdapter() {
        Object object = this.c;
        if (object == null) {
            object = this.getContext();
            if (object == null) {
                return;
            }
            Object object2 = new com.transsion.postdetail.comment.n(this);
            Object object3 = ((BaseQuickAdapter)object2).h0();
            boolean bl = true;
            ((r6.f)object3).z(bl);
            ((r6.f)object3).y(bl);
            i i8 = new i(this);
            ((r6.f)object3).D(i8);
            this.c = object2;
            object2 = this.a;
            if (object2 != null) {
                object3 = new LinearLayoutManager((Context)object);
                ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
            }
            if ((object = this.a) != null) {
                object2 = this.c;
                ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            }
            if ((object = this.a) != null) {
                object2 = new com.transsion.postdetail.comment.u();
                ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
            }
        }
    }

    private final void initExposureHelper() {
        int n8;
        Object object = this.y;
        if (object != null) {
            return;
        }
        object = this.G;
        if (object == null) {
            n8 = this.p;
            object = n8 != 0 ? "post_detail" : "postdetail_video";
        }
        CommentFragment$c commentFragment$c = new CommentFragment$c(this, (String)object);
        int n9 = 4;
        float f9 = 0.6f;
        sj.b b9 = new sj.b(f9, commentFragment$c, false, n9, null);
        n8 = 2;
        b9.n(n8);
        this.y = b9;
        object = this.a;
        if (object != null) {
            Intrinsics.e(b9);
            ((RecyclerView)object).addOnScrollListener(b9);
        }
    }

    private final void initViewModel() {
        Object object = new v0(this);
        object = (CommentViewModel)((v0)object).a(CommentViewModel.class);
        b0 b02 = ((CommentViewModel)object).k();
        u u8 = this.getViewLifecycleOwner();
        Function1 function1 = new k(this);
        o o8 = new o(function1);
        b02.j(u8, o8);
        b02 = ((CommentViewModel)object).l();
        u8 = this.getViewLifecycleOwner();
        function1 = new l(this);
        o8 = new o(function1);
        b02.j(u8, o8);
        b02 = ((CommentViewModel)object).n();
        u8 = this.getViewLifecycleOwner();
        function1 = new m(this);
        o8 = new o(function1);
        b02.j(u8, o8);
        b02 = ((CommentViewModel)object).m();
        u8 = this.getViewLifecycleOwner();
        function1 = new n();
        o8 = new o(function1);
        b02.j(u8, o8);
        b02 = ((CommentViewModel)object).j();
        u8 = this.getViewLifecycleOwner();
        function1 = new b(this);
        o8 = new o(function1);
        b02.j(u8, o8);
        this.h = object;
    }

    public static /* synthetic */ void j0(CommentFragment commentFragment) {
        CommentFragment.H0(commentFragment);
    }

    private final void j1() {
        Object object;
        Object object2;
        int n8;
        int n9 = 1;
        String string2 = null;
        Object object3 = (so.j)this.getMViewBinding();
        if (object3 != null && (object3 = ((so.j)object3).e) != null) {
            n8 = this.p;
            if (n8 != 0) {
                n8 = 8;
            } else {
                n8 = 0;
                object2 = null;
            }
            ((View)object3).setVisibility(n8);
        }
        if ((object3 = (so.j)this.getMViewBinding()) != null && (object3 = ((so.j)object3).e) != null) {
            object2 = StringCompanionObject.a;
            n8 = R$string.comments;
            object2 = this.getString(n8);
            Intrinsics.g(object2, "getString(...)");
            long l8 = this.n;
            String string3 = com.transsion.baseui.util.j.a(l8);
            Object[] objectArray = new Object[n9];
            objectArray[0] = string3;
            object = Arrays.copyOf(objectArray, n9);
            object = String.format((String)object2, object);
            string2 = "format(...)";
            Intrinsics.g(object, string2);
            ((TextView)object3).setText((CharSequence)object);
        }
        if ((object = this.x) != null) {
            long l9 = this.n;
            object.a(l9);
        }
    }

    public static /* synthetic */ void k0(CommentFragment commentFragment, DialogInterface dialogInterface) {
        CommentFragment.e1(commentFragment, dialogInterface);
    }

    private final void k1(CommentListBean commentListBean) {
        this.initAdapter();
        com.transsion.postdetail.comment.n n8 = this.c;
        if (n8 != null) {
            n8.K1(commentListBean);
        }
    }

    public static /* synthetic */ Unit l0(CommentFragment commentFragment, BaseDto baseDto) {
        return CommentFragment.P0(commentFragment, baseDto);
    }

    private final void l1(String string2, Function2 function2) {
        cw.c c9 = cw.c.a;
        UploadFileType uploadFileType = UploadFileType.OBJECT_NAME_IMAGE;
        CommentFragment$g commentFragment$g = new CommentFragment$g(function2);
        c9.f(string2, uploadFileType, true, commentFragment$g);
    }

    private final void loadData() {
        int n8;
        Object object = this.g;
        if (object == null && ((object = this.c) == null || object != null && (n8 = ((BaseQuickAdapter)object).getItemCount()) == 0) && (n8 = (int)(((nh.m)(object = nh.m.a)).e() ? 1 : 0)) == 0) {
            this.f1();
            return;
        }
        this.startLoading();
        CommentViewModel commentViewModel = this.h;
        if (commentViewModel != null) {
            object = this.j;
            Object object2 = "";
            if (object == null) {
                object = object2;
            }
            String string2 = this.k;
            int n9 = this.l;
            String string3 = String.valueOf(n9);
            int n10 = this.m;
            String string4 = this.A;
            Object object3 = string4 == null ? object2 : string4;
            string4 = "0";
            object2 = object;
            commentViewModel.h((String)object, string2, string4, string3, n10, (String)object3);
        }
    }

    public static /* synthetic */ ILoginApi m0() {
        return CommentFragment.T0();
    }

    public static /* synthetic */ Unit n0(CommentLikeBean commentLikeBean) {
        return CommentFragment.O0(commentLikeBean);
    }

    public static final /* synthetic */ String o0(CommentFragment commentFragment) {
        return commentFragment.H;
    }

    public static final /* synthetic */ Set p0(CommentFragment commentFragment) {
        return commentFragment.z;
    }

    public static final /* synthetic */ com.transsion.postdetail.comment.g q0(CommentFragment commentFragment) {
        return commentFragment.f;
    }

    public static final /* synthetic */ com.transsion.postdetail.comment.n r0(CommentFragment commentFragment) {
        return commentFragment.c;
    }

    public static final /* synthetic */ String s0(CommentFragment commentFragment) {
        return commentFragment.B;
    }

    private final void showEmpty() {
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            Object object = this.requireContext();
            Intrinsics.g(object, "requireContext(...)");
            DefaultView defaultView = new DefaultView((Context)object);
            object = DefaultView$DefaultViewStyle.STYLE_IMAGE_DES;
            defaultView.setStyle((DefaultView$DefaultViewStyle)((Object)object));
            int n8 = R$string.comment_empty;
            object = this.getString(n8);
            String string2 = "getString(...)";
            Intrinsics.g(object, string2);
            defaultView.setDescText((CharSequence)object);
            n8 = R$drawable.icon_comment_empty;
            defaultView.setDefaultImage(n8);
            float f9 = 250.0f;
            n8 = a0.a(f9);
            defaultView.setMinimumHeight(n8);
            object = this.c;
            if (object != null) {
                ((BaseQuickAdapter)object).Y0(defaultView);
            }
        }
    }

    public static final /* synthetic */ String t0(CommentFragment commentFragment) {
        return commentFragment.E;
    }

    public static final /* synthetic */ String u0(CommentFragment commentFragment) {
        return commentFragment.D;
    }

    public static final /* synthetic */ String v0(CommentFragment commentFragment) {
        return commentFragment.j;
    }

    public static final /* synthetic */ String w0(CommentFragment commentFragment) {
        return commentFragment.C;
    }

    public static final /* synthetic */ String x0(CommentFragment commentFragment) {
        return commentFragment.F;
    }

    public static final /* synthetic */ boolean y0(CommentFragment commentFragment) {
        return commentFragment.q;
    }

    public static final /* synthetic */ void z0(CommentFragment commentFragment) {
        commentFragment.loadData();
    }

    public void E() {
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            SelectImageActivity$a selectImageActivity$a = SelectImageActivity.q;
            Context context = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(context, string2);
            int n8 = 1;
            selectImageActivity$a.a(context, 0, n8, null);
        }
    }

    public final void E0(String string2) {
        block2: {
            try {
                this.i1(string2);
            }
            catch (Exception exception) {
                String string3 = exception.getMessage();
                if (string3 == null) break block2;
                a$a a$a = lg.a.a;
                int n8 = 4;
                String string4 = "deleteComment";
                a$a.f(a$a, string4, string3, false, n8, null);
            }
        }
    }

    public void G(CommentBean commentBean) {
        boolean bl;
        Object object = this.d;
        if (object != null) {
            object = ((com.transsion.postdetail.comment.m)object).i();
        } else {
            bl = false;
            object = null;
        }
        if (object != null) {
            object = ((CommentBean)object).getCommentId();
        } else {
            bl = false;
            object = null;
        }
        String string2 = commentBean != null ? commentBean.getCommentId() : null;
        bl = Intrinsics.c(object, string2);
        if (!bl) {
            object = this.d;
            if (object != null) {
                ((com.transsion.postdetail.comment.m)object).t();
            }
            if ((object = this.d) != null) {
                ((com.transsion.postdetail.comment.m)object).v(commentBean);
            }
        }
        this.d1(commentBean);
        CommentFragment.Y0(this, "reply", null, 2, null);
    }

    public so.j G0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = so.j.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void P(CommentBean commentBean) {
        this.c1(commentBean);
    }

    public void Q(CommentBean object) {
        String string2 = "\u8df3\u8f6c\u4e2a\u4eba\u9875\u9762";
        this.S0(string2);
        int n8 = 2;
        if (object != null && (object = ((CommentBean)object).getUid()) != null) {
            Object object2 = TheRouter.c("/profile/user_profile");
            String string3 = "userId";
            object = ((Navigator)object2).K(string3, (String)object);
            object2 = this.requireContext();
            Navigator.x((Navigator)object, (Context)object2, null, n8, null);
        }
        CommentFragment.Y0(this, "avatar_comment", null, n8, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void S(Editable editable, CommentBean commentBean) {
        boolean bl;
        Object object;
        boolean bl2;
        int n8;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        Object object7;
        CommentFragment commentFragment;
        block14: {
            block13: {
                block12: {
                    block11: {
                        int n9;
                        long l8;
                        commentFragment = this;
                        object7 = commentBean;
                        int n10 = this.s;
                        if (n10 != 0) {
                            object7 = uh.b.a;
                            n10 = R$string.loding;
                            ((b$a)object7).d(n10);
                            return;
                        }
                        object6 = commentBean == null ? "main" : ((n10 = (int)(commentBean.isSubComment() ? 1 : 0)) != 0 ? "reply_reply" : "main_reply");
                        String string2 = object6;
                        object5 = com.transsion.postdetail.helper.a.a;
                        object6 = commentFragment.j;
                        object4 = "";
                        Object object8 = object6 == null ? object4 : object6;
                        object6 = commentFragment.G;
                        if (object6 == null) {
                            n10 = commentFragment.p ? 1 : 0;
                            object6 = n10 != 0 ? "post_detail" : "postdetail_video";
                        }
                        object3 = object6;
                        String string3 = commentFragment.B;
                        String string4 = commentFragment.C;
                        String string5 = commentFragment.D;
                        String string6 = commentFragment.E;
                        String string7 = commentFragment.F;
                        String string8 = commentFragment.H;
                        object2 = "comment_post";
                        ((com.transsion.postdetail.helper.a)object5).h((String)object8, (String)object2, (String)object6, string3, string2, string4, string5, string6, string7, string8);
                        commentFragment.r = object7;
                        commentFragment.L = l8 = SystemClock.elapsedRealtime();
                        commentFragment.S0("\u53d1\u8868\u8bc4\u8bba");
                        object6 = commentFragment.f;
                        object5 = null;
                        if (object6 != null && (object6 = ((com.transsion.postdetail.comment.g)object6).h()) != null) {
                            object6 = ((com.transsion.postdetail.comment.m)object6).j();
                        } else {
                            n10 = 0;
                            object6 = null;
                        }
                        if (editable != null) {
                            object5 = StringsKt.n1(editable);
                        }
                        n8 = 1;
                        if ((object5 == null || (n9 = object5.length()) == 0) && object6 != null && (n9 = (int)(object6.isEmpty() ? 1 : 0)) == n8) {
                            object7 = uh.b.a;
                            n10 = R$string.comment_empty_tips;
                            ((b$a)object7).d(n10);
                            return;
                        }
                        object2 = nh.m.a;
                        n9 = ((nh.m)object2).e() ? 1 : 0;
                        if (n9 == 0) {
                            object7 = uh.b.a;
                            n10 = R$string.check_error;
                            ((b$a)object7).d(n10);
                            return;
                        }
                        n9 = this.checkLogin() ? 1 : 0;
                        if (n9 == 0) {
                            return;
                        }
                        object2 = "0";
                        if (object7 == null) break block11;
                        object3 = commentBean.getRootCommentId();
                        bl2 = Intrinsics.c(object3, object2);
                        if (!bl2) break block12;
                        object3 = commentBean.getCommentId();
                        if (object3 != null) break block13;
                    }
                    object = object2;
                    break block14;
                }
                object3 = commentBean.getRootCommentId();
            }
            object = object3;
        }
        Object object9 = object7 == null || (bl2 = Intrinsics.c(object3 = commentBean.getRootCommentId(), object2)) || (object3 = commentBean.getCommentId()) == null ? object2 : object3;
        String string9 = String.valueOf(object5);
        Object object10 = object7 != null && (object7 = commentBean.getUid()) != null ? object7 : object2;
        object7 = commentFragment.j;
        ArrayList arrayList = new ArrayList();
        String string10 = "";
        String string11 = "POST";
        object3 = new CommentBody(string9, (String)object, (String)object9, (String)object10, (String)object7, arrayList, string10, string11);
        commentFragment.s = n8;
        object7 = commentFragment.f;
        if (object7 != null) {
            ((com.transsion.postdetail.comment.g)object7).l();
        }
        object7 = object6;
        object7 = (Collection)object6;
        if (object7 != null && !(bl = object7.isEmpty())) {
            bl = false;
            object7 = ((PhotoEntity)object6.get(0)).getLocalPath();
            if (object7 != null) {
                object4 = object7;
            }
            object7 = new e((CommentBody)object3, commentFragment);
            commentFragment.l1((String)object4, (Function2)object7);
            return;
        }
        object7 = commentFragment.h;
        if (object7 == null) return;
        object6 = commentFragment.k;
        ((CommentViewModel)object7).s((String)object6, (CommentBody)object3);
    }

    public void T(qo.a a9, int n8) {
        Intrinsics.h(a9, "info");
        this.S0("\u52a0\u8f7d\u66f4\u591a");
        CommentViewModel commentViewModel = this.h;
        if (commentViewModel != null) {
            String string2 = this.k;
            int n9 = a9.c();
            String string3 = String.valueOf(n9);
            int n10 = this.m;
            commentViewModel.p(a9, string2, string3, n10);
        }
    }

    public final void Z0(Function2 function2) {
        Intrinsics.h(function2, "callback");
        this.M = function2;
    }

    public void afterTextChanged(Editable editable) {
        i0$a.a(this, editable);
    }

    public final void b1(CommentFragment$b commentFragment$b) {
        this.x = commentFragment$b;
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
        i0$a.b(this, charSequence, n8, n9, n10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c1(CommentBean object) {
        Exception exception2;
        block11: {
            block10: {
                boolean bl;
                Object object2;
                String string2 = "commentDelete";
                if (object == null) {
                    return;
                }
                Object object3 = ((CommentBean)object).getContent();
                Object object4 = null;
                if (object3 != null) {
                    object2 = CommentDeleteDialogFragment.o;
                    String string3 = ((CommentBean)object).getCommentId();
                    String string4 = this.k;
                    object3 = ((CommentDeleteDialogFragment$a)object2).a(string3, string4, (String)object3);
                } else {
                    bl = false;
                    object3 = null;
                }
                this.N = object3;
                try {
                    boolean bl2;
                    boolean bl3;
                    bl = this.isAdded();
                    if (!bl || (object3 = this.getChildFragmentManager()) == null) break block10;
                    ((FragmentManager)object3).g0();
                    object2 = this.N;
                    if (object2 != null && (bl3 = ((Fragment)object2).isAdded()) == (bl2 = true)) {
                        return;
                    }
                }
                catch (Exception exception2) {
                    break block11;
                }
                object2 = ((FragmentManager)object3).k0(string2);
                if (object2 != null) {
                    return;
                }
                object = ((CommentBean)object).getUid();
                object2 = this.getLoginApi();
                if (object2 != null && (object2 = object2.i()) != null) {
                    object4 = ((UserInfo)object2).getUserId();
                }
                boolean bl4 = TextUtils.equals((CharSequence)object, object4);
                object4 = this.N;
                if (object4 != null) {
                    object2 = new CommentFragment$f(this);
                    ((CommentDeleteDialogFragment)object4).o0((CommentDeleteDialogFragment$b)object2);
                }
                if ((object4 = this.N) != null) {
                    ((CommentDeleteDialogFragment)object4).q0((FragmentManager)object3, string2, bl4);
                }
            }
            this.h1();
            return;
        }
        exception2.printStackTrace();
    }

    public final boolean d1(CommentBean object) {
        boolean bl = this.isAdded();
        if (bl && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            Object object2;
            Object object3 = this.f;
            if (object3 == null) {
                object2 = this.requireContext();
                String string2 = "requireContext(...)";
                Intrinsics.g(object2, string2);
                object3 = new g$a((Context)object2);
                int n8 = 300;
                object3 = ((g$a)object3).d(n8).c(this);
                object2 = this.d;
                if (object2 != null) {
                    object2 = ((com.transsion.postdetail.comment.m)object2).h();
                } else {
                    n8 = 0;
                    object2 = null;
                }
                this.f = object3 = ((g$a)object3).b((Editable)object2).e((CommentBean)object).a();
                if (object3 != null) {
                    object2 = new j(this);
                    ((Dialog)object3).setOnDismissListener((DialogInterface.OnDismissListener)object2);
                }
            }
            if ((object3 = this.f) != null && !(bl = ((Dialog)object3).isShowing())) {
                object3 = this.f;
                if (object3 != null) {
                    object2 = this.K;
                    ((com.transsion.postdetail.comment.g)object3).j((Editable)object2);
                }
                if ((object3 = this.f) != null && (object3 = ((com.transsion.postdetail.comment.g)object3).g()) != null) {
                    ((a)object3).i((CommentBean)object);
                }
                if ((object = this.f) != null) {
                    ((Dialog)object).show();
                }
            }
            return true;
        }
        return false;
    }

    public void f(Function1 function1) {
        this.i = function1;
    }

    public void hideLoading() {
        Object object = (so.j)this.getMViewBinding();
        if (object != null && (object = ((so.j)object).c) != null) {
            jg.c.k((View)object);
        }
        if ((object = (so.j)this.getMViewBinding()) != null && (object = ((so.j)object).d) != null) {
            jg.c.g((View)object);
        }
    }

    public void initView(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        int n8 = R$id.comment_list;
        object = (RecyclerView)((View)object).findViewById(n8);
        this.a = object;
        this.initAdapter();
        this.W0();
        this.initExposureHelper();
        this.S0("onViewCreated");
        this.initViewModel();
        this.j1();
        this.I0();
        object = new f.j();
        object2 = new g(this);
        this.I = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
    }

    public void lazyLoadData() {
        CommentListBean commentListBean = this.g;
        if (commentListBean == null) {
            this.loadData();
        } else {
            this.B0(commentListBean);
        }
    }

    public void onCreate(Bundle object) {
        Object object2;
        Object object3;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null) {
            boolean bl;
            long l8;
            object3 = ((BaseBundle)object).getString("POST_ID");
            this.j = object3;
            object3 = ((BaseBundle)object).getString("TOPIC_TYPE");
            if (object3 == null) {
                object3 = CommentTopicType.POST.getValue();
            }
            this.k = object3;
            this.n = l8 = ((BaseBundle)object).getLong("comment_count");
            this.o = bl = ((BaseBundle)object).getBoolean("show_download", true);
            this.p = bl = ((BaseBundle)object).getBoolean("from_detail", false);
            object2 = "";
            this.A = object3 = ((BaseBundle)object).getString("comment_id", (String)object2);
            this.B = object3 = ((BaseBundle)object).getString("page_from");
            this.C = object3 = ((BaseBundle)object).getString("TRACK_ID");
            this.D = object3 = ((BaseBundle)object).getString("PREVIOUS_TRACK_ID");
            this.E = object3 = ((BaseBundle)object).getString("PREVIOUS_PAGE_VIDEO_ID");
            this.F = object3 = ((BaseBundle)object).getString("UGC_VIDEO_ID");
            this.G = object3 = ((BaseBundle)object).getString("PAGE_NAME");
            object3 = "COLLECTION_ID";
            this.H = object = ((BaseBundle)object).getString((String)object3);
        }
        f f9 = new f(this);
        object3 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object3 = (FlowEventBus)object;
        String string2 = fp.a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        object2 = this;
        ((FlowEventBus)object3).observeEvent(this, string2, lifecycle$State, a22, false, f9);
    }

    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        sj.b b9 = this.y;
        if (b9 != null && (recyclerView = this.a) != null) {
            recyclerView.removeOnScrollListener(b9);
        }
        this.y = null;
        this.z.clear();
    }

    public void onHiddenChanged(boolean bl) {
        sj.b b9;
        super.onHiddenChanged(bl);
        if (bl && (b9 = this.y) != null) {
            b9.f();
        }
    }

    public void onPause() {
        super.onPause();
        sj.b b9 = this.y;
        if (b9 != null) {
            b9.f();
        }
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
        this.S0("onTextChanged");
    }

    public boolean q() {
        return this.d1(null);
    }

    public void s(View object) {
        com.transsion.postdetail.comment.m m8;
        if (object != null && (m8 = this.d) == null) {
            boolean bl = this.o;
            SocialStatus socialStatus = new SocialStatus(false, false, false, bl, 7, null);
            int n8 = 10;
            bl = false;
            this.d = m8 = new com.transsion.postdetail.comment.m((View)object, null, socialStatus, false, n8, null);
            object = new a();
            ((a)object).h(300);
            ((a)object).f(this);
            ((a)object).g(null);
            m8 = this.d;
            if (m8 != null) {
                m8.k((a)object);
            }
        }
    }

    public void startLoading() {
        Object object = (so.j)this.getMViewBinding();
        if (object != null && (object = ((so.j)object).c) != null) {
            jg.c.g((View)object);
        }
        if ((object = (so.j)this.getMViewBinding()) != null && (object = ((so.j)object).d) != null) {
            jg.c.k((View)object);
        }
    }

    public void updateCommentCount(long l8) {
        this.n = l8;
        this.j1();
    }

    public void z(CommentBean object) {
        Object object2 = "\u70b9\u8d5e";
        this.S0((String)object2);
        if (object != null && (object2 = ((CommentBean)object).getCommentId()) != null) {
            boolean bl;
            Object object3 = ((CommentBean)object).getCommentId();
            Comparable<Boolean> comparable = ((CommentBean)object).getLikeStatu();
            Boolean bl2 = Boolean.TRUE;
            int n8 = Intrinsics.c(comparable, bl2) ^ 1;
            comparable = n8;
            object2 = new CommentLikeBody((String)object3, (Integer)comparable);
            object3 = this.h;
            if (object3 != null) {
                ((CommentViewModel)object3).q((CommentLikeBody)object2);
            }
            object2 = (bl = Intrinsics.c(object2 = ((CommentBean)object).isHot(), bl2)) ? ((bl = Intrinsics.c(object2 = ((CommentBean)object).getLikeStatu(), bl2)) ? "like_hot_comment" : "dislike_hot_comment") : ((bl = Intrinsics.c(object2 = ((CommentBean)object).getLikeStatu(), bl2)) ? "like_comment" : "dislike_comment");
            object3 = ((CommentBean)object).getCommentId();
            this.X0((String)object2, (String)object3);
            object2 = this.M;
            if (object2 != null) {
                object3 = ((CommentBean)object).getCommentId();
                object = ((CommentBean)object).getLikeStatu();
                object = (Unit)object2.invoke(object3, object);
            }
        }
    }
}


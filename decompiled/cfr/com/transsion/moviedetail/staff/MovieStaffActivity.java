/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import ak.x;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager$c;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout$c;
import com.google.android.material.imageview.ShapeableImageView;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.moviedetail.R$mipmap;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.enum.SeenStatus;
import com.transsion.moviedetail.staff.MovieStaffActivity$a;
import com.transsion.moviedetail.staff.MovieStaffActivity$b;
import com.transsion.moviedetail.staff.MovieStaffActivity$c;
import com.transsion.moviedetail.staff.MovieStaffActivity$special$$inlined$viewModels$default$1;
import com.transsion.moviedetail.staff.MovieStaffActivity$special$$inlined$viewModels$default$2;
import com.transsion.moviedetail.staff.MovieStaffActivity$special$$inlined$viewModels$default$3;
import com.transsion.moviedetail.staff.b;
import com.transsion.moviedetail.staff.bean.MovieStaffList;
import com.transsion.moviedetail.staff.bean.MovieStaffSubject;
import com.transsion.moviedetail.staff.bean.MovieStaffSubjectList;
import com.transsion.moviedetail.staff.c;
import com.transsion.moviedetail.staff.d;
import com.transsion.moviedetail.staff.e;
import com.transsion.moviedetail.staff.f;
import com.transsion.moviedetail.staff.g;
import com.transsion.moviedetail.staff.i;
import com.transsion.moviedetail.staff.j;
import com.transsion.moviedetail.staff.k;
import com.transsion.moviedetail.staff.l;
import com.transsion.moviedetail.staff.m;
import com.transsion.moviedetail.staff.n;
import com.transsion.moviedetail.staff.o;
import com.transsion.moviedetail.staff.p;
import com.transsion.moviedetail.staff.q;
import com.transsion.moviedetail.staff.r;
import com.transsion.moviedetail.staff.s;
import com.transsion.moviedetail.staff.u;
import com.transsion.moviedetail.staff.v;
import com.transsion.moviedetail.staff.w;
import com.transsion.moviedetail.staff.y;
import com.transsion.moviedetail.view.InfoExtendView;
import com.transsion.moviedetail.view.MovieDetailShareView;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.StaffType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import com.transsion.ninegridview.preview.ImagePreviewActivity$a;
import com.transsion.postdetail.bean.Pager;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.downloader.DownloadManagerApi;
import ej.f$a;
import ej.f$b;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import lg.a$a;
import oh.c$a;
import uh.b$a;

public final class MovieStaffActivity
extends BaseActivity {
    public String a;
    private final Lazy b;
    private s c;
    private Staff d;
    private Integer e;
    private int f;
    private w g;
    private v h;
    private hn.a i;
    private boolean j;
    private boolean k;
    private boolean l;
    private ShareDialogFragment m;
    private HashSet n;

    public MovieStaffActivity() {
        Serializable serializable = new MovieStaffActivity$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(y.class);
        MovieStaffActivity$special$$inlined$viewModels$default$2 movieStaffActivity$special$$inlined$viewModels$default$2 = new MovieStaffActivity$special$$inlined$viewModels$default$2(this);
        MovieStaffActivity$special$$inlined$viewModels$default$3 movieStaffActivity$special$$inlined$viewModels$default$3 = new MovieStaffActivity$special$$inlined$viewModels$default$3(null, this);
        ViewModelLazy viewModelLazy = new ViewModelLazy(kClass, movieStaffActivity$special$$inlined$viewModels$default$2, (Function0)((Object)serializable), movieStaffActivity$special$$inlined$viewModels$default$3);
        this.b = viewModelLazy;
        this.f = 9;
        this.n = serializable;
    }

    private final void B0(MovieStaffSubjectList object) {
        boolean bl;
        boolean bl2;
        Object object2;
        if (object == null) {
            return;
        }
        this.w0();
        Object object3 = ((MovieStaffSubjectList)object).getPager();
        boolean bl3 = false;
        Object object4 = null;
        if (object3 != null) {
            object3 = ((Pager)object3).getHasMore();
            object2 = Boolean.FALSE;
            bl2 = Intrinsics.c(object3, object2);
        } else {
            bl2 = false;
            object3 = null;
        }
        this.j = bl2;
        object3 = ((MovieStaffSubjectList)object).getItems();
        object2 = ((MovieStaffSubjectList)object).getPager();
        Object object5 = null;
        if (object2 != null) {
            object2 = ((Pager)object2).getTotalCount();
        } else {
            bl = false;
            object2 = null;
        }
        this.a1((Integer)object2);
        object2 = object3;
        object2 = (Collection)object3;
        if (object2 != null && !(bl = object2.isEmpty())) {
            int n8;
            Object object6;
            object2 = this.i;
            if (object2 == null) {
                object6 = ((MovieStaffSubjectList)object).getPager();
                if (object6 != null && (object6 = ((Pager)object6).getTotalCount()) != null) {
                    n8 = (Integer)object6;
                } else {
                    n8 = 0;
                    object6 = null;
                }
                int n9 = 2;
                object2 = new hn.a(n8, 0, n9, null);
            }
            this.i = object2;
            object6 = this.c;
            String string2 = "mMovieStaffAdapter";
            if (object6 == null) {
                Intrinsics.z(string2);
                n8 = 0;
                object6 = null;
            }
            if ((n8 = (object6 = ((BaseQuickAdapter)object6).getData()).indexOf(object2)) < 0) {
                int n10;
                int n11;
                object6 = this.c;
                if (object6 == null) {
                    Intrinsics.z(string2);
                    n8 = 0;
                    object6 = null;
                }
                object6 = CollectionsKt.U0(((BaseQuickAdapter)object6).getData());
                if ((object = ((MovieStaffSubjectList)object).getPager()) != null) {
                    object = ((Pager)object).getHasMore();
                    Boolean bl4 = Boolean.TRUE;
                    n11 = Intrinsics.c(object, bl4);
                } else {
                    n11 = 0;
                    object = null;
                }
                if (n11 == 0 && (n11 = object3.size()) < (n10 = this.f)) {
                    object3 = (Collection)object3;
                    object6.addAll(0, object3);
                } else {
                    n11 = this.f;
                    n10 = object3.size();
                    n11 = RangesKt.i(n11, n10);
                    object3 = object3.subList(0, n11);
                    object6.addAll(0, object3);
                    object6.add(n11, object2);
                    ((hn.a)object2).e(n11);
                }
                object = this.c;
                if (object == null) {
                    Intrinsics.z(string2);
                } else {
                    object5 = object;
                }
                ((BaseQuickAdapter)object5).q1((List)object6);
            } else {
                int n12 = ((hn.a)object2).a();
                int n13 = object3.size();
                ((hn.a)object2).e(n12 += n13);
                object = ((MovieStaffSubjectList)object).getPager();
                if (object != null) {
                    object = ((Pager)object).getHasMore();
                    object4 = Boolean.TRUE;
                    bl3 = Intrinsics.c(object, object4);
                }
                if (bl3) {
                    object = this.c;
                    if (object == null) {
                        Intrinsics.z(string2);
                    } else {
                        object5 = object;
                    }
                    object3 = (Collection)object3;
                    ((BaseQuickAdapter)object5).o(n8, (Collection)object3);
                } else {
                    int n14;
                    object = this.c;
                    if (object == null) {
                        Intrinsics.z(string2);
                        n14 = 0;
                        object = null;
                    }
                    object = ((BaseQuickAdapter)object).getData();
                    object4 = object3;
                    object4 = (Collection)object3;
                    object.addAll(n8, object4);
                    object = this.c;
                    if (object == null) {
                        Intrinsics.z(string2);
                    } else {
                        object5 = object;
                    }
                    n14 = object3.size() + 1;
                    ((RecyclerView$Adapter)object5).notifyItemRangeChanged(n8, n14);
                }
            }
        }
    }

    private final void C0() {
        AppBarLayout appBarLayout = ((cn.c)this.getMViewBinding()).b;
        q q8 = new q(this);
        appBarLayout.addOnOffsetChangedListener(q8);
    }

    private static final void D0(MovieStaffActivity object, AppBarLayout object2, int n8) {
        Object object3 = ((MovieStaffActivity)object).h;
        if (object3 != null) {
            Intrinsics.e(object2);
            ((v)object3).d((AppBarLayout)object2, n8);
        }
        int n9 = Math.abs(n8);
        float f9 = 260.0f;
        n8 = a0.a(f9);
        object3 = "tvTitle";
        String string2 = "ivCoverSmall";
        String string3 = "zxb_log_download";
        boolean bl = true;
        if (n9 > n8) {
            n9 = ((MovieStaffActivity)object).k ? 1 : 0;
            if (n9 != 0) {
                return;
            }
            ((MovieStaffActivity)object).k = bl;
            ((MovieStaffActivity)object).l = false;
            ((MovieStaffActivity)object).Y0(false);
            object2 = (cn.c)((BaseCommonActivity)object).getMViewBinding();
            Object object4 = ((cn.c)object2).f;
            Intrinsics.g(object4, string2);
            jg.c.k((View)object4);
            object4 = ((cn.c)object2).r;
            Intrinsics.g(object4, (String)object3);
            jg.c.k((View)object4);
            ((View)((cn.c)object2).g).setSelected(bl);
            object4 = x.a;
            n8 = ((x)object4).a() ? 1 : 0;
            if (n8 != 0) {
                object4 = ((cn.c)object2).m;
                int n10 = R$color.gray_0;
                ((View)object4).setBackgroundResource(n10);
                object4 = ((cn.c)object2).e;
                n10 = com.tn.lib.widget.R$mipmap.icon_white_back;
                ((AppCompatImageView)object4).setImageResource(n10);
                object4 = ((cn.c)object2).r;
                object3 = ((View)object4).getContext();
                int n11 = R$color.white;
                n10 = androidx.core.content.b.getColor((Context)object3, n11);
                ((TextView)object4).setTextColor(n10);
                object4 = "initAppBar: setDownloadIcon  11111";
                Log.e(string3, (String)object4);
                object2 = ((cn.c)object2).h;
                n8 = R$mipmap.movie_share_night;
                ((MovieDetailShareView)object2).setImageResource(n8);
                object = ImmersionBar.with((Activity)object);
                ((ImmersionBar)object).statusBarDarkFont(false);
                ((ImmersionBar)object).init();
            } else {
                object4 = ((cn.c)object2).m;
                int n12 = R$color.white;
                ((View)object4).setBackgroundResource(n12);
                object4 = ((cn.c)object2).e;
                n12 = com.transsion.baseui.R$mipmap.movie_detail_icon_black_back;
                ((AppCompatImageView)object4).setImageResource(n12);
                object4 = ((cn.c)object2).r;
                object3 = ((View)object4).getContext();
                int n13 = R$color.text_01;
                n12 = androidx.core.content.b.getColor((Context)object3, n13);
                ((TextView)object4).setTextColor(n12);
                object4 = "initAppBar: setDownloadIcon   22222";
                Log.e(string3, (String)object4);
                object2 = ((cn.c)object2).h;
                n8 = R$mipmap.movie_share_light;
                ((MovieDetailShareView)object2).setImageResource(n8);
                object = ImmersionBar.with((Activity)object);
                ((ImmersionBar)object).statusBarDarkFont(bl);
                ((ImmersionBar)object).init();
            }
        } else {
            n9 = ((MovieStaffActivity)object).l ? 1 : 0;
            if (n9 != 0) {
                return;
            }
            ((MovieStaffActivity)object).l = bl;
            ((MovieStaffActivity)object).k = false;
            ((MovieStaffActivity)object).Y0(bl);
            object2 = (cn.c)((BaseCommonActivity)object).getMViewBinding();
            Object object5 = ((cn.c)object2).f;
            Intrinsics.g(object5, string2);
            jg.c.g((View)object5);
            object5 = ((cn.c)object2).r;
            Intrinsics.g(object5, (String)object3);
            jg.c.g((View)object5);
            ((View)((cn.c)object2).g).setSelected(false);
            object5 = ((cn.c)object2).m;
            int n14 = R$color.transparent;
            ((View)object5).setBackgroundResource(n14);
            object5 = ((cn.c)object2).e;
            n14 = com.tn.lib.widget.R$mipmap.icon_white_back;
            ((AppCompatImageView)object5).setImageResource(n14);
            object5 = "initAppBar: setDownloadIcon  333333";
            Log.e(string3, (String)object5);
            object2 = ((cn.c)object2).h;
            n8 = R$mipmap.movie_share_night;
            ((MovieDetailShareView)object2).setImageResource(n8);
            object = ImmersionBar.with((Activity)object);
            ((ImmersionBar)object).statusBarDarkFont(false);
            ((ImmersionBar)object).init();
        }
    }

    private static final Unit E0(MovieStaffActivity object, int n8, int n9) {
        object = ((MovieStaffActivity)object).g;
        if (object != null) {
            ((w)object).d(n8, n9);
        }
        return Unit.a;
    }

    private static final Unit F0(MovieStaffActivity movieStaffActivity, int n8, Pair pair) {
        Intrinsics.h(pair, "data");
        movieStaffActivity.W0(n8, pair);
        return Unit.a;
    }

    private static final void G0(MovieStaffActivity movieStaffActivity, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        int n9;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "view");
        Object object = movieStaffActivity.c;
        Object object2 = "mMovieStaffAdapter";
        Object object3 = null;
        if (object == null) {
            Intrinsics.z((String)object2);
            boolean n10 = false;
            object = null;
        }
        if ((n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof hn.a) != 0) {
            object = nh.m.a;
            boolean bl = ((nh.m)object).e();
            if (bl) {
                boolean bl2 = movieStaffActivity.j;
                if (bl2) {
                    object = movieStaffActivity.i;
                    if (object != null) {
                        Object object4 = movieStaffActivity.c;
                        if (object4 == null) {
                            Intrinsics.z((String)object2);
                            n9 = 0;
                            object4 = null;
                        }
                        object4 = ((BaseQuickAdapter)object4).getData();
                        n9 = object4.indexOf(object);
                        boolean bl3 = ((hn.a)object).d();
                        if (bl3) {
                            List list2 = ((hn.a)object).b();
                            if (list2 == null) {
                                list2 = Collections.emptyList();
                            }
                            int n10 = ((hn.a)object).a();
                            int n11 = list2.size();
                            ((hn.a)object).e(n10 += n11);
                            object = movieStaffActivity.c;
                            if (object == null) {
                                Intrinsics.z((String)object2);
                                boolean bl4 = false;
                                object = null;
                            }
                            object = ((BaseQuickAdapter)object).getData();
                            Intrinsics.e(list2);
                            Collection<Object> collection = list2;
                            collection = list2;
                            object.addAll(n9, collection);
                            object = movieStaffActivity.c;
                            if (object == null) {
                                Intrinsics.z((String)object2);
                            } else {
                                object3 = object;
                            }
                            int n12 = list2.size() + 1;
                            ((RecyclerView$Adapter)object3).notifyItemRangeChanged(n9, n12);
                            object = ((cn.c)movieStaffActivity.getMViewBinding()).k;
                            object2 = new Object(movieStaffActivity);
                            long l8 = 200L;
                            ((View)object).postDelayed((Runnable)object2, l8);
                        } else {
                            int n13;
                            Object object5 = movieStaffActivity.h;
                            if (object5 != null) {
                                n13 = movieStaffActivity.f;
                                ((v)object5).e(n13, n9);
                            }
                            object5 = new Object();
                            Object object6 = movieStaffActivity.c;
                            if (object6 == null) {
                                Intrinsics.z((String)object2);
                                n13 = 0;
                                object6 = null;
                            }
                            object6 = ((BaseQuickAdapter)object6).getData();
                            int n14 = 0;
                            Object object7 = null;
                            int n15 = movieStaffActivity.f;
                            object6 = object6.subList(0, n15);
                            object5.addAll(object6);
                            object6 = movieStaffActivity.c;
                            if (object6 == null) {
                                Intrinsics.z((String)object2);
                                n13 = 0;
                                object6 = null;
                            }
                            object6 = ((BaseQuickAdapter)object6).getData();
                            object7 = movieStaffActivity.c;
                            if (object7 == null) {
                                Intrinsics.z((String)object2);
                                n14 = 0;
                                object7 = null;
                            }
                            n14 = ((BaseQuickAdapter)object7).getData().size();
                            object6 = object6.subList(n9, n14);
                            object5.addAll(object6);
                            n13 = ((hn.a)object).a();
                            object7 = movieStaffActivity.c;
                            if (object7 == null) {
                                Intrinsics.z(object2);
                                n14 = 0;
                                object7 = null;
                            }
                            object7 = ((BaseQuickAdapter)object7).getData();
                            n14 = object7.size();
                            n15 = object5.size();
                            ((hn.a)object).e(n13 -= (n14 -= n15));
                            object6 = movieStaffActivity.c;
                            if (object6 == null) {
                                Intrinsics.z(object2);
                                n13 = 0;
                                object6 = null;
                            }
                            object6 = ((BaseQuickAdapter)object6).getData();
                            n14 = movieStaffActivity.f;
                            object4 = CollectionsKt.U0(object6.subList(n14, n9));
                            ((hn.a)object).f((List)object4);
                            object = movieStaffActivity.c;
                            if (object == null) {
                                Intrinsics.z(object2);
                                boolean bl5 = false;
                                object = null;
                            }
                            ((BaseQuickAdapter)object).getData().clear();
                            object = movieStaffActivity.c;
                            if (object == null) {
                                Intrinsics.z(object2);
                                boolean bl6 = false;
                                object = null;
                            }
                            ((BaseQuickAdapter)object).getData().addAll(object5);
                            object = movieStaffActivity.c;
                            if (object == null) {
                                Intrinsics.z(object2);
                            } else {
                                object3 = object;
                            }
                            ((RecyclerView$Adapter)object3).notifyDataSetChanged();
                        }
                    }
                } else {
                    object = movieStaffActivity.y0();
                    object2 = movieStaffActivity.d;
                    if (object2 != null) {
                        object3 = ((Staff)object2).getStaffId();
                    }
                    int n16 = movieStaffActivity.f;
                    ((y)object).q((String)object3, n16);
                }
            } else {
                object = com.tn.lib.widget.toast.core.h.a;
                int n17 = com.transsion.usercenter.R$string.network_fail;
                ((h)object).k(n17);
            }
        } else {
            int n18 = object instanceof Subject;
            if (n18 != 0) {
                int n19;
                object2 = new Object();
                String string2 = "subject";
                object2.put("module_name", string2);
                Object object8 = object;
                object8 = (Subject)object;
                object = ((Subject)object8).getSubjectId();
                Object object9 = "";
                if (object == null) {
                    object = object9;
                }
                string2 = "subject_id";
                object2.put(string2, (String)object);
                object = ((Subject)object8).getOps();
                if (object == null) {
                    object = object9;
                }
                string2 = "ops";
                object2.put(string2, (String)object);
                object = movieStaffActivity.d;
                if (object != null && (object = ((Staff)object).getStaffId()) != null) {
                    object9 = object;
                }
                object2.put("staff_id", (String)object9);
                object = com.transsion.baselib.helper.a.a;
                object9 = "staff_info";
                ((a)object).i((String)object9, (Map)object2);
                object = ((Subject)object8).getSubjectType();
                object2 = SubjectType.SHORT_TV;
                n18 = ((SubjectType)((Object)object2)).getValue();
                if (object != null && (n19 = ((Integer)object).intValue()) == n18) {
                    object = DownloadManagerApi.j.a();
                    object2 = movieStaffActivity.getPageName();
                    object9 = ((Subject)object8).getOps();
                    int n20 = 384;
                    object3 = "";
                    string2 = "download_subject";
                    boolean bl = false;
                    Object var14_29 = null;
                    boolean bl7 = false;
                    DownloadManagerApi.e0((DownloadManagerApi)object, movieStaffActivity, object2, (String)object3, (String)object9, string2, false, (Subject)object8, null, null, n20, null);
                } else {
                    object = TheRouter.c("/movie/detail");
                    object2 = ((Subject)object8).getSubjectType();
                    if (object2 != null) {
                        n18 = (Integer)object2;
                    } else {
                        object2 = SubjectType.MOVIE;
                        n18 = ((SubjectType)((Object)object2)).getValue();
                    }
                    object = ((Navigator)object).F("subject_type", n18);
                    object9 = ((Subject)object8).getSubjectId();
                    object = ((Navigator)object).K("id", (String)object9);
                    object2 = ((Subject)object8).getOps();
                    object = ((Navigator)object).K(string2, (String)object2);
                    n18 = 2;
                    Navigator.x((Navigator)object, movieStaffActivity, null, n18, null);
                }
            }
        }
    }

    private static final void H0(MovieStaffActivity callback) {
        v v8 = callback.h;
        if (v8 != null) {
            callback = ((cn.c)callback.getMViewBinding()).k;
            Intrinsics.g(callback, "rv");
            v8.onScrolled((RecyclerView)callback, 0, 0);
        }
    }

    private final void I0() {
        AppCompatImageView appCompatImageView = ((cn.c)this.getMViewBinding()).g;
        p p8 = new p(this);
        appCompatImageView.setOnClickListener(p8);
    }

    private static final void J0(MovieStaffActivity movieStaffActivity, View object) {
        movieStaffActivity.X0("save_picture");
        object = FileHelper.a;
        Object object2 = oh.c.a;
        Object object3 = ((cn.c)movieStaffActivity.getMViewBinding()).i;
        Object object4 = "ivStaff";
        Intrinsics.g(object3, (String)object4);
        object2 = ((c$a)object2).a((ImageView)object3);
        object3 = movieStaffActivity.d;
        object3 = object3 != null ? ((Staff)object3).getAvatarUrl() : null;
        object3 = ((FileHelper)object).j((String)object3);
        object4 = new i();
        ((FileHelper)object).r(movieStaffActivity, (Bitmap)object2, (String)object3, (Function2)object4);
    }

    private static final Unit K0(boolean bl, File file) {
        String string2 = "<unused var>";
        Intrinsics.h(file, string2);
        if (bl) {
            b$a b$a = uh.b.a;
            int n8 = com.transsion.ninegridview.R$string.has_been_saved;
            b$a.d(n8);
        } else {
            b$a b$a = uh.b.a;
            int n9 = com.transsion.ninegridview.R$string.image_save_success;
            b$a.d(n9);
        }
        return Unit.a;
    }

    private final void L0() {
        Object object = (cn.c)this.getMViewBinding();
        Object object2 = ((cn.c)object).e;
        View.OnClickListener onClickListener = new r(this);
        ((View)object2).setOnClickListener(onClickListener);
        object2 = ((cn.c)object).h;
        onClickListener = new c(this);
        ((View)object2).setOnClickListener(onClickListener);
        object2 = ((cn.c)object).j;
        onClickListener = new d(this);
        ((View)object2).setOnClickListener(onClickListener);
        object = ((cn.c)object).i;
        object2 = new e(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    private static final void M0(MovieStaffActivity movieStaffActivity, View view) {
        movieStaffActivity.onBackPressed();
    }

    private static final void N0(MovieStaffActivity movieStaffActivity, View view) {
        movieStaffActivity.Z0();
    }

    private static final void O0(MovieStaffActivity movieStaffActivity, View view) {
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n8 = view.getId();
        long l8 = 1000L;
        if ((n8 = (int)(c9.a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        movieStaffActivity.g1();
    }

    private static final void P0(MovieStaffActivity movieStaffActivity, View view) {
        Object object = movieStaffActivity.d;
        if (object != null) {
            movieStaffActivity.X0("preview");
            Object object2 = new ImageInfo();
            object = object.getAvatarUrl();
            ((ImageInfo)object2).bigImageUrl = object;
            int n8 = 1;
            object = new ImageInfo[n8];
            object[0] = object2;
            object = CollectionsKt.q(object);
            object2 = ImagePreviewActivity.Companion;
            ((ImagePreviewActivity$a)object2).a(movieStaffActivity, 0, (List)object);
        }
    }

    private final void Q0(Bundle object) {
        Object object2;
        Object object3;
        if (object != null) {
            this.y0().n();
            object = (List)this.y0().u().f();
            if (object != null) {
                object3 = object;
                object3 = (Collection)object;
                boolean bl = object3.isEmpty();
                if (!bl) {
                    int n8;
                    object3 = new ArrayList();
                    object2 = object;
                    object2 = ((Iterable)object).iterator();
                    while ((n8 = object2.hasNext()) != 0) {
                        Collection collection = ((MovieStaffSubjectList)object2.next()).getItems();
                        if (collection == null) continue;
                        collection = collection;
                        object3.addAll(collection);
                    }
                    n8 = object.size() + -1;
                    object = ((MovieStaffSubjectList)object.get(n8)).getPager();
                    object2 = new MovieStaffSubjectList((List)object3, (Pager)object);
                    this.B0((MovieStaffSubjectList)object2);
                }
            }
        }
        object = this.y0().t();
        object3 = new l(this);
        object2 = new MovieStaffActivity$b((Function1)object3);
        ((LiveData)object).j(this, (c0)object2);
        object = this.y0().v();
        object3 = new m(this);
        object2 = new MovieStaffActivity$b((Function1)object3);
        ((LiveData)object).j(this, (c0)object2);
        object = this.y0().w();
        object3 = new n(this);
        object2 = new MovieStaffActivity$b((Function1)object3);
        ((LiveData)object).j(this, (c0)object2);
        object = this.y0().s();
        object3 = new o(this);
        object2 = new MovieStaffActivity$b((Function1)object3);
        ((LiveData)object).j(this, (c0)object2);
    }

    private static final Unit R0(MovieStaffActivity movieStaffActivity, Staff staff) {
        movieStaffActivity.b1(staff);
        return Unit.a;
    }

    private static final Unit S0(MovieStaffActivity movieStaffActivity, MovieStaffSubjectList movieStaffSubjectList) {
        movieStaffActivity.B0(movieStaffSubjectList);
        return Unit.a;
    }

    private static final Unit T0(MovieStaffActivity callback, Integer n8) {
        if (n8 == null) {
            return Unit.a;
        }
        Staff staff = ((MovieStaffActivity)callback).d;
        if (staff != null) {
            int n9 = n8;
            staff.setSeenStatus(n9);
        }
        callback = ((cn.c)((BaseCommonActivity)callback).getMViewBinding()).j;
        int n10 = n8;
        n10 = n10 == 0 ? R$mipmap.movie_staff_icon_want_to_see_white : R$mipmap.movie_detail_icon_want_to_see_selected;
        ((AppCompatImageView)callback).setImageResource(n10);
        return Unit.a;
    }

    private static final Unit U0(MovieStaffActivity movieStaffActivity, MovieStaffList movieStaffList) {
        if (movieStaffList != null) {
            boolean bl;
            Object object = movieStaffList.getItems();
            if (object != null && !(bl = object.isEmpty())) {
                int n8;
                object = movieStaffActivity.c;
                Object object2 = null;
                String string2 = "mMovieStaffAdapter";
                if (object == null) {
                    Intrinsics.z(string2);
                    bl = false;
                    object = null;
                }
                object = ((BaseQuickAdapter)object).getData();
                w w8 = movieStaffActivity.g;
                if (w8 != null) {
                    List list2 = movieStaffList.getItems();
                    w8.e(list2);
                }
                if ((n8 = object.isEmpty()) != 0 || !(bl = (object = object.get(n8 = object.size() + -1)) instanceof MovieStaffList)) {
                    object = movieStaffActivity.c;
                    if (object == null) {
                        Intrinsics.z(string2);
                    } else {
                        object2 = object;
                    }
                    ((BaseQuickAdapter)object2).p(movieStaffList);
                }
            }
            movieStaffActivity.w0();
        }
        return Unit.a;
    }

    private final boolean V0() {
        SeenStatus seenStatus;
        int n8;
        int n9;
        Staff staff = this.d;
        boolean bl = false;
        if (staff != null && (n9 = staff.getSeenStatus()) == (n8 = (seenStatus = SeenStatus.WANT_TO_SEE).ordinal())) {
            bl = true;
        }
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    private final void W0(int n8, Pair serializable) {
        Object object = ((Pair)serializable).getFirst();
        long l8 = ((Number)((Pair)serializable).getSecond()).longValue();
        Object object2 = lg.a.a;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("reportBrowseEvent  position:");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append("  duration:");
        ((StringBuilder)serializable).append(l8);
        String string2 = ((StringBuilder)serializable).toString();
        int n9 = 4;
        Object object3 = "staff_info";
        a$a.f((a$a)object2, (String)object3, string2, false, n9, null);
        boolean n10 = object instanceof MovieStaffSubject;
        if (n10) {
            boolean bl;
            serializable = this.n;
            object2 = ((Subject)(object = (MovieStaffSubject)object)).getSubjectId();
            boolean bl2 = ((HashSet)serializable).add(object2);
            if (!bl2) {
                return;
            }
            serializable = new LinkedHashMap();
            serializable.put("item_type", "subject");
            object2 = ((Subject)object).getSubjectId();
            object3 = "";
            if (object2 == null) {
                object2 = object3;
            }
            string2 = "subject_id";
            serializable.put(string2, object2);
            object2 = ((Subject)object).getOps();
            if (object2 == null) {
                object2 = object3;
            }
            string2 = "ops";
            serializable.put(string2, object2);
            object = ((Subject)object).getHasResource();
            if (object != null) {
                bl = (Boolean)object;
            } else {
                bl = false;
                object = null;
            }
            object = String.valueOf(bl);
            object2 = "has_resource";
            serializable.put(object2, object);
            Object object4 = String.valueOf(n8);
            serializable.put("position", object4);
            object = String.valueOf(l8);
            serializable.put("browse_duration", object);
            object4 = com.transsion.baselib.helper.a.a;
            object = this.getLogViewConfig();
            if (object != null && (object = ((hj.b)object).f()) != null) {
                object3 = object;
            }
            ((a)object4).e((String)object3, (Map)((Object)serializable));
        } else {
            w w8;
            n8 = object instanceof MovieStaffList;
            if (n8 != 0 && (w8 = this.g) != null) {
                int n11 = w8.a();
                int n12 = w8.b();
                if (n11 >= 0 && n12 >= 0 && n12 >= n11 && n11 <= n12) {
                    while (true) {
                        void var10_12;
                        w8.c((int)var10_12, l8);
                        if (var10_12 == n12) break;
                        ++var10_12;
                    }
                }
            }
        }
    }

    private final void X0(String object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "module_name";
        hashMap.put(string2, object);
        object = this.d;
        if (object == null || (object = ((Staff)object).getStaffId()) == null) {
            object = "";
        }
        hashMap.put("staff_id", object);
        com.transsion.baselib.helper.a.a.i("staff_info", hashMap);
    }

    private final void Y0(boolean bl) {
        int n8 = 1110441984;
        float f9 = 44.0f;
        if (bl) {
            ViewGroup.LayoutParams layoutParams = ((cn.c)this.getMViewBinding()).m.getLayoutParams();
            layoutParams.height = n8 = a0.a(f9);
            ((cn.c)this.getMViewBinding()).m.setPadding(0, 0, 0, 0);
            layoutParams = ((cn.c)this.getMViewBinding()).m.getLayoutParams();
            n8 = layoutParams instanceof CollapsingToolbarLayout$c;
            if (n8 != 0) {
                layoutParams = (CollapsingToolbarLayout$c)layoutParams;
                ((FrameLayout.LayoutParams)layoutParams).topMargin = n8 = com.blankj.utilcode.util.d.c();
            }
        } else {
            Object object = ((cn.c)this.getMViewBinding()).m.getLayoutParams();
            n8 = a0.a(f9);
            int n9 = com.blankj.utilcode.util.d.c();
            ((ViewGroup.LayoutParams)object).height = n8 += n9;
            object = ((cn.c)this.getMViewBinding()).m;
            n8 = com.blankj.utilcode.util.d.c();
            ((View)object).setPadding(0, n8, 0, 0);
            object = ((cn.c)this.getMViewBinding()).m.getLayoutParams();
            n8 = object instanceof CollapsingToolbarLayout$c;
            if (n8 != 0) {
                object = (CollapsingToolbarLayout$c)object;
                ((FrameLayout.LayoutParams)object).topMargin = 0;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void Z0() {
        Exception exception2;
        block8: {
            boolean bl;
            MovieStaffActivity movieStaffActivity = this;
            Object object = this.d;
            if (object == null) {
                return;
            }
            object = new HashMap();
            String string2 = "share";
            object.put("module_name", string2);
            Object object2 = this.d;
            if (object2 == null || (object2 = ((Staff)object2).getStaffId()) == null) {
                object2 = "";
            }
            object.put("staff_id", object2);
            object2 = com.transsion.baselib.helper.a.a;
            Object object3 = "staff_info";
            ((a)object2).i((String)object3, (Map)object);
            object = movieStaffActivity.m;
            if (object == null) {
                object3 = ShareDialogFragment.s;
                PostType postType = PostType.STAFF_TYPE;
                object = movieStaffActivity.d;
                bl = false;
                object2 = null;
                Object object4 = object != null ? (object = ((Staff)object).getStaffId()) : null;
                String string3 = ReportType.STAFF.getValue();
                object = movieStaffActivity.d;
                Object object5 = object != null ? (object = ((Staff)object).getName()) : null;
                object = movieStaffActivity.d;
                Object object6 = object != null ? (object = ((Staff)object).getDescription()) : null;
                int n8 = 3072;
                String string4 = "";
                String string5 = "staff_info";
                movieStaffActivity.m = object = ShareDialogFragment$a.b((ShareDialogFragment$a)object3, postType, (String)object4, string4, string3, (String)object5, (String)object6, false, false, false, string5, null, null, n8, null);
                if (object != null) {
                    object2 = new MovieStaffActivity$c();
                    ((ShareDialogFragment)object).G0((com.transsion.share.share.a)object2);
                }
            }
            try {
                boolean bl2;
                object = this.getSupportFragmentManager();
                ((FragmentManager)object).g0();
                object2 = movieStaffActivity.m;
                if (object2 != null && (bl = ((Fragment)object2).isAdded()) == (bl2 = true)) {
                    return;
                }
            }
            catch (Exception exception2) {
                break block8;
            }
            object2 = ((FragmentManager)object).k0(string2);
            if (object2 != null) {
                return;
            }
            object2 = movieStaffActivity.m;
            if (object2 == null) return;
            ((DialogFragment)object2).show((FragmentManager)object, string2);
            return;
        }
        exception2.printStackTrace();
    }

    private final void a1(Integer object) {
        int n8;
        int n9;
        int n10;
        TextView textView = ((cn.c)this.getMViewBinding()).o;
        Integer n11 = this.e;
        n10 = n11 != null && (n10 = n11.intValue()) == (n9 = 6) ? R$string.staff_music_title : R$string.movie_staff_filmography;
        if (object != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        object = n8;
        Object[] objectArray = new Object[]{object};
        object = this.getString(n10, objectArray);
        textView.setText((CharSequence)object);
    }

    private final void b1(Staff staff) {
        Object object;
        int n8;
        Object object2;
        int n9;
        Object object3;
        int n10;
        if (staff == null) {
            return;
        }
        this.w0();
        this.d = staff;
        this.f1();
        Object object4 = ((cn.c)this.getMViewBinding()).q;
        Object object5 = staff.getName();
        ((TextView)object4).setText((CharSequence)object5);
        object4 = ((cn.c)this.getMViewBinding()).r;
        object5 = staff.getName();
        ((TextView)object4).setText((CharSequence)object5);
        object4 = staff.getStaffTypes();
        object5 = "";
        if (object4 != null) {
            object4 = ((Iterable)object4).iterator();
            while ((n10 = object4.hasNext()) != 0) {
                object3 = (StaffType)object4.next();
                n9 = object5.length();
                if (n9 > 0) {
                    object2 = new StringBuilder();
                    ((StringBuilder)object2).append(object5);
                    ((StringBuilder)object2).append("/");
                    object5 = ((StringBuilder)object2).toString();
                }
                object3 = ((StaffType)object3).getName();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append(object5);
                ((StringBuilder)object2).append((String)object3);
                object5 = ((StringBuilder)object2).toString();
            }
        }
        object4 = ((cn.c)this.getMViewBinding()).o.getLayoutParams();
        Intrinsics.f(object4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        object4 = (LinearLayout.LayoutParams)object4;
        ((cn.c)this.getMViewBinding()).p.setText((CharSequence)object5);
        object5 = staff.getDescription();
        n10 = 0;
        object3 = null;
        object2 = "infoExtendView";
        if (object5 != null && (n8 = object5.length()) != 0) {
            object5 = ((cn.c)this.getMViewBinding()).d;
            object = staff.getDescription();
            ((InfoExtendView)object5).showData((String)object);
            object5 = ((cn.c)this.getMViewBinding()).d;
            Intrinsics.g(object5, (String)object2);
            jg.c.k((View)object5);
            ((LinearLayout.LayoutParams)object4).topMargin = 0;
        } else {
            object4 = ((cn.c)this.getMViewBinding()).d;
            Intrinsics.g(object4, (String)object2);
            jg.c.g((View)object4);
            object4 = ((cn.c)this.getMViewBinding()).o;
            object5 = ((cn.c)this.getMViewBinding()).o;
            n8 = ((View)object5).getPaddingLeft();
            object2 = ((cn.c)this.getMViewBinding()).o;
            n9 = ((View)object2).getPaddingRight();
            object = ((cn.c)this.getMViewBinding()).o;
            int n11 = ((View)object).getPaddingBottom();
            ((TextView)object4).setPadding(n8, 0, n9, n11);
        }
        object4 = staff.getAvatarUrl();
        object5 = ((cn.c)this.getMViewBinding()).i.getTag();
        if (object5 == null || (n8 = (int)(Intrinsics.c(object5 = ((cn.c)this.getMViewBinding()).i.getTag(), object4) ? 1 : 0)) == 0) {
            object5 = ((cn.c)this.getMViewBinding()).i;
            ((View)object5).setTag(object4);
            if (object4 != null && (n8 = object4.length()) != 0) {
                object5 = ((cn.c)this.getMViewBinding()).i;
                object3 = ImageView.ScaleType.CENTER_CROP;
                ((ImageView)object5).setScaleType((ImageView.ScaleType)((Object)object3));
                ((cn.c)this.getMViewBinding()).f.setScaleType((ImageView.ScaleType)((Object)object3));
                n8 = com.blankj.utilcode.util.y.e();
                object3 = ej.f.a;
                object2 = ((f$a)object3).m(this).g((String)object4).m(n8);
                n8 = n8 * 480 / 360;
                object5 = ((f$b)object2).c(n8);
                object2 = new f(this);
                object5 = ((f$b)object5).b((Function3)object2);
                object2 = ((cn.c)this.getMViewBinding()).i;
                object = "ivStaff";
                Intrinsics.g(object2, (String)object);
                ((f$b)object5).d((ImageView)object2);
                object4 = ((f$a)object3).m(this).g((String)object4);
                n8 = com.blankj.utilcode.util.i.e(24.0f);
                object4 = ((f$b)object4).m(n8);
                float f9 = 32.0f;
                n8 = com.blankj.utilcode.util.i.e(f9);
                object4 = ((f$b)object4).c(n8);
                object5 = new g(this);
                object4 = ((f$b)object4).b((Function3)object5);
                object5 = ((cn.c)this.getMViewBinding()).f;
                object3 = "ivCoverSmall";
                Intrinsics.g(object5, (String)object3);
                ((f$b)object4).d((ImageView)object5);
            } else {
                object4 = ((cn.c)this.getMViewBinding()).i;
                object5 = ImageView.ScaleType.CENTER_INSIDE;
                ((ImageView)object4).setScaleType((ImageView.ScaleType)((Object)object5));
                object4 = ((cn.c)this.getMViewBinding()).i;
                n10 = R$mipmap.movie_staff_empty;
                ((AppCompatImageView)object4).setImageResource(n10);
                ((cn.c)this.getMViewBinding()).f.setScaleType((ImageView.ScaleType)((Object)object5));
                object4 = ((cn.c)this.getMViewBinding()).f;
                n8 = R$mipmap.movie_staff_empty;
                ((AppCompatImageView)object4).setImageResource(n8);
            }
        }
        object4 = ((cn.c)this.getMViewBinding()).j;
        int n12 = staff.getSeenStatus();
        n12 = n12 == 0 ? R$mipmap.movie_staff_icon_want_to_see_white : R$mipmap.movie_detail_icon_want_to_see_selected;
        ((AppCompatImageView)object4).setImageResource(n12);
    }

    private static final Unit c1(MovieStaffActivity callback, boolean bl, boolean bl2, long l8) {
        if (!bl) {
            AppCompatImageView appCompatImageView = ((cn.c)((BaseCommonActivity)callback).getMViewBinding()).i;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
            appCompatImageView.setScaleType(scaleType);
            callback = ((cn.c)((BaseCommonActivity)callback).getMViewBinding()).i;
            int n8 = R$mipmap.movie_staff_empty;
            ((AppCompatImageView)callback).setImageResource(n8);
        }
        return Unit.a;
    }

    private static final Unit d1(MovieStaffActivity callback, boolean bl, boolean bl2, long l8) {
        if (!bl) {
            ShapeableImageView shapeableImageView = ((cn.c)((BaseCommonActivity)callback).getMViewBinding()).f;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
            shapeableImageView.setScaleType(scaleType);
            callback = ((cn.c)((BaseCommonActivity)callback).getMViewBinding()).f;
            int n8 = R$mipmap.movie_staff_empty;
            ((AppCompatImageView)callback).setImageResource(n8);
        }
        return Unit.a;
    }

    public static /* synthetic */ void e0(MovieStaffActivity movieStaffActivity, View view) {
        MovieStaffActivity.M0(movieStaffActivity, view);
    }

    private final void e1() {
        int n8;
        int n9;
        Integer n10 = this.e;
        if (n10 == null || (n9 = n10.intValue()) != (n8 = 6)) {
            n8 = 9;
        }
        this.f = n8;
    }

    public static /* synthetic */ Unit f0(MovieStaffActivity movieStaffActivity, MovieStaffSubjectList movieStaffSubjectList) {
        return MovieStaffActivity.S0(movieStaffActivity, movieStaffSubjectList);
    }

    private final void f1() {
        Object object = this.e;
        if (object != null) {
            return;
        }
        object = this.d;
        if (object != null) {
            Integer n8 = ((Staff)object).getStaffType();
            if (n8 == null) {
                if ((object = ((Staff)object).getStaffTypes()) != null && (object = (StaffType)CollectionsKt.v0((List)object)) != null) {
                    int n9 = ((StaffType)object).getId();
                    object = n9;
                } else {
                    boolean bl = false;
                    object = null;
                }
            } else {
                object = ((Staff)object).getStaffType();
            }
            this.e = object;
            this.e1();
        }
    }

    public static /* synthetic */ Unit g0(MovieStaffActivity movieStaffActivity, MovieStaffList movieStaffList) {
        return MovieStaffActivity.U0(movieStaffActivity, movieStaffList);
    }

    private final void g1() {
        boolean bl = this.V0();
        String string2 = "staff_info";
        Object object = "";
        String string3 = "staff_id";
        Object object2 = "module_name";
        String string4 = null;
        if (bl) {
            HashMap<String, String> hashMap = this.y0();
            Staff staff = this.d;
            if (staff != null) {
                string4 = staff.getStaffId();
            }
            boolean bl2 = false;
            staff = null;
            ((y)((Object)hashMap)).y(string4, 0);
            hashMap = new HashMap<String, String>();
            string4 = "want_to_see_cancel";
            hashMap.put((String)object2, string4);
            object2 = this.d;
            if (object2 != null && (object2 = ((Staff)object2).getStaffId()) != null) {
                object = object2;
            }
            hashMap.put(string3, (String)object);
            object = com.transsion.baselib.helper.a.a;
            ((a)object).i(string2, hashMap);
        } else {
            HashMap<String, String> hashMap = this.y0();
            Staff staff = this.d;
            if (staff != null) {
                string4 = staff.getStaffId();
            }
            int n8 = 1;
            ((y)((Object)hashMap)).y(string4, n8);
            hashMap = new HashMap<String, String>();
            string4 = "want_to_see";
            hashMap.put((String)object2, string4);
            object2 = this.d;
            if (object2 != null && (object2 = ((Staff)object2).getStaffId()) != null) {
                object = object2;
            }
            hashMap.put(string3, (String)object);
            object = com.transsion.baselib.helper.a.a;
            ((a)object).i(string2, hashMap);
        }
    }

    public static /* synthetic */ Unit h0(MovieStaffActivity movieStaffActivity, Staff staff) {
        return MovieStaffActivity.R0(movieStaffActivity, staff);
    }

    public static /* synthetic */ void i0(MovieStaffActivity movieStaffActivity, View view) {
        MovieStaffActivity.O0(movieStaffActivity, view);
    }

    private final void initData() {
        int n8;
        Object object = this.d;
        int n9 = 0;
        Object object2 = null;
        object = object != null ? ((Staff)object).getStaffId() : null;
        Object object3 = this.e;
        Object object4 = new b(this);
        Object object5 = new s((String)object, (Integer)object3, (Function2)object4);
        this.c = object5;
        this.g = object5 = new w();
        object = this.c;
        object3 = "mMovieStaffAdapter";
        if (object == null) {
            Intrinsics.z((String)object3);
            object = null;
        }
        object4 = new j(this);
        object5 = new v((s)object, (Function2)object4);
        object = ((cn.c)this.getMViewBinding()).k;
        ((RecyclerView)object).addOnScrollListener((RecyclerView$r)object5);
        this.h = object5;
        object5 = this.c;
        if (object5 == null) {
            Intrinsics.z((String)object3);
            n8 = 0;
            object5 = null;
        }
        object = null;
        ((BaseQuickAdapter)object5).M0(false);
        object5 = this.c;
        if (object5 == null) {
            Intrinsics.z((String)object3);
            n8 = 0;
            object5 = null;
        }
        object4 = new k(this);
        ((BaseQuickAdapter)object5).w1((p6.d)object4);
        ((cn.c)this.getMViewBinding()).k.setAnimation(null);
        object5 = ((cn.c)this.getMViewBinding()).k;
        object4 = this.c;
        if (object4 == null) {
            Intrinsics.z((String)object3);
        } else {
            object2 = object4;
        }
        ((RecyclerView)object5).setAdapter((RecyclerView$Adapter)object2);
        int n10 = com.blankj.utilcode.util.y.e();
        int n11 = com.blankj.utilcode.util.i.e(8.0f);
        n8 = this.z0();
        n9 = com.transsion.baseui.util.b.a(this);
        int n12 = n8 + n9;
        n8 = n11 * 2;
        int n13 = (n10 - n8) / n12;
        object5 = ((cn.c)this.getMViewBinding()).k;
        float f9 = 12.0f;
        int n14 = com.blankj.utilcode.util.i.e(f9);
        int n15 = com.blankj.utilcode.util.i.e(4.0f);
        int n16 = com.blankj.utilcode.util.i.e(f9);
        Object object6 = object2;
        object2 = new u(n14, n15, 0, n16, n12);
        ((RecyclerView)object5).addItemDecoration((RecyclerView$l)object2);
        object5 = ((cn.c)this.getMViewBinding()).k;
        object2 = new GridLayoutManager((Context)this, n10, 1, false);
        object3 = object6;
        object4 = this;
        object6 = new MovieStaffActivity$a(this, n12, n13, n11, n10);
        ((GridLayoutManager)object2).d0((GridLayoutManager$c)object6);
        ((RecyclerView)object5).setLayoutManager((RecyclerView$m)object2);
        object5 = 0;
        this.a1((Integer)object5);
        object5 = this.d;
        this.b1((Staff)object5);
    }

    public static /* synthetic */ Unit j0(MovieStaffActivity movieStaffActivity, int n8, Pair pair) {
        return MovieStaffActivity.F0(movieStaffActivity, n8, pair);
    }

    public static /* synthetic */ void k0(MovieStaffActivity movieStaffActivity, AppBarLayout appBarLayout, int n8) {
        MovieStaffActivity.D0(movieStaffActivity, appBarLayout, n8);
    }

    public static /* synthetic */ Unit l0(boolean bl, File file) {
        return MovieStaffActivity.K0(bl, file);
    }

    public static /* synthetic */ Unit m0(MovieStaffActivity movieStaffActivity, int n8, int n9) {
        return MovieStaffActivity.E0(movieStaffActivity, n8, n9);
    }

    public static /* synthetic */ void n0(MovieStaffActivity movieStaffActivity, View view) {
        MovieStaffActivity.P0(movieStaffActivity, view);
    }

    public static /* synthetic */ void o0(MovieStaffActivity movieStaffActivity, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        MovieStaffActivity.G0(movieStaffActivity, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit p0(MovieStaffActivity movieStaffActivity, boolean bl, boolean bl2, long l8) {
        return MovieStaffActivity.d1(movieStaffActivity, bl, bl2, l8);
    }

    public static /* synthetic */ Unit q0(MovieStaffActivity movieStaffActivity, Integer n8) {
        return MovieStaffActivity.T0(movieStaffActivity, n8);
    }

    public static /* synthetic */ void r0(MovieStaffActivity movieStaffActivity, View view) {
        MovieStaffActivity.N0(movieStaffActivity, view);
    }

    public static /* synthetic */ Unit s0(MovieStaffActivity movieStaffActivity, boolean bl, boolean bl2, long l8) {
        return MovieStaffActivity.c1(movieStaffActivity, bl, bl2, l8);
    }

    public static /* synthetic */ void t0(MovieStaffActivity movieStaffActivity, View view) {
        MovieStaffActivity.J0(movieStaffActivity, view);
    }

    public static /* synthetic */ void u0(MovieStaffActivity movieStaffActivity) {
        MovieStaffActivity.H0(movieStaffActivity);
    }

    public static final /* synthetic */ s v0(MovieStaffActivity movieStaffActivity) {
        return movieStaffActivity.c;
    }

    private final void w0() {
        int n8;
        Object object = this.getLogViewConfig();
        int n9 = 1;
        if (object != null && (n8 = ((hj.b)object).i()) == n9) {
            return;
        }
        object = this.d;
        if (object != null) {
            object = ((Staff)object).getMySeeTime();
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null && (n8 = object.length()) != 0) {
            object = this.y0().s().f();
            if (object == null) {
                return;
            }
            object = this.y0().v().f();
            if (object == null) {
                return;
            }
            object = this.getLogViewConfig();
            if (object != null) {
                ((hj.b)object).k(n9 != 0);
            }
        }
    }

    private final void x0() {
        Object object;
        Object object2 = this.y0().t().f();
        String string2 = null;
        if (object2 == null) {
            object2 = this.y0();
            object = this.d;
            object = object != null ? ((Staff)object).getStaffId() : null;
            ((y)object2).p((String)object);
        }
        if ((object2 = this.y0().u().f()) == null) {
            object2 = this.y0();
            object = this.d;
            object = object != null ? ((Staff)object).getStaffId() : null;
            int n8 = this.f;
            ((y)object2).q((String)object, n8);
        }
        if ((object2 = this.y0().s().f()) == null) {
            object2 = this.y0();
            object = this.d;
            if (object != null) {
                string2 = ((Staff)object).getStaffId();
            }
            ((y)object2).o(string2);
        }
    }

    private final y y0() {
        return (y)this.b.getValue();
    }

    private final int z0() {
        int n8;
        int n9;
        Integer n10 = this.e;
        n9 = n10 != null && (n9 = n10.intValue()) == (n8 = 6) ? 2 : 3;
        return n9;
    }

    public cn.c A0() {
        cn.c c9 = cn.c.c(this.getLayoutInflater());
        Intrinsics.g(c9, "inflate(...)");
        return c9;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("staff_info", false, 2, null);
        return b9;
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        super.onConnected(network, networkCapabilities);
        this.x0();
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
        Object object = com.transsion.baselib.report.l.a;
        int n8 = 3;
        ((com.transsion.baselib.report.l)object).x(n8, this);
        object = this.getIntent();
        Object object2 = "staff";
        this.d = object = (Staff)((Intent)object).getSerializableExtra((String)object2);
        if (object == null) {
            object = new Staff();
            object2 = this.a;
            ((Staff)object).setStaffId((String)object2);
            this.d = object;
        }
        this.f1();
        object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            object2 = this.d;
            if (object2 != null) {
                object2 = ((Staff)object2).getStaffId();
            } else {
                n8 = 0;
                object2 = null;
            }
            String string2 = "staff_id";
            object = (String)((HashMap)object).put(string2, object2);
        }
        if ((n8 = (object = ((cn.c)this.getMViewBinding()).m.getLayoutParams()) instanceof CollapsingToolbarLayout$c) != 0) {
            object = (CollapsingToolbarLayout$c)object;
            ((FrameLayout.LayoutParams)object).topMargin = n8 = com.blankj.utilcode.util.d.c();
        }
        ((cn.c)this.getMViewBinding()).h.init(this);
        this.C0();
        this.initData();
        this.Q0(bundle);
        this.L0();
        this.I0();
        this.x0();
    }

    protected void onDestroy() {
        super.onDestroy();
        nh.m.a.m(this);
    }

    public void onDisconnected() {
        super.onDisconnected();
    }

    public void onPause() {
        super.onPause();
        v v8 = this.h;
        if (v8 != null) {
            v8.f();
        }
    }

    public void onResume() {
        super.onResume();
        v v8 = this.h;
        if (v8 != null) {
            v8.g();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
    }
}


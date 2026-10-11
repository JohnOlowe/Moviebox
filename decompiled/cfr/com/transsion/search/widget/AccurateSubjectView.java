/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.widget;

import ak.t;
import android.content.Context;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.u;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.util.j;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.g;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.AccurateSubject;
import com.transsion.search.bean.SearchSubject;
import com.transsion.search.bean.Season;
import com.transsion.search.fragment.values.SearchValuesFragment;
import com.transsion.search.fragment.values.SearchValuesFragment$a;
import com.transsion.search.widget.a;
import com.transsnet.downloader.widget.DownloadView;
import ej.f;
import ig.b;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import oh.h;
import p6.d;
import rq.m;

public final class AccurateSubjectView
extends ConstraintLayout {
    private com.transsion.search.adapter.a a;
    private m b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;

    public AccurateSubjectView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public AccurateSubjectView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public AccurateSubjectView(Context object, AttributeSet object2, int n8) {
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.c = n9 = a0.a(104.0f);
        this.d = n9 = a0.a(149.0f);
        this.e = n9 = a0.a(48.0f);
        object = oh.h.a;
        object2 = Utils.a();
        Intrinsics.g(object2, "getApp(...)");
        this.f = n9 = ((h)object).e((Context)object2);
        this.g = n9 = a0.a(16.0f);
        this.h = 6;
        this.k();
    }

    public static /* synthetic */ void h(AccurateSubjectView accurateSubjectView, SearchSubject searchSubject, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        AccurateSubjectView.m(accurateSubjectView, searchSubject, baseQuickAdapter, view, n8);
    }

    private final void i(SpannableStringBuilder spannableStringBuilder) {
        int n8 = spannableStringBuilder.length();
        if (n8 > 0) {
            String string2 = " / ";
            spannableStringBuilder.append(string2);
        }
    }

    private final void j(ViewGroup viewGroup, Subject stringArray) {
        if (viewGroup == null) {
            return;
        }
        if (stringArray != null) {
            stringArray = stringArray.getGenre();
            String string2 = ",";
            if ((stringArray = u.a((String)stringArray, string2)) != null) {
                for (String string3 : stringArray) {
                    int n8 = R$layout.item_search_subject_tag;
                    View view = s6.a.a(this, n8);
                    int n9 = R$id.tagTV;
                    TextView textView = (TextView)view.findViewById(n9);
                    textView.setText(string3);
                    viewGroup.addView(view);
                }
            }
        }
    }

    private final void k() {
        Object object = this.getContext();
        int n8 = R$layout.item_search_values_accurate_layout;
        this.b = object = m.a(View.inflate((Context)object, n8, this));
        this.setClipChildren(false);
    }

    private final void l(int n8, SearchSubject searchSubject, Season season) {
        int n9;
        Object object;
        AccurateSubjectView accurateSubjectView;
        int n10;
        Object object2 = season.getSe();
        int n11 = 0;
        Object object3 = null;
        if (object2 != null) {
            n10 = (Integer)object2;
            accurateSubjectView = this;
        } else {
            accurateSubjectView = this;
            n10 = 0;
            object2 = null;
        }
        int n12 = accurateSubjectView.h + -1;
        if (n8 != n12) {
            n11 = n10;
        }
        object2 = TheRouter.c("/movie/detail");
        if (searchSubject != null && (object = searchSubject.getSubjectType()) != null) {
            n12 = (Integer)object;
        } else {
            object = SubjectType.MOVIE;
            n12 = ((SubjectType)((Object)object)).getValue();
        }
        Object object4 = "subject_type";
        object2 = ((Navigator)object2).F((String)object4, n12);
        n12 = 0;
        object = null;
        if (searchSubject != null) {
            object4 = searchSubject.getSubjectId();
        } else {
            n9 = 0;
            object4 = null;
        }
        String string2 = "id";
        object2 = ((Navigator)object2).K(string2, (String)object4);
        object4 = "season";
        object2 = ((Navigator)object2).F((String)object4, n11);
        if (searchSubject != null) {
            object3 = searchSubject.getOps();
        } else {
            n11 = 0;
            object3 = null;
        }
        object2 = ((Navigator)object2).K("ops", (String)object3);
        object3 = this.getContext();
        n9 = 2;
        Navigator.x((Navigator)object2, (Context)object3, null, n9, null);
        object4 = SearchValuesFragment.j;
        Object object5 = searchSubject != null ? (object2 = searchSubject.getSubjectId()) : null;
        Object object6 = searchSubject != null ? (object2 = searchSubject.getOps()) : null;
        String string3 = ((SearchValuesFragment$a)object4).a();
        String string4 = String.valueOf(season.getSe());
        ((SearchValuesFragment$a)object4).b("", (String)object5, "", (String)object6, n8, 4, string3, string4);
    }

    private static final void m(AccurateSubjectView accurateSubjectView, SearchSubject searchSubject, BaseQuickAdapter object, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(view, string2);
        object = accurateSubjectView.a;
        object = object != null ? (Season)((BaseQuickAdapter)object).getItem(n8) : null;
        if (object != null) {
            accurateSubjectView.l(n8, searchSubject, (Season)object);
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void setData(AccurateSubject var1_1) {
        Intrinsics.h(var1_1, "accurateSubject");
        var2_2 = this.getLayoutParams();
        Intrinsics.f(var2_2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        var2_2 = (ViewGroup.MarginLayoutParams)var2_2;
        var3_3 = this.g;
        var4_4 = -var3_3;
        var3_3 = -var3_3;
        var5_5 = 0;
        var6_6 = 0.0f;
        var7_7 = null;
        var2_2.setMargins(var4_4, 0, var3_3, 0);
        var2_2 = var1_1.getSubject();
        var8_8 = this.b;
        var4_4 = 0;
        var9_9 = null;
        if (var8_8 != null) {
            var8_8 = var8_8.b;
        } else {
            var3_3 = 0;
            var8_8 = null;
        }
        if (var2_2 != null) {
            var10_10 = var2_2.getCover();
        } else {
            var11_11 = 0;
            var10_10 = null;
        }
        var12_12 = 1;
        var13_13 = 1.4E-45f;
        if (var10_10 != null) {
            var14_14 = var10_10.getUrl();
            if (var14_14 != null && var8_8 != null) {
                var15_15 = ej.f.a;
                var16_16 = this.getContext();
                var17_17 = "getContext(...)";
                Intrinsics.g(var16_16, (String)var17_17);
                var15_15 = var15_15.m((Context)var16_16);
                var14_14 = var15_15.g((String)var14_14);
                var10_10 = var10_10.getThumbnail();
                if (var10_10 == null) {
                    var10_10 = "";
                }
                var10_10 = var14_14.l((String)var10_10);
                var10_10.d((ImageView)var8_8);
            }
            if ((var8_8 = this.b) != null && (var8_8 = var8_8.c) != null) {
                var10_10 = var2_2.getCorner();
                var14_14 = var2_2.getSubjectType();
                var8_8.setTextWithType((CharSequence)var10_10, (Integer)var14_14);
            }
            if ((var8_8 = this.b) != null && (var8_8 = var8_8.h) != null) {
                var10_10 = var2_2.getTitle();
                var8_8.setText((CharSequence)var10_10);
            }
            if ((var8_8 = this.b) != null && (var8_8 = var8_8.i) != null) {
                var10_10 = var2_2.getImdbRate();
                var8_8.setText((CharSequence)var10_10);
            }
            if ((var8_8 = this.b) != null && (var8_8 = var8_8.j) != null) {
                var10_10 = new SpannableStringBuilder();
                var10_10.append("  ");
                var14_14 = var2_2.getReleaseDate();
                if (var14_14 != null && (var18_18 = var14_14.length()) != 0) {
                    var14_14 = c0.l(var2_2.getReleaseDate(), "yyyy-MM-dd");
                    var15_15 = Calendar.getInstance();
                    var15_15.setTime((Date)var14_14);
                    var18_18 = var15_15.get(var12_12);
                    var14_14 = String.valueOf(var18_18);
                    var10_10.append((CharSequence)var14_14);
                }
                if ((var14_14 = var2_2.getCountryName()) != null && (var18_18 = var14_14.length()) != 0) {
                    this.i((SpannableStringBuilder)var10_10);
                    var14_14 = var2_2.getCountryName();
                    var10_10.append((CharSequence)var14_14);
                }
                if ((var14_14 = var2_2.getDurationSeconds()) != null) {
                    var18_18 = var14_14.intValue();
                } else {
                    var18_18 = 0;
                    var14_14 = null;
                }
                if (var18_18 > 0 && (var18_18 = (int)var2_2.isEPType()) == 0) {
                    this.i((SpannableStringBuilder)var10_10);
                    var14_14 = j.b(var2_2.getDurationSeconds());
                    var10_10.append((CharSequence)var14_14);
                }
                var14_14 = var2_2.getStaffList();
                var19_19 = 2;
                if (var14_14 != null) {
                    var14_14 = ((Iterable)var14_14).iterator();
                    var20_20 = var19_19;
                    while ((var21_21 = var14_14.hasNext()) != 0) {
                        var17_17 = (Staff)var14_14.next();
                        if (var20_20 == 0) continue;
                        var20_20 += -1;
                        this.i((SpannableStringBuilder)var10_10);
                        var17_17 = var17_17.getName();
                        var10_10.append((CharSequence)var17_17);
                    }
                }
                if ((var14_14 = var2_2.getDuration()) != null && (var18_18 = var14_14.length()) != 0) {
                    var18_18 = 0;
                    var14_14 = null;
                } else {
                    var18_18 = var12_12;
                }
                if (var18_18 == 0 && (var18_18 = (int)var2_2.isSeries()) == 0) {
                    this.i((SpannableStringBuilder)var10_10);
                    var14_14 = var2_2.getDuration();
                    var10_10.append((CharSequence)var14_14);
                }
                var14_14 = var2_2.getSubjectType();
                var18_18 = com.transsion.moviedetailapi.g.a((Integer)var14_14);
                var20_20 = Build.VERSION.SDK_INT;
                var21_21 = 29;
                if (var20_20 >= var21_21) {
                    var17_17 = var8_8.getContext();
                    var16_16 = new ImageSpan((Context)var17_17, var18_18, var19_19);
                } else {
                    var15_15 = var8_8.getContext();
                    var16_16 = new ImageSpan((Context)var15_15, var18_18, var12_12);
                }
                var18_18 = 34;
                var10_10.setSpan(var16_16, 0, var12_12, var18_18);
                var8_8.setText((CharSequence)var10_10);
            }
            if ((var8_8 = this.b) != null && (var8_8 = var8_8.e) != null) {
                var10_10 = var2_2.getSubjectType();
                var14_14 = SubjectType.SHORT_TV;
                var18_18 = var14_14.getValue();
                if (var10_10 != null && (var11_11 = var10_10.intValue()) == var18_18) {
                    jg.c.k((View)var8_8);
                }
                if ((var11_11 = (int)Intrinsics.c(var10_10 = var2_2.getHasResource(), var14_14 = Boolean.TRUE)) != 0) {
                    jg.c.k((View)var8_8);
                    var10_10 = t.a;
                    var11_11 = (int)var10_10.b();
                    if (var11_11 != 0) {
                        var8_8.setShowPlayType();
                    } else {
                        var8_8 = var2_2.getResourceDetectors();
                        if (var8_8 != null) {
                            var10_10 = var8_8;
                            var10_10 = (Collection)var8_8;
                            var11_11 = (int)var10_10.isEmpty();
                            if (var11_11 == 0 && (var10_10 = this.b) != null && (var14_14 = var10_10.e) != null) {
                                var15_15 = var2_2.getSubjectId();
                                var10_10 = (ResourceDetectors)var8_8.get(0);
                                var16_16 = var10_10.getResourceId();
                                if ((var8_8 = ((ResourceDetectors)var8_8.get(0)).getType()) != null && (var3_3 = var8_8.intValue()) == var12_12) {
                                    var3_3 = var12_12;
                                } else {
                                    var3_3 = 0;
                                    var8_8 = null;
                                }
                                var17_17 = (boolean)var3_3;
                                var22_22 = 24;
                                DownloadView.setShowType$default((DownloadView)var14_14, (String)var15_15, (String)var16_16, (Boolean)var17_17, false, 0, var22_22, null);
                            }
                        }
                    }
                } else {
                    jg.c.h((View)var8_8);
                }
            }
        }
        if ((var8_8 = var1_1.getSeasons()) != null) {
            var3_3 = var8_8.size();
        } else {
            var3_3 = 0;
            var8_8 = null;
        }
        var10_10 = var1_1.getSeasons();
        if (var10_10 != null) {
            var10_10 = (Iterable)var10_10;
            var18_18 = 6;
            var10_10 = CollectionsKt.K0((Iterable)var10_10, var18_18);
        } else {
            var11_11 = 0;
            var10_10 = null;
        }
        var14_14 = this.b;
        if (var14_14 != null) {
            var14_14 = var14_14.g;
        } else {
            var18_18 = 0;
            var14_14 = null;
        }
        var1_1 = var1_1.getSubject();
        this.j((ViewGroup)var14_14, (Subject)var1_1);
        if (var10_10 == null) ** GOTO lbl-1000
        var1_1 = var10_10;
        var1_1 = (Collection)var10_10;
        var23_23 = var1_1.isEmpty() ^ var12_12;
        if (var23_23 == var12_12) {
            var23_23 = var12_12;
        } else lbl-1000:
        // 2 sources

        {
            var23_23 = 0;
            var1_1 = null;
        }
        if (var23_23 != 0 && (var23_23 = var10_10.size()) > var12_12) {
            var1_1 = this.b;
            if (var1_1 != null && (var1_1 = var1_1.f) != null) {
                var1_1.setVisibility(0);
            }
            if ((var1_1 = this.b) != null && (var1_1 = var1_1.f) != null) {
                var15_15 = var1_1.getContext();
                var20_20 = 3;
                var14_14 = new GridLayoutManager((Context)var15_15, var20_20);
                var1_1.setLayoutManager((RecyclerView$m)var14_14);
                var14_14 = new com.transsion.search.adapter.a(0, var12_12, null);
                var15_15 = new a(this, (SearchSubject)var2_2);
                var14_14.w1((d)var15_15);
                this.a = var14_14;
                var1_1.setAdapter((RecyclerView$Adapter)var14_14);
                var14_14 = this.a;
                if (var14_14 != null) {
                    var10_10 = (Collection)var10_10;
                    var14_14.n1((Collection)var10_10);
                }
                if ((var10_10 = this.a) != null) {
                    var18_18 = 7;
                    if (var3_3 >= var18_18) {
                        var5_5 = var12_12;
                        var6_6 = var13_13;
                    }
                    var10_10.C1((boolean)var5_5);
                }
                var6_6 = 4.0f;
                var11_11 = a0.a(var6_6);
                var5_5 = a0.a(var6_6);
                var13_13 = 8.0f;
                var18_18 = a0.a(var13_13);
                var12_12 = a0.a(var13_13);
                var8_8 = new b(var11_11, var5_5, var18_18, var12_12);
                var1_1.addItemDecoration((RecyclerView$l)var8_8);
            }
        } else {
            var1_1 = this.b;
            if (var1_1 != null && (var1_1 = var1_1.f) != null) {
                var3_3 = 8;
                var1_1.setVisibility(var3_3);
            }
        }
        var7_7 = SearchValuesFragment.j;
        if (var2_2 != null) {
            var24_24 = var1_1 = var2_2.getSubjectId();
        } else {
            var12_12 = 0;
            var24_24 = null;
            var13_13 = 0.0f;
        }
        if (var2_2 != null) {
            var9_9 = var2_2.getOps();
        }
        var15_15 = var9_9;
        var7_7.d("", (String)var24_24, "", var9_9, 0, 4);
    }
}


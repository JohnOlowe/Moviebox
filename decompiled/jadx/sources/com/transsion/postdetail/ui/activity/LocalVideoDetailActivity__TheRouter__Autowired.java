package com.transsion.postdetail.ui.activity;

import androidx.annotation.Keep;
import bg.a;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.therouter.TheRouter;
import com.therouter.router.b;
import java.util.Iterator;

@Keep
/* compiled from: source */
public class LocalVideoDetailActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object obj) {
        Object obj2 = obj;
        if (obj2 instanceof LocalVideoDetailActivity) {
            LocalVideoDetailActivity localVideoDetailActivity = (LocalVideoDetailActivity) obj2;
            Iterator it = TheRouter.g().iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                try {
                    Boolean bool = (Boolean) aVar.a("java.lang.Boolean", localVideoDetailActivity, new b("java.lang.Boolean", "extra_completed", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "completed", false, "No desc."));
                    if (bool != null) {
                        localVideoDetailActivity.f58213h = bool;
                    }
                } catch (Exception e11) {
                    if (TheRouter.m()) {
                        e11.printStackTrace();
                    }
                }
                try {
                    Boolean bool2 = (Boolean) aVar.a("java.lang.Boolean", localVideoDetailActivity, new b("java.lang.Boolean", "extra_is_series", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "isSeries", false, "No desc."));
                    if (bool2 != null) {
                        localVideoDetailActivity.f58214i = bool2;
                    }
                } catch (Exception e12) {
                    if (TheRouter.m()) {
                        e12.printStackTrace();
                    }
                }
                try {
                    Integer num = (Integer) aVar.a("java.lang.Integer", localVideoDetailActivity, new b("java.lang.Integer", "extra_height", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "videoHeight", false, "No desc."));
                    if (num != null) {
                        localVideoDetailActivity.f58216k = num;
                    }
                } catch (Exception e13) {
                    if (TheRouter.m()) {
                        e13.printStackTrace();
                    }
                }
                try {
                    Integer num2 = (Integer) aVar.a("java.lang.Integer", localVideoDetailActivity, new b("java.lang.Integer", "extra_parent_position", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "parentPosition", false, "No desc."));
                    if (num2 != null) {
                        localVideoDetailActivity.f58218m = num2;
                    }
                } catch (Exception e14) {
                    if (TheRouter.m()) {
                        e14.printStackTrace();
                    }
                }
                try {
                    Integer num3 = (Integer) aVar.a("java.lang.Integer", localVideoDetailActivity, new b("java.lang.Integer", "extra_position", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", RequestParameters.POSITION, false, "No desc."));
                    if (num3 != null) {
                        localVideoDetailActivity.f58219n = num3;
                    }
                } catch (Exception e15) {
                    if (TheRouter.m()) {
                        e15.printStackTrace();
                    }
                }
                try {
                    Integer num4 = (Integer) aVar.a("java.lang.Integer", localVideoDetailActivity, new b("java.lang.Integer", "extra_width", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "videoWidth", false, "No desc."));
                    if (num4 != null) {
                        localVideoDetailActivity.f58217l = num4;
                    }
                } catch (Exception e16) {
                    if (TheRouter.m()) {
                        e16.printStackTrace();
                    }
                }
                try {
                    String str = (String) aVar.a("java.lang.String", localVideoDetailActivity, new b("java.lang.String", "extra_local_path", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "path", false, "No desc."));
                    if (str != null) {
                        localVideoDetailActivity.f58206a = str;
                    }
                } catch (Exception e17) {
                    if (TheRouter.m()) {
                        e17.printStackTrace();
                    }
                }
                try {
                    String str2 = (String) aVar.a("java.lang.String", localVideoDetailActivity, new b("java.lang.String", "extra_name", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "name", false, "No desc."));
                    if (str2 != null) {
                        localVideoDetailActivity.f58209d = str2;
                    }
                } catch (Exception e18) {
                    if (TheRouter.m()) {
                        e18.printStackTrace();
                    }
                }
                try {
                    String str3 = (String) aVar.a("java.lang.String", localVideoDetailActivity, new b("java.lang.String", "extra_page_from", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "pageFrom", false, "No desc."));
                    if (str3 != null) {
                        localVideoDetailActivity.f58215j = str3;
                    }
                } catch (Exception e19) {
                    if (TheRouter.m()) {
                        e19.printStackTrace();
                    }
                }
                try {
                    String str4 = (String) aVar.a("java.lang.String", localVideoDetailActivity, new b("java.lang.String", "extra_post_id", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "postId", false, "No desc."));
                    if (str4 != null) {
                        localVideoDetailActivity.f58211f = str4;
                    }
                } catch (Exception e20) {
                    if (TheRouter.m()) {
                        e20.printStackTrace();
                    }
                }
                try {
                    String str5 = (String) aVar.a("java.lang.String", localVideoDetailActivity, new b("java.lang.String", "extra_proxy_url", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "proxyUrl", false, "No desc."));
                    if (str5 != null) {
                        localVideoDetailActivity.f58208c = str5;
                    }
                } catch (Exception e21) {
                    if (TheRouter.m()) {
                        e21.printStackTrace();
                    }
                }
                try {
                    String str6 = (String) aVar.a("java.lang.String", localVideoDetailActivity, new b("java.lang.String", "extra_resource_id", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "resourceId", false, "No desc."));
                    if (str6 != null) {
                        localVideoDetailActivity.f58210e = str6;
                    }
                } catch (Exception e22) {
                    if (TheRouter.m()) {
                        e22.printStackTrace();
                    }
                }
                try {
                    String str7 = (String) aVar.a("java.lang.String", localVideoDetailActivity, new b("java.lang.String", "extra_subject_id", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "subjectId", false, "No desc."));
                    if (str7 != null) {
                        localVideoDetailActivity.f58212g = str7;
                    }
                } catch (Exception e23) {
                    if (TheRouter.m()) {
                        e23.printStackTrace();
                    }
                }
                try {
                    String str8 = (String) aVar.a("java.lang.String", localVideoDetailActivity, new b("java.lang.String", "extra_url", 0, "", "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity", "url", false, "No desc."));
                    if (str8 != null) {
                        localVideoDetailActivity.f58207b = str8;
                    }
                } catch (Exception e24) {
                    if (TheRouter.m()) {
                        e24.printStackTrace();
                    }
                }
            }
        }
    }
}

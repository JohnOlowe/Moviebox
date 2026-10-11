/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.home.activity.UGCHashTagActivity;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;

public class UGCHashTagActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "java.lang.String";
        boolean bl = object instanceof UGCHashTagActivity;
        if (bl) {
            boolean bl2;
            object = (UGCHashTagActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                int n8;
                Object object2;
                String string3;
                String string4;
                String string5;
                String string6;
                String string7;
                String string8;
                String string9;
                Object object3;
                Object object4;
                Object object5;
                block43: {
                    boolean bl3;
                    block42: {
                        block41: {
                            block40: {
                                block39: {
                                    object5 = (a)iterator.next();
                                    object4 = "com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag";
                                    object3 = "com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag";
                                    string9 = "titleHashTag";
                                    string8 = "";
                                    string7 = "com.transsion.home.activity.UGCHashTagActivity";
                                    string6 = "mainHasTag";
                                    string5 = "No desc.";
                                    string4 = null;
                                    string3 = null;
                                    object2 = new b((String)object3, string9, 0, string8, string7, string6, false, string5);
                                    object4 = object5.a((String)object4, object, (b)object2);
                                    object4 = (UGCVideoHashTag)object4;
                                    if (object4 == null) break block39;
                                    try {
                                        ((UGCHashTagActivity)object).a = object4;
                                    }
                                    catch (Exception exception) {
                                        bl3 = TheRouter.m();
                                        if (!bl3) break block39;
                                        exception.printStackTrace();
                                    }
                                }
                                object4 = "int";
                                object3 = "int";
                                string9 = "tabId";
                                string8 = "";
                                string7 = "com.transsion.home.activity.UGCHashTagActivity";
                                string6 = "tabId";
                                string5 = "No desc.";
                                string4 = null;
                                string3 = null;
                                object2 = new b((String)object3, string9, 0, string8, string7, string6, false, string5);
                                object4 = object5.a((String)object4, object, (b)object2);
                                object4 = (Integer)object4;
                                if (object4 == null) break block40;
                                n8 = (Integer)object4;
                                try {
                                    ((UGCHashTagActivity)object).e = n8;
                                }
                                catch (Exception exception) {
                                    bl3 = TheRouter.m();
                                    if (!bl3) break block40;
                                    exception.printStackTrace();
                                }
                            }
                            string9 = "java.lang.String";
                            string4 = "UGCVideoId";
                            string7 = "";
                            string6 = "com.transsion.home.activity.UGCHashTagActivity";
                            string3 = "ugcVideoId";
                            object2 = "No desc.";
                            string8 = null;
                            string5 = null;
                            object3 = object4;
                            object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                            object4 = object5.a(string2, object, (b)object4);
                            object4 = (String)object4;
                            if (object4 == null) break block41;
                            try {
                                ((UGCHashTagActivity)object).d = object4;
                            }
                            catch (Exception exception) {
                                bl3 = TheRouter.m();
                                if (!bl3) break block41;
                                exception.printStackTrace();
                            }
                        }
                        string9 = "java.lang.String";
                        string4 = "fromOptId";
                        string7 = "";
                        string6 = "com.transsion.home.activity.UGCHashTagActivity";
                        string3 = "fromOptId";
                        object2 = "No desc.";
                        string8 = null;
                        string5 = null;
                        object3 = object4;
                        object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                        object4 = object5.a(string2, object, (b)object4);
                        object4 = (String)object4;
                        if (object4 == null) break block42;
                        try {
                            ((UGCHashTagActivity)object).c = object4;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block42;
                            exception.printStackTrace();
                        }
                    }
                    string9 = "java.lang.String";
                    string4 = "hashtag";
                    string7 = "";
                    string6 = "com.transsion.home.activity.UGCHashTagActivity";
                    string3 = "mHashtagJson";
                    object2 = "No desc.";
                    string8 = null;
                    string5 = null;
                    object3 = object4;
                    object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                    object4 = object5.a(string2, object, (b)object4);
                    object4 = (String)object4;
                    if (object4 == null) break block43;
                    try {
                        ((UGCHashTagActivity)object).f = object4;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block43;
                        exception.printStackTrace();
                    }
                }
                object4 = "java.util.ArrayList<com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag>";
                object3 = "java.util.ArrayList<com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag>";
                string9 = "hashTagList";
                string8 = "";
                string7 = "com.transsion.home.activity.UGCHashTagActivity";
                string6 = "hasTagList";
                string5 = "No desc.";
                string4 = null;
                string3 = null;
                object2 = new b((String)object3, string9, 0, string8, string7, string6, false, string5);
                object5 = object5.a((String)object4, object, (b)object2);
                if ((object5 = (ArrayList)object5) == null) continue;
                try {
                    ((UGCHashTagActivity)object).b = object5;
                }
                catch (Exception exception) {
                    n8 = TheRouter.m();
                    if (n8 == 0) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}


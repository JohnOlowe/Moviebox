/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.search_pugc.activity.SearchManagerActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class SearchManagerActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "java.lang.String";
        boolean bl = object instanceof SearchManagerActivity;
        if (bl) {
            boolean bl2;
            object = (SearchManagerActivity)object;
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
                block30: {
                    boolean bl3;
                    block29: {
                        block28: {
                            object5 = (a)iterator.next();
                            object4 = "boolean";
                            object3 = "boolean";
                            string9 = "back_exit";
                            string8 = "";
                            string7 = "com.transsion.search_pugc.activity.SearchManagerActivity";
                            string6 = "backExitSearch";
                            string5 = "No desc.";
                            string4 = null;
                            string3 = null;
                            object2 = new b((String)object3, string9, 0, string8, string7, string6, false, string5);
                            object4 = object5.a((String)object4, object, (b)object2);
                            object4 = (Boolean)object4;
                            if (object4 == null) break block28;
                            n8 = ((Boolean)object4).booleanValue();
                            try {
                                ((SearchManagerActivity)object).l = n8;
                            }
                            catch (Exception exception) {
                                bl3 = TheRouter.m();
                                if (!bl3) break block28;
                                exception.printStackTrace();
                            }
                        }
                        object4 = "int";
                        object3 = "int";
                        string9 = "type";
                        string8 = "";
                        string7 = "com.transsion.search_pugc.activity.SearchManagerActivity";
                        string6 = "searchType";
                        string5 = "No desc.";
                        string4 = null;
                        string3 = null;
                        object2 = new b((String)object3, string9, 0, string8, string7, string6, false, string5);
                        object4 = object5.a((String)object4, object, (b)object2);
                        object4 = (Integer)object4;
                        if (object4 == null) break block29;
                        n8 = (Integer)object4;
                        try {
                            ((SearchManagerActivity)object).k = n8;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block29;
                            exception.printStackTrace();
                        }
                    }
                    string9 = "java.lang.String";
                    string4 = "form_ugc_video_id";
                    string7 = "";
                    string6 = "com.transsion.search_pugc.activity.SearchManagerActivity";
                    string3 = "fromUGCVideoId";
                    object2 = "No desc.";
                    string8 = null;
                    string5 = null;
                    object3 = object4;
                    object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                    object4 = object5.a(string2, object, (b)object4);
                    object4 = (String)object4;
                    if (object4 == null) break block30;
                    try {
                        ((SearchManagerActivity)object).m = object4;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block30;
                        exception.printStackTrace();
                    }
                }
                string9 = "java.lang.String";
                string4 = "keyword";
                string7 = "";
                string6 = "com.transsion.search_pugc.activity.SearchManagerActivity";
                string3 = "keyWord";
                object2 = "No desc.";
                string8 = null;
                string5 = null;
                object3 = object4;
                object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                object5 = object5.a(string2, object, (b)object4);
                if ((object5 = (String)object5) == null) continue;
                try {
                    ((SearchManagerActivity)object).j = object5;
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


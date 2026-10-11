.class public final synthetic LX/2051;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic f$0:[Z

.field public final synthetic f$1:Landroid/content/SharedPreferences;

.field public final synthetic f$2:Landroid/widget/Switch;

.field public final synthetic f$3:Landroid/widget/LinearLayout;

.field public final synthetic f$4:Landroid/app/Dialog;

.field public final synthetic f$5:Landroid/app/Activity;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x29

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method public synthetic constructor <init>([ZLandroid/content/SharedPreferences;Landroid/widget/Switch;Landroid/widget/LinearLayout;Landroid/app/Dialog;Landroid/app/Activity;)V
    .locals 51

    move-object/from16 v6, p6

    move-object/from16 v5, p5

    move-object/from16 v4, p4

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2051;->f$0:[Z

    iput-object v2, v0, LX/2051;->f$1:Landroid/content/SharedPreferences;

    iput-object v3, v0, LX/2051;->f$2:Landroid/widget/Switch;

    iput-object v4, v0, LX/2051;->f$3:Landroid/widget/LinearLayout;

    iput-object v5, v0, LX/2051;->f$4:Landroid/app/Dialog;

    iput-object v6, v0, LX/2051;->f$5:Landroid/app/Activity;

    return-void
.end method

.method public static native sooo(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
.end method


# virtual methods
.method public final native onClick(Landroid/view/View;)V
.end method

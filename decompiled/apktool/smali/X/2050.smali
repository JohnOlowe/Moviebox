.class public final synthetic LX/2050;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic f$0:[Z

.field public final synthetic f$1:Landroid/content/SharedPreferences;

.field public final synthetic f$2:Landroid/widget/Switch;

.field public final synthetic f$3:Landroid/widget/LinearLayout;

.field public final synthetic f$4:Landroid/app/Dialog;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x28

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method public synthetic constructor <init>([ZLandroid/content/SharedPreferences;Landroid/widget/Switch;Landroid/widget/LinearLayout;Landroid/app/Dialog;)V
    .locals 51

    move-object/from16 v5, p5

    move-object/from16 v4, p4

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2050;->f$0:[Z

    iput-object v2, v0, LX/2050;->f$1:Landroid/content/SharedPreferences;

    iput-object v3, v0, LX/2050;->f$2:Landroid/widget/Switch;

    iput-object v4, v0, LX/2050;->f$3:Landroid/widget/LinearLayout;

    iput-object v5, v0, LX/2050;->f$4:Landroid/app/Dialog;

    return-void
.end method

.method public static native nons(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
.end method


# virtual methods
.method public final native onClick(Landroid/view/View;)V
.end method

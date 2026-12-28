package appeng.client.render.occult;

public final class ThirdEyeState {
   private static boolean active;

   private ThirdEyeState() {
   }

   public static boolean active() {
      return active;
   }

   public static void set(boolean value) {
      active = value;
   }
}

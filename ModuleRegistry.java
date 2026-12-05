package vn.gpro.client.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleRegistry {
    private static final List<GproModule> MODULES = new ArrayList<>();
    private static boolean initialized;

    private ModuleRegistry() {}

    public static synchronized void init() {
        if (initialized) return;
        add("hud_watermark", "Watermark", "Hiện tên Gpro trên HUD", true);
        add("hud_fps", "FPS Counter", "Hiện bộ đếm FPS", true);
        add("hud_coordinates", "Coordinates", "Hiện tọa độ người chơi", false);
        add("hud_direction", "Direction", "Hiện hướng đang nhìn", false);
        add("hud_armor", "Armor Status", "Hiện tình trạng giáp", false);
        add("hud_potions", "Potion Status", "Hiện hiệu ứng đang có", false);
        add("visual_fullbright", "Fullbright", "Tăng độ sáng hiển thị", false);
        add("visual_zoom", "Smooth Zoom", "Công tắc zoom giao diện", false);
        add("visual_weather", "Weather Overlay", "Tùy chọn hiển thị thời tiết", false);
        add("utility_sprint", "Sprint Indicator", "Hiện trạng thái chạy", false);
        add("utility_item_hints", "Item Hints", "Hiện gợi ý vật phẩm", false);
        add("performance_particles", "Particle Reduce", "Tùy chọn giảm hạt hiệu ứng", false);
        add("performance_hud", "Minimal HUD", "Tùy chọn HUD tối giản", false);
        add("ui_notifications", "Notifications", "Thông báo trạng thái client", true);
        initialized = true;
    }

    private static void add(String id, String name, String description, boolean enabled) {
        MODULES.add(new GproModule(id, name, description, enabled));
    }

    public static List<GproModule> all() {
        init();
        return Collections.unmodifiableList(MODULES);
    }

    public static List<GproModule> byCategory(String category) {
        init();
        String prefix = switch (category) {
            case "HUD" -> "hud_";
            case "Visual" -> "visual_";
            case "Utility" -> "utility_";
            case "Performance" -> "performance_";
            case "Misc" -> "ui_";
            default -> "";
        };
        return MODULES.stream().filter(module -> module.id().startsWith(prefix)).toList();
    }
}
